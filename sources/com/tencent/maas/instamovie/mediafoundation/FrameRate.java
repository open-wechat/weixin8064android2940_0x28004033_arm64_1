package com.tencent.maas.instamovie.mediafoundation;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class FrameRate {

    /* renamed from: b, reason: collision with root package name */
    public static final FrameRate f29643b = new FrameRate(FrameRateType.FRAMERATE_15);

    /* renamed from: c, reason: collision with root package name */
    public static final FrameRate f29644c;

    /* renamed from: d, reason: collision with root package name */
    public static final FrameRate f29645d;

    /* renamed from: e, reason: collision with root package name */
    public static final FrameRate f29646e;

    /* renamed from: f, reason: collision with root package name */
    public static final FrameRate f29647f;

    /* renamed from: g, reason: collision with root package name */
    public static final FrameRate f29648g;

    /* renamed from: h, reason: collision with root package name */
    public static final FrameRate f29649h;

    /* renamed from: a, reason: collision with root package name */
    public final FrameRateType f29650a;

    public enum FrameRateType {
        FRAMERATE_15(0),
        /* JADX INFO: Fake field, exist only in values array */
        FRAMERATE_23_976(1),
        FRMAERATE_24(2),
        FRMAERATE_25(3),
        /* JADX INFO: Fake field, exist only in values array */
        FRAMERATE_29_97(4),
        FRAMERATE_30(5),
        FRAMERATE_48(6),
        FRAMERATE_50(7),
        FRAMERATE_60(8),
        /* JADX INFO: Fake field, exist only in values array */
        FRMAERATE_120(9),
        /* JADX INFO: Fake field, exist only in values array */
        FRAMERATE_240(10);


        /* renamed from: o, reason: collision with root package name */
        public static final Map f29658o = new HashMap();

        /* renamed from: d, reason: collision with root package name */
        public final int f29660d;

        static {
            for (FrameRateType frameRateType : values()) {
                ((HashMap) f29658o).put(Integer.valueOf(frameRateType.f29660d), frameRateType);
            }
        }

        FrameRateType(int i16) {
            this.f29660d = i16;
        }

        public int getTypeId() {
            return this.f29660d;
        }
    }

    static {
        FrameRateType frameRateType = FrameRateType.FRAMERATE_15;
        f29644c = new FrameRate(FrameRateType.FRMAERATE_24);
        f29645d = new FrameRate(FrameRateType.FRMAERATE_25);
        FrameRateType frameRateType2 = FrameRateType.FRAMERATE_15;
        f29646e = new FrameRate(FrameRateType.FRAMERATE_30);
        f29647f = new FrameRate(FrameRateType.FRAMERATE_48);
        f29648g = new FrameRate(FrameRateType.FRAMERATE_50);
        f29649h = new FrameRate(FrameRateType.FRAMERATE_60);
        FrameRateType frameRateType3 = FrameRateType.FRAMERATE_15;
        FrameRateType frameRateType4 = FrameRateType.FRAMERATE_15;
    }

    public FrameRate(FrameRateType frameRateType) {
        this.f29650a = frameRateType;
    }

    private float getNumericValue() {
        return Float.NaN;
    }

    private int getTypeId() {
        return this.f29650a.getTypeId();
    }

    public FrameRateType getType() {
        return this.f29650a;
    }
}
