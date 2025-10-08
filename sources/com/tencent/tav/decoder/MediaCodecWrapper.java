package com.tencent.tav.decoder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.tav.codec.MediaCodecAnalyse;
import com.tencent.tav.decoder.logger.Logger;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
class MediaCodecWrapper {
    private static final int MAX_RETRY_COUNT = 10;
    private static final String SCENE = "tav-video-decoder";
    private static final long WAIT_TRANSIENT_MS = 20;
    private final String TAG = "MediaCodecWrapper@" + Integer.toHexString(hashCode());
    private MediaCodecAnalyse mediaCodec;
    private final VideoDecoder videoDecoder;

    public MediaCodecWrapper(VideoDecoder videoDecoder) {
        this.videoDecoder = videoDecoder;
    }

    private boolean isLollipop() {
        return true;
    }

    private void resetMediaCodec(MediaFormat mediaFormat) {
        if (isLollipop()) {
            this.mediaCodec.reset();
            return;
        }
        try {
            this.mediaCodec.stop();
        } catch (Exception unused) {
        }
        this.mediaCodec.release();
        this.mediaCodec = MediaCodecAnalyse.createDecoderByType(mediaFormat.getString("mime"), SCENE);
    }

    private void tryLogMediaCodecError(MediaCodec.CodecException codecException) {
        Logger.e(this.TAG, "CodecException - isTransient = " + codecException.isTransient() + " , isRecoverable = " + codecException.isRecoverable() + " , errorCode = " + codecException.getErrorCode());
    }

    public synchronized boolean decoderConfigure(MediaFormat mediaFormat, Surface surface) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mediaCodec = MediaCodecAnalyse.createDecoderByType(mediaFormat.getString("mime"), SCENE);
        int i16 = 0;
        while (true) {
            i16++;
            try {
                Logger.d(this.TAG, "createdDecoder---time---" + i16);
                if (i16 > 10) {
                    return false;
                }
                this.mediaCodec.configure(mediaFormat, surface, null, 0);
                Logger.d(this.TAG, "decoderConfigure cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return true;
            } catch (Exception e16) {
                Logger.e(this.TAG, "decoderConfigure", e16);
                if (!(e16 instanceof MediaCodec.CodecException) || (!((MediaCodec.CodecException) e16).isTransient() && !((MediaCodec.CodecException) e16).isRecoverable())) {
                    this.mediaCodec.release();
                    throw e16;
                }
            }
        }
        this.mediaCodec.release();
        throw e16;
    }

