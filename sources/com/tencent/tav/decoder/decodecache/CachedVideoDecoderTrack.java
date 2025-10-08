package com.tencent.tav.decoder.decodecache;

import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.DecoderTrackSegment;
import com.tencent.tav.decoder.IDecoder;
import com.tencent.tav.decoder.IDecoderTrack;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.report.AverageTimeReporter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public class CachedVideoDecoderTrack implements IDecoderTrack {
    private static final String TAG = "CachedVideoTrack";
    private CacheSegment currentFrameSegment;
    private CacheSegment nextFrameSegment;
    RenderContext renderContext;
    boolean revert;
    private SegmentDecoderThread segmentDecoder;
    CMTimeRange validTimeRange;
    private int segmentSize = 60;
    final Object nextFrameDecoderLock = new Object();
    private CMSampleState lastSampleState = new CMSampleState();

    public CachedVideoDecoderTrack(IDecoderTrack iDecoderTrack, boolean z16) {
        this.revert = z16;
        this.segmentDecoder = new SegmentDecoderThread(this, iDecoderTrack);
    }

    private void clearCurrentFrameSegment() {
        CacheSegment cacheSegment = this.currentFrameSegment;
        if (cacheSegment != null) {
            cacheSegment.clear();
            this.currentFrameSegment = null;
        }
    }

    private CMSampleBuffer decoderFrame(CMTime cMTime) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.segmentDecoder.decoderSegment(cMTime, countDownLatch);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
        }
        return this.segmentDecoder.seekSampleBuffer;
    }

    private CMSampleBuffer decoderSegment(CMTime cMTime) {
        RequestStatus requestStatus = new RequestStatus();
        CacheSegment cacheSegment = this.nextFrameSegment;
        boolean z16 = false;
        if (cacheSegment == null || cacheSegment.segmentTimeRange == null || !this.nextFrameSegment.segmentTimeRange.containsTime(cMTime)) {
            StringBuilder sb6 = new StringBuilder("readSample: hint nextFrameSegment --- ");
            CacheSegment cacheSegment2 = this.nextFrameSegment;
            sb6.append(cacheSegment2 == null ? "" : cacheSegment2.segmentTimeRange);
            sb6.append("  ");
            sb6.append(cMTime);
            Logger.w(TAG, sb6.toString());
        } else {
            synchronized (this.nextFrameDecoderLock) {
                clearCurrentFrameSegment();
                this.currentFrameSegment = new CacheSegment(this.nextFrameSegment.segmentTimeRange);
                Iterator<CacheFrame> it = this.nextFrameSegment.cacheFrameList.iterator();
                while (it.hasNext()) {
                    this.currentFrameSegment.pushFrame(it.next());
                }
                CacheFrame cacheFramePopFrame = this.currentFrameSegment.popFrame(cMTime);
                if (cacheFramePopFrame != null) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("readSample: hint nextFrameSegment ");
                    CMSampleBuffer cMSampleBuffer = cacheFramePopFrame.sampleBuffer;
                    if (cMSampleBuffer != null && cMSampleBuffer.getTextureInfo() != null) {
                        z16 = true;
                    }
                    sb7.append(z16);
                    sb7.append("  ");
                    CMSampleBuffer cMSampleBuffer2 = cacheFramePopFrame.sampleBuffer;
                    sb7.append(cMSampleBuffer2 != null ? Boolean.valueOf(cMSampleBuffer2.isNewFrame()) : "null");
                    sb7.append(" time = ");
                    sb7.append(cacheFramePopFrame.realFrameTime);
                    sb7.append("  ");
                    sb7.append(cacheFramePopFrame.frameTime);
                    Logger.v(TAG, sb7.toString());
                    CacheSegment cacheSegment3 = new CacheSegment(new CMTimeRange(this.currentFrameSegment.getLastFrameTime(), getFrameDuration().multi(this.segmentSize)));
                    this.nextFrameSegment = cacheSegment3;
                    this.segmentDecoder.decoderSegment(cacheSegment3, (RequestStatus) null);
                    this.lastSampleState = new CMSampleState(cacheFramePopFrame.frameTime);
                    return cacheFramePopFrame.sampleBuffer;
                }
                Logger.w(TAG, "readSample: hint nextFrameSegment frame == null " + this.nextFrameSegment.cacheFrameList.size() + "  " + this.currentFrameSegment.cacheFrameList.size());
                this.segmentDecoder.cancel = true;
            }
        }
        synchronized (this.nextFrameDecoderLock) {
            CacheSegment cacheSegment4 = this.nextFrameSegment;
            if (cacheSegment4 != null) {
                cacheSegment4.clear();
            }
            CacheSegment cacheSegment5 = new CacheSegment(new CMTimeRange(cMTime, getFrameDuration().multi(this.segmentSize)));
            this.nextFrameSegment = cacheSegment5;
            this.segmentDecoder.decoderSegment(cacheSegment5, requestStatus);
        }
        synchronized (requestStatus) {
            try {
                if (!requestStatus.getFinish()) {
                    requestStatus.wait(10000L);
                }
            } catch (InterruptedException unused) {
            }
        }
        if (this.nextFrameSegment.cacheFrameList.size() == 0) {
            return new CMSampleBuffer(CMSampleState.fromError(-1L));
        }
        clearCurrentFrameSegment();
        this.currentFrameSegment = new CacheSegment(this.nextFrameSegment.segmentTimeRange);
        Iterator<CacheFrame> it5 = this.nextFrameSegment.cacheFrameList.iterator();
        while (it5.hasNext()) {
            this.currentFrameSegment.pushFrame(it5.next());
        }
        synchronized (this.nextFrameDecoderLock) {
            CacheSegment cacheSegment6 = new CacheSegment(new CMTimeRange(this.currentFrameSegment.getLastFrameTime(), getFrameDuration().multi(this.segmentSize)));
            this.nextFrameSegment = cacheSegment6;
            this.segmentDecoder.decoderSegment(cacheSegment6, (RequestStatus) null);
        }
        CacheSegment cacheSegment7 = this.currentFrameSegment;
        if (cacheSegment7 == null || cacheSegment7.cacheFrameList.size() <= 0) {
            return null;
        }
        CacheFrame cacheFrame = this.currentFrameSegment.cacheFrameList.get(0);
        this.lastSampleState = new CMSampleState(cacheFrame.frameTime);
        return cacheFrame.sampleBuffer;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void asyncReadNextSample(CMTime cMTime) {
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void clipRangeAndClearRange(CMTimeRange cMTimeRange) {
        this.segmentDecoder.decoderTrack.clipRangeAndClearRange(cMTimeRange);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getCurrentSampleTime() {
        return this.lastSampleState.getTime();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public AverageTimeReporter getDecodePerformance() {
        return null;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getDuration() {
        return this.segmentDecoder.decoderTrack.getDuration();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMTime getFrameDuration() {
        return this.segmentDecoder.decoderTrack.getFrameDuration();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public int getFrameRate() {
        return this.segmentDecoder.decoderTrack.getFrameRate();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public long getLaggingTime() {
        return 0L;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public int getTrackId() {
        return this.segmentDecoder.decoderTrack.getTrackId();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer readSample() {
        return this.lastSampleState.isInvalid() ? readSample(CMTime.CMTimeZero) : this.lastSampleState.getTime().smallThan(CMTime.CMTimeZero) ? new CMSampleBuffer(this.lastSampleState) : readSample(this.lastSampleState.getTime().add(getFrameDuration()));
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void release() {
        CacheSegment cacheSegment = this.currentFrameSegment;
        if (cacheSegment != null) {
            cacheSegment.clear();
        }
        CacheSegment cacheSegment2 = this.nextFrameSegment;
        if (cacheSegment2 != null) {
            cacheSegment2.clear();
        }
        synchronized (this.nextFrameDecoderLock) {
            SegmentDecoderThread segmentDecoderThread = this.segmentDecoder;
            if (segmentDecoderThread != null) {
                segmentDecoderThread.release();
                this.segmentDecoder = null;
            }
        }
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer seekTo(CMTime cMTime, boolean z16, boolean z17) throws InterruptedException {
        Logger.v(TAG, "seekTo: PlayerThreadMain " + cMTime);
        if (cMTime.bigThan(getFrameDuration())) {
            this.lastSampleState = new CMSampleState(cMTime.sub(getFrameDuration()));
        } else {
            this.lastSampleState = new CMSampleState(cMTime);
        }
        CacheSegment cacheSegment = this.currentFrameSegment;
        if (cacheSegment != null) {
            cacheSegment.clear();
            this.currentFrameSegment = null;
        }
        CacheSegment cacheSegment2 = this.nextFrameSegment;
        if (cacheSegment2 != null) {
            cacheSegment2.clear();
            this.nextFrameSegment = null;
        }
        if (!z16) {
            return null;
        }
        CMSampleBuffer cMSampleBufferDecoderFrame = decoderFrame(new CMTime((((cMTime.getTimeUs() / getFrameDuration().getTimeUs()) + (cMTime.getTimeUs() % getFrameDuration().getTimeUs() > 0 ? 1 : 0)) * getFrameDuration().getTimeUs()) / 1000000.0f));
        this.lastSampleState = cMSampleBufferDecoderFrame == null ? CMSampleState.fromError(-1L) : cMSampleBufferDecoderFrame.getState();
        return cMSampleBufferDecoderFrame;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setDecodeType(IDecoder.DecodeType decodeType) {
        this.segmentDecoder.decoderTrack.setDecodeType(decodeType);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setFrameRate(int i16) {
        this.segmentDecoder.decoderTrack.setFrameRate(i16);
    }

    public void setMaxFrameCacheSize(int i16) {
        if (i16 > 0) {
            this.segmentSize = i16;
            SegmentDecoderThread segmentDecoderThread = this.segmentDecoder;
            if (segmentDecoderThread != null) {
                segmentDecoderThread.texturePool.setMaxCacheLength(i16);
            }
        }
    }

    public void setRevert(boolean z16) {
        this.revert = z16;
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setTrackSegments(List<DecoderTrackSegment> list) {
        this.segmentDecoder.decoderTrack.setTrackSegments(list);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void setVolume(float f16) {
        this.segmentDecoder.decoderTrack.setVolume(f16);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start() {
        start(null);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start(IDecoderTrack.SurfaceCreator surfaceCreator) {
        start(surfaceCreator, null);
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public void start(IDecoderTrack.SurfaceCreator surfaceCreator, CMTimeRange cMTimeRange) {
        this.validTimeRange = cMTimeRange;
        this.renderContext = (RenderContext) surfaceCreator;
        this.segmentDecoder.startForReady();
    }

    @Override // com.tencent.tav.decoder.IDecoderTrack
    public CMSampleBuffer readSample(CMTime cMTime) {
        CacheFrame cacheFramePopFrame;
        if (cMTime.smallThan(CMTime.CMTimeZero)) {
            return readSample();
        }
        Logger.v(TAG, "readSample: targetTime = " + cMTime);
        CacheSegment cacheSegment = this.currentFrameSegment;
        if (cacheSegment != null && (cacheFramePopFrame = cacheSegment.popFrame(cMTime)) != null) {
            this.lastSampleState = new CMSampleState(cacheFramePopFrame.frameTime);
            StringBuilder sb6 = new StringBuilder("readSample: hint currentSegment ");
            CMSampleBuffer cMSampleBuffer = cacheFramePopFrame.sampleBuffer;
            sb6.append((cMSampleBuffer == null || cMSampleBuffer.getTextureInfo() == null) ? false : true);
            sb6.append("  ");
            CMSampleBuffer cMSampleBuffer2 = cacheFramePopFrame.sampleBuffer;
            sb6.append(cMSampleBuffer2 != null ? Boolean.valueOf(cMSampleBuffer2.isNewFrame()) : "null");
            sb6.append(" time = ");
            sb6.append(cacheFramePopFrame.realFrameTime);
            sb6.append("  ");
            sb6.append(cacheFramePopFrame.frameTime);
            Logger.v(TAG, sb6.toString());
            return cacheFramePopFrame.sampleBuffer;
        }
        if (!cMTime.smallThan(getDuration())) {
            this.lastSampleState = CMSampleState.fromError(-1L);
            return new CMSampleBuffer(CMSampleState.fromError(-1L));
        }
        CMSampleBuffer cMSampleBufferDecoderSegment = decoderSegment(cMTime);
        if (cMSampleBufferDecoderSegment != null) {
            Logger.v(TAG, "readSample: hint currentSegment - " + cMSampleBufferDecoderSegment.getTime());
            return cMSampleBufferDecoderSegment;
        }
        if (cMTime.bigThan(getDuration())) {
            this.lastSampleState = CMSampleState.fromError(-1L);
            return new CMSampleBuffer(CMSampleState.fromError(-1L));
        }
        this.lastSampleState = CMSampleState.fromError(-3L);
        return new CMSampleBuffer(CMSampleState.fromError(-3L));
    }
}
