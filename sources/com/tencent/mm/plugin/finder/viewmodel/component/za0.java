package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class za0 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ ib0 f128487a;

    public za0(ib0 ib0Var) {
        this.f128487a = ib0Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ib0 ib0Var = this.f128487a;
        ib0Var.f126647r = true;
        ((com.tencent.mm.plugin.ringtone.uic.d2) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).da(ib0Var.getActivity())).D3(false);
        return true;
    }
}
