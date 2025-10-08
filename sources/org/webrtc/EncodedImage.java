package org.webrtc;

import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public class EncodedImage implements RefCounted {
    public final ByteBuffer buffer;
    public final long captureTimeMs;
    public final long captureTimeNs;
    public final int encodedHeight;
    public final int encodedWidth;
    public final FrameType frameType;

    /* renamed from: qp, reason: collision with root package name */
    public final Integer f321710qp;
    private final RefCountDelegate refCountDelegate;
    public final int rotation;

    public static class Builder {
        private ByteBuffer buffer;
        private long captureTimeNs;
        private int encodedHeight;
        private int encodedWidth;
        private FrameType frameType;

        /* renamed from: qp, reason: collision with root package name */
        private Integer f321711qp;
        private Runnable releaseCallback;
        private int rotation;

        private Builder() {
        }

        public EncodedImage createEncodedImage() {
            return new EncodedImage(this.buffer, this.releaseCallback, this.encodedWidth, this.encodedHeight, this.captureTimeNs, this.frameType, this.rotation, this.f321711qp);
        }

        public Builder setBuffer(ByteBuffer byteBuffer, Runnable runnable) {
            this.buffer = byteBuffer;
            this.releaseCallback = runnable;
            return this;
        }

        @Deprecated
        public Builder setCaptureTimeMs(long j16) {
            this.captureTimeNs = TimeUnit.MILLISECONDS.toNanos(j16);
            return this;
        }

        public Builder setCaptureTimeNs(long j16) {
            this.captureTimeNs = j16;
            return this;
        }

        public Builder setEncodedHeight(int i16) {
            this.encodedHeight = i16;
            return this;
        }

        public Builder setEncodedWidth(int i16) {
            this.encodedWidth = i16;
            return this;
        }

        public Builder setFrameType(FrameType frameType) {
            this.frameType = frameType;
            return this;
        }

        public Builder setQp(Integer num) {
            this.f321711qp = num;
            return this;
        }

        public Builder setRotation(int i16) {
            this.rotation = i16;
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public enum FrameType {
        EmptyFrame(0),
        VideoFrameKey(3),
        VideoFrameDelta(4);

        private final int nativeIndex;

        FrameType(int i16) {
            this.nativeIndex = i16;
        }

        public static FrameType fromNativeIndex(int i16) {
            for (FrameType frameType : values()) {
                if (frameType.getNative() == i16) {
                    return frameType;
                }
            }
            throw new IllegalArgumentException("Unknown native frame type: " + i16);
        }

        public int getNative() {
            return this.nativeIndex;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private ByteBuffer getBuffer() {
        return this.buffer;
    }

    private long getCaptureTimeNs() {
        return this.captureTimeNs;
    }

    private int getEncodedHeight() {
        return this.encodedHeight;
    }

    private int getEncodedWidth() {
        return this.encodedWidth;
    }

    private int getFrameType() {
        return this.frameType.getNative();
    }

    private Integer getQp() {
        return this.f321710qp;
    }

    private int getRotation() {
        return this.rotation;
    }

    @Override // org.webrtc.RefCounted
    public void release() {
        this.refCountDelegate.release();
    }

    @Override // org.webrtc.RefCounted
    public void retain() {
        this.refCountDelegate.retain();
    }

    private EncodedImage(ByteBuffer byteBuffer, Runnable runnable, int i16, int i17, long j16, FrameType frameType, int i18, Integer num) {
        this.buffer = byteBuffer;
        this.encodedWidth = i16;
        this.encodedHeight = i17;
        this.captureTimeMs = TimeUnit.NANOSECONDS.toMillis(j16);
        this.captureTimeNs = j16;
        this.frameType = frameType;
        this.rotation = i18;
        this.f321710qp = num;
        this.refCountDelegate = new RefCountDelegate(runnable);
    }
}
