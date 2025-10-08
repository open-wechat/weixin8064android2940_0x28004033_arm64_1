package com.tencent.mm.feature.finder.live;

/* loaded from: classes.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f63015a;

    /* renamed from: b, reason: collision with root package name */
    public final int f63016b;

    public r1(int i16, int i17) {
        this.f63015a = i16;
        this.f63016b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return this.f63015a == r1Var.f63015a && this.f63016b == r1Var.f63016b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f63015a) * 31) + Integer.hashCode(this.f63016b);
    }

    public String toString() {
        return "RequestAndRefreshActivityIconResult(interval=" + this.f63015a + ", actType=" + this.f63016b + ')';
    }
}
