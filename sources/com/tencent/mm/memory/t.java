package com.tencent.mm.memory;

/* loaded from: classes4.dex */
public class t implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f64970d;

    /* renamed from: e, reason: collision with root package name */
    public final int f64971e;

    /* renamed from: f, reason: collision with root package name */
    public final String f64972f;

    public t(int i16, int i17) {
        this.f64970d = i16;
        this.f64971e = i17;
        this.f64972f = String.format("SightBitmapSize: [%s, %s]", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == null || !(obj instanceof t)) {
            return 0;
        }
        t tVar = (t) obj;
        int i16 = this.f64971e;
        int i17 = this.f64970d;
        int i18 = tVar.f64971e;
        int i19 = tVar.f64970d;
        if (i17 == i19 && i16 == i18) {
            return 0;
        }
        return i17 * i16 > i19 * i18 ? 1 : -1;
    }

    public String toString() {
        return this.f64972f;
    }
}
