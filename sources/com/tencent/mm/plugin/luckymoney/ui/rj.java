package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;

/* loaded from: classes10.dex */
public class rj extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.b6 f138763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f138764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(sj sjVar, com.tencent.mm.plugin.luckymoney.model.b6 b6Var, Context context) {
        super(false);
        this.f138763d = b6Var;
        this.f138764e = context;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        com.tencent.mm.plugin.luckymoney.model.b6 b6Var = this.f138763d;
        g0Var.c(11701, 14, 0, 0, 0, 2, Integer.valueOf(b6Var.f136541h));
        int i16 = b6Var.f136543m;
        Context context = this.f138764e;
        if (i16 == 1) {
            com.tencent.mm.wallet_core.ui.r1.c0(context, b6Var.f136540g);
            return;
        }
        qo4.m1 m1Var = (qo4.m1) bv4.n0.c(qo4.m1.class);
        String str = b6Var.f136540g;
        qj qjVar = new qj(this);
        ((xp4.p) m1Var).getClass();
        new xp4.o(context, str, 0, qjVar).f();
    }
}
