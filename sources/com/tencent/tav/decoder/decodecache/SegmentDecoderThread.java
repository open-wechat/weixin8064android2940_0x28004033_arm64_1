package com.tencent.tav.decoder.decodecache;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.ITexturePool;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.TexturePool;
import com.tencent.tav.decoder.logger.Logger;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
class SegmentDecoderThread implements Handler.Callback {
    private static final int MSG_DECODER_FRAME = 3;
    private static final int MSG_DECODER_SEGMENT = 2;
    private static final int MSG_QUIT = 1000;
    private static final int MSG_START = 1;
    private static final String TAG = "SegmentDecoderThread";
    private CachedVideoDecoderTrack cachedVideoDecoderTrack;
    RenderContext context;
    private Handler decoderHandler;
    private HandlerThread decoderThread;
    IDecoderTrack decoderTrack;
    private CopyFilter filter;
    CMSampleBuffer seekSampleBuffer;
    boolean cancel = false;
    private volatile boolean started = false;
    ITexturePool texturePool = new TexturePool();

    public SegmentDecoderThread(CachedVideoDecoderTrack cachedVideoDecoderTrack, IDecoderTrack iDecoderTrack) {
        this.cachedVideoDecoderTrack = cachedVideoDecoderTrack;
        this.decoderTrack = iDecoderTrack;
    }

    private void decoder(DecoderSegmentMsg decoderSegmentMsg) {
        RenderContext renderContext;
        synchronized (this.cachedVideoDecoderTrack.nextFrameDecoderLock) {
            this.cancel = false;
            CacheSegment cacheSegment = decoderSegmentMsg.segment;
            Logger.d(TAG, "decoder:------------------- " + decoderSegmentMsg.segment.segmentTimeRange.getStart() + "  -  " + decoderSegmentMsg.segment.segmentTimeRange.getEnd());
            CMTime start = cacheSegment.segmentTimeRange.getStart();
            CMTime end = cacheSegment.segmentTimeRange.getEnd();
            CMTime duration = cacheSegment.segmentTimeRange.getDuration();
            if (end.bigThan(this.decoderTrack.getDuration())) {
                end = this.decoderTrack.getDuration();
                duration = end.sub(start);
            }
            CMTimeRange cMTimeRange = new CMTimeRange(start, cacheSegment.segmentTimeRange.getDuration());
            if (this.cachedVideoDecoderTrack.revert) {
                CMTime cMTimeSub = this.decoderTrack.getDuration().sub(end);
                CMTime cMTime = CMTime.CMTimeZero;
                if (cMTimeSub.smallThan(cMTime)) {
                    cMTimeSub = cMTime;
                }
                cMTimeRange = new CMTimeRange(cMTimeSub, duration);
            }
            Logger.d(TAG, "decoder2:------------------- " + cMTimeRange.getStart() + "  -  " + cMTimeRange.getEnd());
            if (cMTimeRange.getStart() != CMTime.CMTimeInvalid && this.cachedVideoDecoderTrack != null && (renderContext = this.context) != null) {
                renderContext.makeCurrent();
                this.decoderTrack.seekTo(cMTimeRange.getStart(), false, false);
                CMSampleBuffer sample = this.decoderTrack.readSample(cMTimeRange.getStart());
                Logger.d(TAG, "decoder: readFirst " + sample.getTime() + " cancel = " + this.cancel + "  - " + cMTimeRange.getEnd());
                while (!sample.getTime().smallThan(CMTime.CMTimeZero) && !this.cancel && sample.getTime().smallThan(cMTimeRange.getEnd())) {
                    CacheFrame cacheFrame = new CacheFrame();
                    cacheFrame.texturePool = this.texturePool;
                    cacheFrame.frameTime = sample.getTime();
                    Logger.d(TAG, "decoder:==================== frame.frameTime = " + cacheFrame.frameTime + "  " + sample.getTextureInfo());
                    if (this.cachedVideoDecoderTrack.revert) {
                        cacheFrame.frameTime = this.decoderTrack.getDuration().sub(sample.getTime());
                    }
                    cacheFrame.realFrameTime = sample.getTime();
                    if (sample.getTextureInfo() != null) {
                        RenderContext renderContext2 = this.context;
                        this.filter.setRenderForScreen(false);
                        this.filter.setRendererWidth(renderContext2.width());
                        this.filter.setRendererHeight(renderContext2.height());
                        renderContext2.makeCurrent();
                        TextureInfo textureInfoPopTexture = this.texturePool.popTexture(3553, renderContext2.width(), renderContext2.height());
                        this.filter.setDesTextureInfo(textureInfoPopTexture);
                        Logger.d(TAG, "decoder:==================== " + sample.getTime() + "  " + sample.isNewFrame() + "  " + cacheFrame.frameTime);
                        this.filter.clearBufferBuffer(-16777216);
                        this.filter.applyFilter(sample.getTextureInfo(), sample.getTextureInfo().getTextureMatrix());
                        cacheFrame.sampleBuffer = new CMSampleBuffer(cacheFrame.frameTime, textureInfoPopTexture, sample.isNewFrame());
                        cacheSegment.pushFrame(cacheFrame);
                    }
                    if (!cacheFrame.realFrameTime.add(this.cachedVideoDecoderTrack.getFrameDuration()).smallThan(cMTimeRange.getEnd())) {
                        break;
                    } else {
                        sample = this.decoderTrack.readSample();
                    }
                }
            }
        }
        RequestStatus requestStatus = decoderSegmentMsg.callbackObject;
        if (requestStatus != null) {
            synchronized (requestStatus) {
                decoderSegmentMsg.callbackObject.setFinish(true);
                decoderSegmentMsg.callbackObject.notifyAll();
            }
        }
    }

