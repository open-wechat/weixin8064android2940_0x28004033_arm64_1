package org.webrtc;

/* loaded from: classes13.dex */
class DynamicBitrateAdjuster extends BaseBitrateAdjuster {
    private static final double BITRATE_ADJUSTMENT_MAX_SCALE = 4.0d;
    private static final double BITRATE_ADJUSTMENT_SEC = 3.0d;
    private static final int BITRATE_ADJUSTMENT_STEPS = 20;
    private static final double BITS_PER_BYTE = 8.0d;
    private int bitrateAdjustmentScaleExp;
    private double deviationBytes;
    private double timeSinceLastAdjustmentMs;

    private double getBitrateAdjustmentScale() {
        return Math.pow(BITRATE_ADJUSTMENT_MAX_SCALE, this.bitrateAdjustmentScaleExp / 20.0d);
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return (int) (this.targetBitrateBps * getBitrateAdjustmentScale());
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void reportEncodedFrame(int i16) {
        double d16 = this.targetFramerateFps;
        if (d16 == 0.0d) {
            return;
        }
        int i17 = this.targetBitrateBps;
        double d17 = this.deviationBytes + (i16 - ((i17 / BITS_PER_BYTE) / d16));
        this.deviationBytes = d17;
        this.timeSinceLastAdjustmentMs += 1000.0d / d16;
        double d18 = i17 / BITS_PER_BYTE;
        double d19 = BITRATE_ADJUSTMENT_SEC * d18;
        double dMin = Math.min(d17, d19);
        this.deviationBytes = dMin;
        double dMax = Math.max(dMin, -d19);
        this.deviationBytes = dMax;
        if (this.timeSinceLastAdjustmentMs <= 3000.0d) {
            return;
        }
        if (dMax > d18) {
            int i18 = this.bitrateAdjustmentScaleExp - ((int) ((dMax / d18) + 0.5d));
            this.bitrateAdjustmentScaleExp = i18;
            this.bitrateAdjustmentScaleExp = Math.max(i18, -20);
            this.deviationBytes = d18;
        } else {
            double d26 = -d18;
            if (dMax < d26) {
                int i19 = this.bitrateAdjustmentScaleExp + ((int) (((-dMax) / d18) + 0.5d));
                this.bitrateAdjustmentScaleExp = i19;
                this.bitrateAdjustmentScaleExp = Math.min(i19, 20);
                this.deviationBytes = d26;
            }
        }
        this.timeSinceLastAdjustmentMs = 0.0d;
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void setTargets(int i16, double d16) {
        int i17 = this.targetBitrateBps;
        if (i17 > 0 && i16 < i17) {
            this.deviationBytes = (this.deviationBytes * i16) / i17;
        }
        super.setTargets(i16, d16);
    }
}
