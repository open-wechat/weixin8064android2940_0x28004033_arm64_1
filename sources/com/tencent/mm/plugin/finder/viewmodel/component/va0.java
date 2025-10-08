package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class va0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ib0 f128089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va0(ib0 ib0Var) {
        super(2);
        this.f128089d = ib0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String suggestion = (String) obj2;
        kotlin.jvm.internal.o.g(suggestion, "suggestion");
        ib0 ib0Var = this.f128089d;
        com.tencent.mm.sdk.platformtools.m2.j(ib0Var.f126636d, "onSuggestion Click :".concat(suggestion), null);
        ((com.tencent.mm.plugin.ringtone.uic.b3) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).fa(ib0Var.getActivity())).C3(2L, iIntValue);
        ib0Var.E3().getFtsEditText().n(suggestion, null);
        ib0Var.E3().getFtsEditText().d();
        com.tencent.mm.plugin.finder.search.l5 l5Var = ib0Var.f126643n;
        if (l5Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        l5Var.a(suggestion);
        ib0Var.G3(suggestion);
        return oh5.f0.f319900a;
    }
}
