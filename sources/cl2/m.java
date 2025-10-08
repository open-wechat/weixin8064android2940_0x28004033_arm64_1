package cl2;

import wq4.nt0;
import wq4.ot0;
import wq4.ri2;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f24709a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f24710b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24711c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f24712d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f24713e;

    /* renamed from: f, reason: collision with root package name */
    public final nt0 f24714f;

    /* renamed from: g, reason: collision with root package name */
    public final ri2 f24715g;

    /* renamed from: h, reason: collision with root package name */
    public final ot0 f24716h;

    public m(int i16, com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17, boolean z18, nt0 nt0Var, ri2 ri2Var, ot0 ot0Var) {
        this.f24709a = i16;
        this.f24710b = gVar;
        this.f24711c = z16;
        this.f24712d = z17;
        this.f24713e = z18;
        this.f24714f = nt0Var;
        this.f24715g = ri2Var;
        this.f24716h = ot0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f24709a == mVar.f24709a && kotlin.jvm.internal.o.b(this.f24710b, mVar.f24710b) && this.f24711c == mVar.f24711c && this.f24712d == mVar.f24712d && this.f24713e == mVar.f24713e && kotlin.jvm.internal.o.b(this.f24714f, mVar.f24714f) && kotlin.jvm.internal.o.b(this.f24715g, mVar.f24715g) && kotlin.jvm.internal.o.b(this.f24716h, mVar.f24716h);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f24709a) * 31;
        com.tencent.mm.protobuf.g gVar = this.f24710b;
        int iHashCode2 = (((((((iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31) + Boolean.hashCode(this.f24711c)) * 31) + Boolean.hashCode(this.f24712d)) * 31) + Boolean.hashCode(this.f24713e)) * 31;
        nt0 nt0Var = this.f24714f;
        int iHashCode3 = (iHashCode2 + (nt0Var == null ? 0 : nt0Var.hashCode())) * 31;
        ri2 ri2Var = this.f24715g;
        int iHashCode4 = (iHashCode3 + (ri2Var == null ? 0 : ri2Var.hashCode())) * 31;
        ot0 ot0Var = this.f24716h;
        return iHashCode4 + (ot0Var != null ? ot0Var.hashCode() : 0);
    }

    public String toString() {
        return "Extra(pos=" + this.f24709a + ", lastBuffer=" + this.f24710b + ", upContinue=" + this.f24711c + ", downContinue=" + this.f24712d + ", hasExpand=" + this.f24713e + ", promptInfo=" + this.f24714f + ", presentHalfSheetInfo=" + this.f24715g + ", sortCtrl=" + this.f24716h + ')';
    }
}
