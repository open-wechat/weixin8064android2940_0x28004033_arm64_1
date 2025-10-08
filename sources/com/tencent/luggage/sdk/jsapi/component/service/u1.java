package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes5.dex */
public final class u1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29055a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29056b;

    public u1(boolean z16, boolean z17) {
        this.f29055a = z16;
        this.f29056b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return this.f29055a == u1Var.f29055a && this.f29056b == u1Var.f29056b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f29055a) * 31) + Boolean.hashCode(this.f29056b);
    }

    public String toString() {
        return "ServicePreloadExtraArgs(skipPreloadAdWorker=" + this.f29055a + ", skipPreloadSkyline=" + this.f29056b + ')';
    }
}
