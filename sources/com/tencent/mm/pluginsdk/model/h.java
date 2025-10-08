package com.tencent.mm.pluginsdk.model;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f179036a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f179037b;

    public h(boolean z16, boolean z17) {
        this.f179036a = z16;
        this.f179037b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f179036a == hVar.f179036a && this.f179037b == hVar.f179037b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f179036a) * 31) + Boolean.hashCode(this.f179037b);
    }

    public String toString() {
        return "ShowFinderDigestResult(showDigest=" + this.f179036a + ", showRedDot=" + this.f179037b + ')';
    }
}
