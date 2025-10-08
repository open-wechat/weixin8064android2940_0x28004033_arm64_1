package org.webrtc;

/* loaded from: classes13.dex */
class FramerateBitrateAdjuster extends BaseBitrateAdjuster {
    private static final int DEFAULT_FRAMERATE_FPS = 30;

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void setTargets(int i16, double d16) {
        this.targetFramerateFps = 30.0d;
        this.targetBitrateBps = (int) ((i16 * 30) / d16);
    }
}
