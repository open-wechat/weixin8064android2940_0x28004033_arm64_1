package com.tencent.tav.decoder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.google.android.gms.common.Scopes;
import com.tencent.tav.codec.MediaCodecAnalyse;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.core.ExportErrorStatus;
import com.tencent.tav.core.ExportRuntimeException;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.decoder.muxer.IMediaMuxer;
import java.nio.ByteBuffer;
import oa.b;

/* loaded from: classes13.dex */
public class MediaCodecAssetWriterVideoEncoder implements AssetWriterVideoEncoder {
    public static final String SCENE = "tav-encoder-assetwriter";
    private static final long WAIT_TRANSIENT_MS = 20;
    private ExportConfig encodeOption;
    private CGSize encodeSize;
    private Surface inputSurface;
    private MediaFormat mediaFormat;
    private IMediaMuxer muxer;
    private int outHeight;
    private int outWidth;
    private MediaCodecAnalyse videoEncoder;
    private final String TAG = "MediaCodecAssetWriterVideoEncoder@" + hashCode();
    private volatile MediaCodec.BufferInfo videoBufferInfo = new MediaCodec.BufferInfo();
    private volatile MediaFormat videoEncodeFormat = null;
    private long videoPresentationTimeUs = 0;
    private boolean isEncodeToEndOfStream = false;

