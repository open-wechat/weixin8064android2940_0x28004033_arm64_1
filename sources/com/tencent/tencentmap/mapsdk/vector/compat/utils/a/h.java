package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

/* loaded from: classes11.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final double f202009a;

    /* renamed from: b, reason: collision with root package name */
    public final double f202010b;

    public h(double d16, double d17) {
        this.f202009a = d16;
        this.f202010b = d17;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f202009a == hVar.f202009a && this.f202010b == hVar.f202010b;
    }

    public String toString() {
        return "Point{x=" + this.f202009a + ", y=" + this.f202010b + '}';
    }
}
