package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f115355a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f115356b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f115357c;

    public b(com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17) {
        this.f115355a = gVar;
        this.f115356b = z16;
        this.f115357c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f115355a, bVar.f115355a) && this.f115356b == bVar.f115356b && this.f115357c == bVar.f115357c;
    }

    public int hashCode() {
        com.tencent.mm.protobuf.g gVar = this.f115355a;
        return ((((gVar == null ? 0 : gVar.hashCode()) * 31) + Boolean.hashCode(this.f115356b)) * 31) + Boolean.hashCode(this.f115357c);
    }

    public String toString() {
        return "Extra(lastBuffer=" + this.f115355a + ", upContinue=" + this.f115356b + ", downContinue=" + this.f115357c + ')';
    }
}
