package com.tencent.thumbplayer.api;

/* loaded from: classes15.dex */
public class TPJitterBufferConfig {
    private long mAdjustIntervalThresholdMs;
    private long mFrozenThresholdMs;
    private long mMaxIncreaseDurationMs;
    private long mMinDecreaseDurationMs;
    private long mPerDecreaseDurationMs;
    private long mPerIncreaseDurationMs;

    public static final class Builder {
        public static final long DEFAULT_ADJUST_INTERVAL_THRESHOLD_MS = 60000;
        public static final long DEFAULT_FROZEN_THRESHOLD_MS = 800;
        public static final long DEFAULT_MAX_DECREASE_DURATION_MS = 8000;
        public static final long DEFAULT_MIN_DECREASE_DURATION_MS = 2000;
        public static final long DEFAULT_PER_DECREASE_DURATION_MS = 500;
        public static final long DEFAULT_PER_INCREASE_DURATION_MS = 1000;
        private long mMinDecreaseDurationMs = 2000;
        private long mMaxIncreaseDurationMs = 8000;
        private long mPerIncreaseDurationMs = 1000;
        private long mPerDecreaseDurationMs = 500;
        private long mAdjustIntervalThresholdMs = 60000;
        private long mFrozenThresholdMs = 800;

        public TPJitterBufferConfig build() {
            return new TPJitterBufferConfig(this.mMinDecreaseDurationMs, this.mMaxIncreaseDurationMs, this.mPerIncreaseDurationMs, this.mPerDecreaseDurationMs, this.mAdjustIntervalThresholdMs, this.mFrozenThresholdMs);
        }

        public Builder setAdjustIntervalThresholdMs(long j16) {
            this.mAdjustIntervalThresholdMs = j16;
            return this;
        }

        public Builder setFrozenThresholdMs(long j16) {
            this.mFrozenThresholdMs = j16;
            return this;
        }

        public Builder setMaxIncreaseDurationMs(long j16) {
            this.mMaxIncreaseDurationMs = j16;
            return this;
        }

        public Builder setMinDecreaseDurationMs(long j16) {
            this.mMinDecreaseDurationMs = j16;
            return this;
        }

        public Builder setPerDecreaseDurationMs(long j16) {
            this.mPerDecreaseDurationMs = j16;
            return this;
        }

        public Builder setPerIncreaseDurationMs(long j16) {
            this.mPerIncreaseDurationMs = j16;
            return this;
        }
    }

    public TPJitterBufferConfig(long j16, long j17, long j18, long j19, long j26, long j27) {
        this.mMinDecreaseDurationMs = j16;
        this.mMaxIncreaseDurationMs = j17;
        this.mPerIncreaseDurationMs = j18;
        this.mPerDecreaseDurationMs = j19;
        this.mAdjustIntervalThresholdMs = j26;
        this.mFrozenThresholdMs = j27;
    }

    public long getAdjustIntervalThresholdMs() {
        return this.mAdjustIntervalThresholdMs;
    }

    public long getFrozenThresholdMs() {
        return this.mFrozenThresholdMs;
    }

    public long getMaxIncreaseDurationMs() {
        return this.mMaxIncreaseDurationMs;
    }

    public long getMinDecreaseDurationMs() {
        return this.mMinDecreaseDurationMs;
    }

    public long getPerDecreaseDurationMs() {
        return this.mPerDecreaseDurationMs;
    }

    public long getPerIncreaseDurationMs() {
        return this.mPerIncreaseDurationMs;
    }
}
