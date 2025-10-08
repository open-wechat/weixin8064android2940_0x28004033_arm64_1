package com.google.android.flexbox;

/* loaded from: classes12.dex */
public class e implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public int f25879d;

    /* renamed from: e, reason: collision with root package name */
    public int f25880e;

    public e(c cVar) {
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        e eVar = (e) obj;
        int i16 = this.f25880e;
        int i17 = eVar.f25880e;
        return i16 != i17 ? i16 - i17 : this.f25879d - eVar.f25879d;
    }

    public String toString() {
        return "Order{order=" + this.f25880e + ", index=" + this.f25879d + '}';
    }
}
