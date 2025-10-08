package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class sa0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ib0 f127752d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa0(ib0 ib0Var) {
        super(2);
        this.f127752d = ib0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String history = (String) obj2;
        kotlin.jvm.internal.o.g(history, "history");
        ((com.tencent.mm.plugin.ringtone.uic.b3) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).fa(this.f127752d.getActivity())).C3(4L, iIntValue);
        return oh5.f0.f319900a;
    }
}
