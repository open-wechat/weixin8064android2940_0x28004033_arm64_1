package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes5.dex */
public final class pe {

    /* renamed from: a, reason: collision with root package name */
    public int f77822a;

    /* renamed from: b, reason: collision with root package name */
    public long f77823b;

    public pe(int i16, long j16) {
        this.f77822a = i16;
        this.f77823b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pe)) {
            return false;
        }
        pe peVar = (pe) obj;
        return this.f77822a == peVar.f77822a && this.f77823b == peVar.f77823b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f77822a) * 31) + Long.hashCode(this.f77823b);
    }

    public String toString() {
        return "InvokeData(count=" + this.f77822a + ", totalCost=" + this.f77823b + ')';
    }
}
