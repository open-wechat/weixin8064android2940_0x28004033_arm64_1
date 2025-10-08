package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes2.dex */
public final class m9 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f96919a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f96920b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f96921c;

    public m9(boolean z16, boolean z17, com.tencent.mm.protobuf.g gVar) {
        this.f96919a = z16;
        this.f96920b = z17;
        this.f96921c = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m9)) {
            return false;
        }
        m9 m9Var = (m9) obj;
        return this.f96919a == m9Var.f96919a && this.f96920b == m9Var.f96920b && kotlin.jvm.internal.o.b(this.f96921c, m9Var.f96921c);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f96919a) * 31) + Boolean.hashCode(this.f96920b)) * 31;
        com.tencent.mm.protobuf.g gVar = this.f96921c;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public String toString() {
        return "PreCheckResult(confirm=" + this.f96919a + ", fromDialog=" + this.f96920b + ", finderSecretData=" + this.f96921c + ')';
    }

    public /* synthetic */ m9(boolean z16, boolean z17, com.tencent.mm.protobuf.g gVar, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? false : z16, (i16 & 2) != 0 ? false : z17, (i16 & 4) != 0 ? null : gVar);
    }
}