    private void quit() {
        CMSampleBuffer cMSampleBuffer = this.seekSampleBuffer;
        if (cMSampleBuffer != null && cMSampleBuffer.getTextureInfo() != null) {
            this.seekSampleBuffer.getTextureInfo().release();
        }
        this.filter.release();
        this.decoderTrack.release();
        this.texturePool.release();
        this.context.release();
        this.decoderHandler.removeCallbacksAndMessages(null);
        this.decoderThread.quit();
    }

    private void start() {
        HandlerThread handlerThread = new HandlerThread("SegmentDecoder");
        this.decoderThread = handlerThread;
        handlerThread.start();
        this.decoderHandler = new Handler(this.decoderThread.getLooper(), this);
    }

    private void startDecoder() {
        RenderContext renderContext = new RenderContext(this.cachedVideoDecoderTrack.renderContext.width(), this.cachedVideoDecoderTrack.renderContext.height(), null, this.cachedVideoDecoderTrack.renderContext.eglContext());
        this.context = renderContext;
        this.decoderTrack.start(renderContext, this.cachedVideoDecoderTrack.validTimeRange);
        this.started = true;
        this.context.makeCurrent();
        this.filter = new CopyFilter();
    }

    public void decoderSegment(CacheSegment cacheSegment, RequestStatus requestStatus) {
        this.cancel = true;
        this.decoderHandler.removeCallbacksAndMessages(null);
        this.decoderHandler.obtainMessage(2, new DecoderSegmentMsg(cacheSegment, requestStatus)).sendToTarget();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 1) {
            startDecoder();
            return false;
        }
        if (i16 == 2) {
            decoder((DecoderSegmentMsg) message.obj);
            return false;
        }
        if (i16 == 3) {
            decoder((DecoderFrameMsg) message.obj);
            return false;
        }
        if (i16 != 1000) {
            return false;
        }
        quit();
        return false;
    }

    public void release() {
        this.cancel = true;
        if (this.decoderThread != null) {
            this.decoderHandler.removeCallbacksAndMessages(null);
            this.decoderHandler.sendEmptyMessage(1000);
        }
    }

    public void startForReady() {
        start();
        this.decoderHandler.sendEmptyMessage(1);
        while (!this.started) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
            }
        }
    }

    public void decoderSegment(CMTime cMTime, CountDownLatch countDownLatch) {
        this.cancel = true;
        this.decoderHandler.removeCallbacksAndMessages(null);
        this.decoderHandler.obtainMessage(3, new DecoderFrameMsg(cMTime, countDownLatch)).sendToTarget();
    }

    private void decoder(DecoderFrameMsg decoderFrameMsg) {
        TextureInfo textureInfoPopTexture;
        CMTime cMTimeSub = decoderFrameMsg.time;
        if (this.cachedVideoDecoderTrack.revert) {
            cMTimeSub = this.decoderTrack.getDuration().sub(decoderFrameMsg.time);
        }
        RenderContext renderContext = this.context;
        if (renderContext != null) {
            renderContext.makeCurrent();
        }
        CMSampleBuffer cMSampleBufferSeekTo = this.decoderTrack.seekTo(cMTimeSub, true, false);
        if (cMSampleBufferSeekTo.getTextureInfo() != null) {
            RenderContext renderContext2 = this.context;
            this.filter.setRenderForScreen(false);
            this.filter.setRendererWidth(renderContext2.width());
            this.filter.setRendererHeight(renderContext2.height());
            CMSampleBuffer cMSampleBuffer = this.seekSampleBuffer;
            if (cMSampleBuffer != null) {
                textureInfoPopTexture = cMSampleBuffer.getTextureInfo();
            } else {
                textureInfoPopTexture = this.texturePool.popTexture(3553, renderContext2.width(), renderContext2.height());
            }
            this.filter.setDesTextureInfo(textureInfoPopTexture);
            Logger.d(TAG, "decoder:==========|=|========= " + cMSampleBufferSeekTo.getTime() + "  " + cMSampleBufferSeekTo.isNewFrame() + "  ");
            this.filter.clearBufferBuffer(-16777216);
            this.filter.applyFilter(cMSampleBufferSeekTo.getTextureInfo(), cMSampleBufferSeekTo.getTextureInfo().getTextureMatrix());
            CMTime time = cMSampleBufferSeekTo.getTime();
            if (this.cachedVideoDecoderTrack.revert) {
                time = this.decoderTrack.getDuration().sub(time);
            }
            this.seekSampleBuffer = new CMSampleBuffer(time, textureInfoPopTexture, cMSampleBufferSeekTo.isNewFrame());
        }
        CountDownLatch countDownLatch = decoderFrameMsg.finishWait;
        if (countDownLatch != null) {
            synchronized (countDownLatch) {
                decoderFrameMsg.finishWait.countDown();
            }
        }
    }
}
