package v52;

/* loaded from: classes3.dex */
public final class m1 extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ s1 f378563a;

    public m1(s1 s1Var) {
        this.f378563a = s1Var;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f378563a.f378646m, "lxltest onChanged", null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f378563a.f378646m, "lxltest onItemRangeChanged positionStart:" + i16 + ", itemCount:" + i17, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) {
        c(i16, i17);
        com.tencent.mm.sdk.platformtools.m2.j(this.f378563a.f378646m, "lxltest onItemRangeChanged positionStart:" + i16 + ", itemCount:" + i17 + ", payload:" + obj, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f378563a.f378646m, "lxltest onItemRangeInserted positionStart:" + i16 + ", itemCount:" + i17, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f378563a.f378646m, "lxltest onItemRangeMoved fromPosition:" + i16 + ", toPosition:" + i17 + ", itemCount:" + i18, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f378563a.f378646m, "lxltest onItemRangeRemoved positionStart:" + i16 + ", itemCount:" + i17, null);
    }
}
