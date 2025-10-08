package com.tencent.tav.coremedia;

import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public class CMTime implements Cloneable {
    public static final int DEFAULT_TIME_SCALE = 600;
    private static final long SECONDS_MS = 1000;
    private static final long SECONDS_US = 1000000;
    private final float time;
    public final int timeScale;
    private final long timeUs;
    public final long value;
    public static final CMTime CMTimeZero = new CMTime(0, 600);
    public static final CMTime CMTimeOne = new CMTime(600, 600);
    public static final CMTime CMTimeInvalid = new CMTime(Long.MIN_VALUE, 600, -1.0f, -1);

    public CMTime() {
        this(0L, 600);
    }

    public static int GCD(int i16, int i17) {
        return i16 == 0 ? i17 : GCD(i17 % i16, i16);
    }

    public static int LCM(int i16, int i17) {
        return (i16 / GCD(i16, i17)) * i17;
    }

    public static CMTime add(CMTime cMTime, CMTime cMTime2) {
        CMTime cMTime3 = CMTimeInvalid;
        if (cMTime == cMTime3) {
            return cMTime2.m291clone();
        }
        if (cMTime2 == cMTime3) {
            return cMTime.m291clone();
        }
        int iLCM = LCM(cMTime.timeScale, cMTime2.timeScale);
        CMTime cMTimeConvertTimeScale = convertTimeScale(cMTime, iLCM);
        return new CMTime(cMTimeConvertTimeScale.getValue() + convertTimeScale(cMTime2, iLCM).getValue(), cMTimeConvertTimeScale.timeScale);
    }

    public static CMTime convertTimeScale(CMTime cMTime, int i16) {
        CMTime cMTime2 = CMTimeInvalid;
        return cMTime == cMTime2 ? cMTime2 : cMTime == CMTimeZero ? new CMTime(0L, i16) : new CMTime((cMTime.getValue() * i16) / cMTime.getTimeScale(), i16);
    }

    public static CMTime fromMs(long j16) {
        return new CMTime((j16 * 1.0f) / 1000.0f);
    }

    public static CMTime fromSeconds(float f16) {
        return new CMTime(f16);
    }

    public static CMTime fromUs(long j16) {
        return new CMTime((j16 * 1.0f) / 1000000.0f);
    }

    public static CMTime max(CMTime cMTime, CMTime cMTime2) {
        return cMTime.bigThan(cMTime2) ? cMTime : cMTime2;
    }

    public static CMTime min(CMTime cMTime, CMTime cMTime2) {
        return cMTime.smallThan(cMTime2) ? cMTime : cMTime2;
    }

    public static CMTime sub(CMTime cMTime, CMTime cMTime2) {
        CMTime cMTime3 = CMTimeInvalid;
        if (cMTime == cMTime3) {
            return new CMTime(-cMTime2.getValue());
        }
        if (cMTime2 == cMTime3) {
            return cMTime.m291clone();
        }
        int iLCM = LCM(cMTime.timeScale, cMTime2.timeScale);
        CMTime cMTimeConvertTimeScale = convertTimeScale(cMTime, iLCM);
        return new CMTime(cMTimeConvertTimeScale.getValue() - convertTimeScale(cMTime2, iLCM).getValue(), cMTimeConvertTimeScale.timeScale);
    }

    public boolean bigThan(CMTime cMTime) {
        return getTimeUs() > cMTime.getTimeUs();
    }

    public int compare(CMTime cMTime) {
        long timeUs = getTimeUs() - cMTime.getTimeUs();
        if (timeUs > 0) {
            return 1;
        }
        return timeUs == 0 ? 0 : -1;
    }

    public CMTime divide(float f16) {
        CMTime cMTime = CMTimeInvalid;
        return this == cMTime ? cMTime : new CMTime((long) (getValue() / f16), this.timeScale);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CMTime)) {
            return false;
        }
        CMTime cMTime = (CMTime) obj;
        return this.value == cMTime.value && this.timeScale == cMTime.timeScale;
    }

    public boolean equalsTo(CMTime cMTime) {
        return getTimeUs() == cMTime.getTimeUs();
    }

    public int getTimeScale() {
        return this.timeScale;
    }

    public float getTimeSeconds() {
        return this.time;
    }

    public long getTimeUs() {
        return this.timeUs;
    }

    public long getValue() {
        return this.value;
    }

    public CMTime limitMax(CMTime cMTime) {
        return bigThan(cMTime) ? cMTime : this;
    }

    public CMTime limitMin(CMTime cMTime) {
        return smallThan(cMTime) ? cMTime : this;
    }

    public CMTime multi(float f16) {
        CMTime cMTime = CMTimeInvalid;
        return this == cMTime ? cMTime : new CMTime((long) (getValue() * f16), this.timeScale);
    }

    public boolean smallThan(CMTime cMTime) {
        return getTimeUs() < cMTime.getTimeUs();
    }

    public String toString() {
        return "[value = " + this.value + " timeScale = " + this.timeScale + " timeUs = " + this.timeUs + "]";
    }

    public CMTime(long j16) {
        this(j16, 600);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CMTime m291clone() {
        return new CMTime(this.value, this.timeScale, this.time, this.timeUs);
    }

    public CMTime(float f16) {
        this((long) (f16 * 600.0f), 600);
    }

    public CMTime divide(CMTime cMTime) {
        int iLCM = LCM(this.timeScale, cMTime.timeScale);
        return new CMTime(convertTimeScale(this, iLCM).value / convertTimeScale(cMTime, iLCM).value, iLCM);
    }

    public CMTime multi(CMTime cMTime) {
        int iLCM = LCM(this.timeScale, cMTime.timeScale);
        return new CMTime(convertTimeScale(this, iLCM).value * convertTimeScale(cMTime, iLCM).value, iLCM);
    }

    public CMTime(long j16, int i16) {
        this.value = j16;
        this.timeScale = i16;
        this.time = (j16 * 1.0f) / i16;
        this.timeUs = (j16 * 1000000) / i16;
    }

    public CMTime add(long j16) {
        if (this == CMTimeInvalid) {
            return m291clone();
        }
        return new CMTime(getValue() + ((j16 * this.timeScale) / TimeUnit.SECONDS.toMicros(1L)), this.timeScale);
    }

    public CMTime sub(CMTime cMTime) {
        return sub(this, cMTime);
    }

    private CMTime(long j16, int i16, float f16, long j17) {
        this.value = j16;
        this.timeUs = j17;
        this.time = f16;
        this.timeScale = i16;
    }

    public CMTime add(CMTime cMTime) {
        return add(this, cMTime);
    }
}
