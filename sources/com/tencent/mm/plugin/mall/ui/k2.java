package com.tencent.mm.plugin.mall.ui;

import android.view.View;

/* loaded from: classes9.dex */
public class k2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ l2 f139652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(l2 l2Var) {
        super(false);
        this.f139652d = l2Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        l2 l2Var = this.f139652d;
        if (l2Var.f139614e.getVisibility() == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25075, 2, 1);
        }
        MallIndexUIv2.f7(l2Var.f139665i);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(15);
    }
}