    private int dequeueOutputBuffer(MediaCodecAnalyse mediaCodecAnalyse, MediaCodec.BufferInfo bufferInfo) throws Exception {
        try {
            return mediaCodecAnalyse.dequeueOutputBuffer(bufferInfo, 1000L);
        } catch (Exception e16) {
            Logger.e(this.TAG, "dequeueOutputBuffer e = ", e16);
            if (e16 instanceof MediaCodec.CodecException) {
                String str = this.TAG;
                StringBuilder sb6 = new StringBuilder("CodecException - isTransient = ");
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) e16;
                sb6.append(codecException.isTransient());
                sb6.append(" , isRecoverable = ");
                sb6.append(codecException.isRecoverable());
                sb6.append(" , errorCode = ");
                sb6.append(codecException.getErrorCode());
                Logger.e(str, sb6.toString());
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    return dequeueOutputBuffer(mediaCodecAnalyse, bufferInfo);
                }
            }
            throw e16;
        }
    }

    private ByteBuffer getOutputBuffer(MediaCodecAnalyse mediaCodecAnalyse, int i16) throws InterruptedException {
        try {
            return DecoderUtils.getOutputBuffer(mediaCodecAnalyse, i16);
        } catch (Error | Exception e16) {
            Logger.e(this.TAG, "getOutputBuffer", e16);
            if (e16 instanceof MediaCodec.CodecException) {
                String str = this.TAG;
                StringBuilder sb6 = new StringBuilder("CodecException - isTransient = ");
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) e16;
                sb6.append(codecException.isTransient());
                sb6.append(" , isRecoverable = ");
                sb6.append(codecException.isRecoverable());
                sb6.append(" , errorCode = ");
                sb6.append(codecException.getErrorCode());
                Logger.e(str, sb6.toString());
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    return getOutputBuffer(mediaCodecAnalyse, i16);
                }
            }
            throw e16;
        }
    }

    private void releaseOutputBuffer(MediaCodecAnalyse mediaCodecAnalyse, int i16, boolean z16) throws InterruptedException {
        try {
            mediaCodecAnalyse.releaseOutputBuffer(i16, z16);
        } catch (Error | Exception e16) {
            Logger.e(this.TAG, "releaseOutputBuffer", e16);
            if (e16 instanceof MediaCodec.CodecException) {
                String str = this.TAG;
                StringBuilder sb6 = new StringBuilder("CodecException - isTransient = ");
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) e16;
                sb6.append(codecException.isTransient());
                sb6.append(" , isRecoverable = ");
                sb6.append(codecException.isRecoverable());
                sb6.append(" , errorCode = ");
                sb6.append(codecException.getErrorCode());
                Logger.e(str, sb6.toString());
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    releaseOutputBuffer(mediaCodecAnalyse, i16, z16);
                }
            }
            throw e16;
        }
    }

    private boolean validAndCorrectBufferInfo(MediaCodec.BufferInfo bufferInfo) {
        return bufferInfo.size > 0 && (bufferInfo.flags & 4) == 0;
    }

    private void waitTime(long j16) throws InterruptedException {
        try {
            wait(j16);
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public Surface createInputSurface() {
        if (this.videoEncoder != null && this.inputSurface == null) {
            Logger.i(this.TAG, "createInputSurface");
            this.inputSurface = this.videoEncoder.createInputSurface();
        }
        return this.inputSurface;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void flush() {
        MediaCodecAnalyse mediaCodecAnalyse = this.videoEncoder;
        if (mediaCodecAnalyse != null) {
            this.isEncodeToEndOfStream = false;
            mediaCodecAnalyse.flush();
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public MediaFormat getEncodeFormat() {
        return this.videoEncodeFormat;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public long getEncodePresentationTimeUs() {
        return this.videoPresentationTimeUs;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public CGSize getEncodeSize() {
        return this.encodeSize;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean isEncodeToEndOfStream() {
        return this.isEncodeToEndOfStream;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean isNeedVideoOutputTexture() {
        return false;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean prepare(ExportConfig exportConfig, MediaFormat mediaFormat) {
        CGSize outputSize = exportConfig.getOutputSize();
        this.outHeight = (int) outputSize.height;
        this.outWidth = (int) outputSize.width;
        this.encodeSize = new CGSize(this.outWidth, this.outHeight);
        this.encodeOption = exportConfig;
        this.mediaFormat = mediaFormat;
        try {
            Logger.i(this.TAG, "prepareVideoEncoder: format = " + mediaFormat);
            MediaCodecAnalyse mediaCodecAnalyseCreateEncoderByType = MediaCodecAnalyse.createEncoderByType(mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "video/avc", SCENE);
            this.videoEncoder = mediaCodecAnalyseCreateEncoderByType;
            mediaCodecAnalyseCreateEncoderByType.configure(mediaFormat, null, null, 1);
            return true;
        } catch (Exception e16) {
            Logger.e(this.TAG, "prepareVideoEncoder: \u5931\u8d25\uff0c\u51c6\u5907\u91cd\u8bd5\u3002format = " + mediaFormat, e16);
            mediaFormat.setInteger(Scopes.PROFILE, 0);
            mediaFormat.setInteger(b.LEVEL, 0);
            try {
                MediaCodecAnalyse mediaCodecAnalyseCreateEncoderByType2 = MediaCodecAnalyse.createEncoderByType("video/avc", SCENE);
                this.videoEncoder = mediaCodecAnalyseCreateEncoderByType2;
                mediaCodecAnalyseCreateEncoderByType2.configure(mediaFormat, null, null, 1);
                return true;
            } catch (Exception e17) {
                Logger.e(this.TAG, "prepareVideoEncoder: retry \u5931\u8d25 format = " + mediaFormat, e17);
                throw new ExportRuntimeException(new ExportErrorStatus(-103, e17, mediaFormat.toString()));
            }
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void processVideoTexture(TextureInfo textureInfo, CMTime cMTime) {
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void release() {
        MediaCodecAnalyse mediaCodecAnalyse = this.videoEncoder;
        if (mediaCodecAnalyse != null) {
            mediaCodecAnalyse.release();
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void reset() {
        MediaCodecAnalyse mediaCodecAnalyse = this.videoEncoder;
        if (mediaCodecAnalyse != null) {
            this.isEncodeToEndOfStream = false;
            mediaCodecAnalyse.reset();
            this.videoEncoder.configure(this.mediaFormat, null, null, 1);
            this.inputSurface = null;
            this.videoEncoder.start();
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void setMediaMuxer(IMediaMuxer iMediaMuxer) {
        this.muxer = iMediaMuxer;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void setVideoSampleRenderContext(RenderContext renderContext) {
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void signalEndOfInputStream() {
        MediaCodecAnalyse mediaCodecAnalyse = this.videoEncoder;
        if (mediaCodecAnalyse != null) {
            mediaCodecAnalyse.signalEndOfInputStream();
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean start() {
        MediaCodecAnalyse mediaCodecAnalyse = this.videoEncoder;
        if (mediaCodecAnalyse == null) {
            return false;
        }
        mediaCodecAnalyse.start();
        return true;
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public void stop() {
        MediaCodecAnalyse mediaCodecAnalyse = this.videoEncoder;
        if (mediaCodecAnalyse != null) {
            mediaCodecAnalyse.stop();
        }
    }

    @Override // com.tencent.tav.decoder.AssetWriterVideoEncoder
    public boolean writeVideoSample(CMSampleBuffer cMSampleBuffer, boolean z16) throws Exception {
        IMediaMuxer iMediaMuxer = this.muxer;
        boolean isStarted = iMediaMuxer != null ? iMediaMuxer.getIsStarted() : false;
        System.currentTimeMillis();
        if (isStarted || this.videoEncodeFormat == null) {
            int iDequeueOutputBuffer = dequeueOutputBuffer(this.videoEncoder, this.videoBufferInfo);
            if (iDequeueOutputBuffer == -1) {
                if (z16) {
                    return false;
                }
            } else {
                if (iDequeueOutputBuffer == -2) {
                    this.videoEncodeFormat = this.videoEncoder.getOutputFormat();
                    Logger.i(this.TAG, "encoder output format changed:" + this.videoEncodeFormat);
                    return false;
                }
                if (iDequeueOutputBuffer < 0) {
                    return false;
                }
                ByteBuffer outputBuffer = getOutputBuffer(this.videoEncoder, iDequeueOutputBuffer);
                if ((this.videoBufferInfo.flags & 2) != 0 && this.muxer.ignoreHeader()) {
                    this.videoBufferInfo.size = 0;
                }
                if (isStarted && validAndCorrectBufferInfo(this.videoBufferInfo)) {
                    try {
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        bufferInfo.set(this.videoBufferInfo.offset, this.videoBufferInfo.size, this.videoBufferInfo.presentationTimeUs, this.videoBufferInfo.flags);
                        IMediaMuxer iMediaMuxer2 = this.muxer;
                        iMediaMuxer2.writeSampleData(iMediaMuxer2.getVideoId(), outputBuffer, bufferInfo);
                        this.videoPresentationTimeUs = this.videoBufferInfo.presentationTimeUs;
                    } catch (Exception e16) {
                        Logger.e(this.TAG, "writeVideoFrame: ", e16);
                    }
                }
                releaseOutputBuffer(this.videoEncoder, iDequeueOutputBuffer, false);
                if ((this.videoBufferInfo.flags & 4) == 0) {
                    return false;
                }
                Logger.i(this.TAG, "writeVideoFrame: BUFFER_FLAG_END_OF_STREAM");
                this.videoPresentationTimeUs = -1L;
                this.isEncodeToEndOfStream = true;
            }
        } else if (z16) {
            return false;
        }
        return true;
    }
}
