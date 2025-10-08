package th1;

import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.n4;

/* loaded from: classes7.dex */
public final class h1 extends n4 implements d90.z0 {

    /* renamed from: m */
    public final d90.a1 f364478m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(k4 selectContactUI, d90.b1 resultFilter) {
        super(selectContactUI, true, 14);
        kotlin.jvm.internal.o.g(selectContactUI, "selectContactUI");
        kotlin.jvm.internal.o.g(resultFilter, "resultFilter");
        ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
        c90.o0 o0Var = new c90.o0(this, zf1.l.t());
        o0Var.f20974v = resultFilter;
        this.f364478m = o0Var;
    }

    @Override // d90.z0
    public com.tencent.mm.ui.contact.item.d a(int i16, int i17) {
        return ((c90.o0) this.f364478m).f(i16, i17);
    }

    @Override // d90.z0
    public com.tencent.mm.ui.contact.item.d c(int i16) {
        return ((c90.o0) this.f364478m).d(i16);
    }

    @Override // d90.z0
    public com.tencent.mm.ui.contact.item.d d(int i16) {
        return ((c90.o0) this.f364478m).c(i16);
    }

    @Override // d90.z0
    public void f(String str, boolean z16) {
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((c90.o0) this.f364478m).f20978z;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        com.tencent.mm.ui.contact.item.d dVarE = ((c90.o0) this.f364478m).e(i16);
        kotlin.jvm.internal.o.f(dVarE, "createDataItemImpl(...)");
        return dVarE;
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
        ((c90.o0) this.f364478m).i();
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        ((c90.o0) this.f364478m).g(str, iArr, z16);
    }
}