    public synchronized int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(1000L);
        } catch (Error | Exception e16) {
            Logger.e(this.TAG, "dequeueInputBuffer", e16);
            if (isLollipop() && (e16 instanceof MediaCodec.CodecException)) {
                tryLogMediaCodecError((MediaCodec.CodecException) e16);
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    return dequeueInputBuffer();
                }
            }
            throw e16;
        }
    }

    public synchronized int dequeueOutputBuffer(MediaCodec.BufferInfo bufferInfo) {
        try {
        } catch (Exception e16) {
            Logger.e(this.TAG, "dequeueOutputBuffer", e16);
            if (isLollipop() && (e16 instanceof MediaCodec.CodecException)) {
                tryLogMediaCodecError((MediaCodec.CodecException) e16);
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    return dequeueOutputBuffer(bufferInfo);
                }
            }
            throw e16;
        }
        return this.mediaCodec.dequeueOutputBuffer(bufferInfo, 1000L);
    }

    public void flushDecoder() {
        this.mediaCodec.flush();
    }

    public synchronized ByteBuffer getInputBuffer(int i16) {
        try {
            return DecoderUtils.getInputBuffer(this.mediaCodec, i16);
        } catch (Error | Exception e16) {
            Logger.e(this.TAG, "getInputBuffer", e16);
            if (isLollipop() && (e16 instanceof MediaCodec.CodecException)) {
                tryLogMediaCodecError((MediaCodec.CodecException) e16);
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    return getInputBuffer(i16);
                }
            }
            throw e16;
        }
    }

    public synchronized ByteBuffer getOnputBuffer(int i16) {
        try {
            return DecoderUtils.getOutputBuffer(this.mediaCodec, i16);
        } catch (Error | Exception e16) {
            Logger.e(this.TAG, "getOutputBuffer", e16);
            if (isLollipop() && (e16 instanceof MediaCodec.CodecException)) {
                tryLogMediaCodecError((MediaCodec.CodecException) e16);
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    return getOnputBuffer(i16);
                }
            }
            throw e16;
        }
    }

    public synchronized MediaFormat getOutputFormat() {
        try {
        } catch (Exception e16) {
            e16.toString();
            return null;
        }
        return this.mediaCodec.getOutputFormat();
    }

    public synchronized void queueInputBuffer(int i16, int i17, int i18, long j16, int i19) {
        try {
            this.mediaCodec.queueInputBuffer(i16, i17, i18, j16, i19);
        } catch (Error | Exception e16) {
            Logger.e(this.TAG, "queueInputBuffer", e16);
            if (isLollipop() && (e16 instanceof MediaCodec.CodecException)) {
                tryLogMediaCodecError((MediaCodec.CodecException) e16);
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    queueInputBuffer(i16, i17, i18, j16, i19);
                }
            }
            throw e16;
        }
    }

    public void release() {
        if (this.mediaCodec != null) {
            new Thread() { // from class: com.tencent.tav.decoder.MediaCodecWrapper.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        MediaCodecWrapper.this.videoDecoder.releaseOutputBuffer();
                        MediaCodecWrapper.this.mediaCodec.stop();
                    } catch (Exception e16) {
                        Logger.e(MediaCodecWrapper.this.TAG, "mediaCodec.stop", e16);
                    }
                    try {
                        try {
                            MediaCodecWrapper.this.mediaCodec.release();
                        } catch (Exception e17) {
                            Logger.e(MediaCodecWrapper.this.TAG, "mediaCodec.release", e17);
                        }
                        MediaCodecWrapper.this.mediaCodec = null;
                    } finally {
                        MediaCodecWrapper.this.mediaCodec = null;
                    }
                }
            }.start();
        }
    }

    public synchronized void releaseOutputBuffer(int i16, boolean z16) {
        try {
            this.mediaCodec.releaseOutputBuffer(i16, z16);
            if (z16) {
                this.videoDecoder.lastFrameValid = true;
            }
        } catch (Error | Exception e16) {
            Logger.e(this.TAG, "releaseOutputBuffer", e16);
            if (isLollipop() && (e16 instanceof MediaCodec.CodecException)) {
                tryLogMediaCodecError((MediaCodec.CodecException) e16);
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    releaseOutputBuffer(i16, z16);
                }
            }
            throw e16;
        }
    }

    public synchronized void reset(Surface surface, MediaFormat mediaFormat) {
        if (this.videoDecoder.isReleased) {
            return;
        }
        Logger.d(this.TAG, "reset");
        try {
            resetMediaCodec(mediaFormat);
            decoderConfigure(mediaFormat, surface);
            startDecoder(surface, mediaFormat);
        } catch (Exception e16) {
            Logger.e(this.TAG, "reset", e16);
        }
    }

    public synchronized void startDecoder(Surface surface, MediaFormat mediaFormat) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mediaCodec.start();
            Logger.i(this.TAG, "startDecoder cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e16) {
            Logger.e(this.TAG, "startDecoder: start", e16);
            if (isLollipop() && (e16 instanceof MediaCodec.CodecException)) {
                tryLogMediaCodecError((MediaCodec.CodecException) e16);
                if (((MediaCodec.CodecException) e16).isTransient()) {
                    waitTime(20L);
                    startDecoder(surface, mediaFormat);
                    return;
                } else if (((MediaCodec.CodecException) e16).isRecoverable()) {
                    reset(surface, mediaFormat);
                    return;
                }
            }
            this.videoDecoder.release(false);
            throw e16;
        }
    }

    public synchronized void waitTime(long j16) {
        try {
            this.videoDecoder.wait(j16);
        } catch (InterruptedException unused) {
        }
    }
}
