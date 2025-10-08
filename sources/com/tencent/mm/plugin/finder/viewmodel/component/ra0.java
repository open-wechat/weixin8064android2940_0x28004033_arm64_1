package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class ra0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ib0 f127654d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra0(ib0 ib0Var) {
        super(2);
        this.f127654d = ib0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String history = (String) obj2;
        kotlin.jvm.internal.o.g(history, "history");
        q80.a1 a1Var = (q80.a1) bv4.n0.c(q80.a1.class);
        ib0 ib0Var = this.f127654d;
        ((com.tencent.mm.plugin.ringtone.uic.b3) ((p80.m0) a1Var).fa(ib0Var.getActivity())).C3(3L, iIntValue);
        com.tencent.mm.plugin.finder.search.t5 t5Var = ib0Var.f126642m;
        if (t5Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t5Var.f118449m = history;
        ib0Var.E3().getFtsEditText().n(history, null);
        ib0Var.E3().getFtsEditText().d();
        ib0Var.G3(history);
        return oh5.f0.f319900a;
    }
}
