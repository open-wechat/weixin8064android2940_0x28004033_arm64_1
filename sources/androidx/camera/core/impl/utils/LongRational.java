package androidx.camera.core.impl.utils;

/* loaded from: classes11.dex */
final class LongRational {
    private final long mDenominator;
    private final long mNumerator;

    public LongRational(long j16, long j17) {
        this.mNumerator = j16;
        this.mDenominator = j17;
    }

    public long getDenominator() {
        return this.mDenominator;
    }

    public long getNumerator() {
        return this.mNumerator;
    }

    public double toDouble() {
        return this.mNumerator / this.mDenominator;
    }

    public String toString() {
        return this.mNumerator + "/" + this.mDenominator;
    }

    public LongRational(double d16) {
        this((long) (d16 * 10000.0d), 10000L);
    }
}
