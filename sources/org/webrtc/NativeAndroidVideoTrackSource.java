package org.webrtc;

import org.webrtc.VideoFrame;
import org.webrtc.VideoProcessor;
import org.webrtc.VideoSource;

/* loaded from: classes15.dex */
class NativeAndroidVideoTrackSource {
    private final long nativeAndroidVideoTrackSource;

    public NativeAndroidVideoTrackSource(long j16) {
        this.nativeAndroidVideoTrackSource = j16;
    }

    public static VideoProcessor.FrameAdaptationParameters createFrameAdaptationParameters(int i16, int i17, int i18, int i19, int i26, int i27, long j16, boolean z16) {
        return new VideoProcessor.FrameAdaptationParameters(i16, i17, i18, i19, i26, i27, j16, z16);
    }

    private static native VideoProcessor.FrameAdaptationParameters nativeAdaptFrame(long j16, int i16, int i17, int i18, long j17);

    private static native void nativeAdaptOutputFormat(long j16, int i16, int i17, Integer num, int i18, int i19, Integer num2, Integer num3);

    private static native void nativeOnFrameCaptured(long j16, int i16, long j17, VideoFrame.Buffer buffer);

    private static native void nativeSetIsScreencast(long j16, boolean z16);

    private static native void nativeSetState(long j16, boolean z16);

    public VideoProcessor.FrameAdaptationParameters adaptFrame(VideoFrame videoFrame) {
        return nativeAdaptFrame(this.nativeAndroidVideoTrackSource, videoFrame.getBuffer().getWidth(), videoFrame.getBuffer().getHeight(), videoFrame.getRotation(), videoFrame.getTimestampNs());
    }

    public void adaptOutputFormat(VideoSource.AspectRatio aspectRatio, Integer num, VideoSource.AspectRatio aspectRatio2, Integer num2, Integer num3) {
        nativeAdaptOutputFormat(this.nativeAndroidVideoTrackSource, aspectRatio.width, aspectRatio.height, num, aspectRatio2.width, aspectRatio2.height, num2, num3);
    }

    public void onFrameCaptured(VideoFrame videoFrame) {
        nativeOnFrameCaptured(this.nativeAndroidVideoTrackSource, videoFrame.getRotation(), videoFrame.getTimestampNs(), videoFrame.getBuffer());
    }

    public void setIsScreencast(boolean z16) {
        nativeSetIsScreencast(this.nativeAndroidVideoTrackSource, z16);
    }

    public void setState(boolean z16) {
        nativeSetState(this.nativeAndroidVideoTrackSource, z16);
    }
}
