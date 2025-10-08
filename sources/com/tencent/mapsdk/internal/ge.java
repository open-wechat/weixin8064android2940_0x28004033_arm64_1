package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class ge {

    /* renamed from: a, reason: collision with root package name */
    public static final ge f31010a = a(0, 0);

    /* renamed from: b, reason: collision with root package name */
    public final int f31011b;

    /* renamed from: c, reason: collision with root package name */
    public final int f31012c;

    private ge(int i16, int i17) {
        this.f31011b = i16;
        this.f31012c = i17;
    }

    public static ge a(int i16, int i17) {
        if (i16 <= i17) {
            return new ge(i16, i17);
        }
        throw new IllegalStateException("Range\u7684\u8303\u56f4\u6700\u5c0f\u503c\u4e0d\u80fd\u5927\u4e8e\u6700\u5927\u503c");
    }

    private ge b(ge geVar) {
        return a(Math.min(this.f31011b, geVar.f31011b), Math.max(this.f31012c, geVar.f31012c));
    }

    private int b() {
        return this.f31012c;
    }

    public final boolean a(int i16) {
        return this.f31011b <= i16 && i16 <= this.f31012c;
    }

    private ge a(ge geVar) {
        int i16;
        int i17 = this.f31012c;
        int i18 = geVar.f31011b;
        if (i17 >= i18 && (i16 = this.f31011b) <= geVar.f31012c) {
            return a(Math.max(i16, i18), Math.min(this.f31012c, geVar.f31012c));
        }
        return f31010a;
    }

    private int a() {
        return this.f31011b;
    }
}
