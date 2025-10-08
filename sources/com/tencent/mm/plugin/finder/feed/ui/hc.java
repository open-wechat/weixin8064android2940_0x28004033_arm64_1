package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class hc {

    /* renamed from: a, reason: collision with root package name */
    public final long f104360a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f104361b;

    public hc(long j16, boolean z16) {
        this.f104360a = j16;
        this.f104361b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hc)) {
            return false;
        }
        hc hcVar = (hc) obj;
        return this.f104360a == hcVar.f104360a && this.f104361b == hcVar.f104361b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f104360a) * 31) + Boolean.hashCode(this.f104361b);
    }

    public String toString() {
        return "ItemData(content=" + this.f104360a + ", isSelect=" + this.f104361b + ')';
    }
}
