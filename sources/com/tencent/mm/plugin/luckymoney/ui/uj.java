package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class uj extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.b6 f138890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f138891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vj f138892f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(vj vjVar, com.tencent.mm.plugin.luckymoney.model.b6 b6Var, Context context) {
        super(false);
        this.f138892f = vjVar;
        this.f138890d = b6Var;
        this.f138891e = context;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.luckymoney.model.b6 b6Var;
        fm3 fm3Var;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        com.tencent.mm.plugin.luckymoney.model.b6 b6Var2 = this.f138890d;
        g0Var.c(11701, 14, 0, 0, 0, 2, Integer.valueOf(b6Var2.f136541h));
        vj vjVar = this.f138892f;
        tj tjVar = vjVar.f138927a;
        if (tjVar != null) {
            tq4.tf.a(tjVar.f138846d, 1);
            em3 em3Var = vjVar.f138927a.f138848f;
            if (em3Var != null && (fm3Var = em3Var.f398299g) != null && !com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399170g)) {
                i13.h.a(66, vjVar.f138927a.f138848f.f398299g.f399170g);
            }
        }
        tj tjVar2 = vjVar.f138927a;
        if (tjVar2 == null || !tjVar2.f138845c) {
            b6Var = b6Var2;
        } else {
            b6Var = b6Var2;
            g0Var.c(13051, Integer.valueOf(tjVar2.f138846d), 2, "", "", "", b6Var2.f136540g, b6Var2.f136539f, "", "", Integer.valueOf(vjVar.f138927a.f138847e));
        }
        if (b6Var.f136539f.equals("Native")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyOperationViewMgr", "go native:" + b6Var.f136540g, null);
            if ("weixin://festival/gotoshake".equalsIgnoreCase(b6Var.f136540g)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyOperationViewMgr", " go new year shake", null);
            }
        } else {
            com.tencent.mm.wallet_core.ui.r1.Y(this.f138891e, b6Var.f136540g, true);
        }
        Object[] objArr = new Object[6];
        objArr[0] = 2;
        objArr[1] = b6Var.f136540g;
        em3 em3Var2 = vjVar.f138927a.f138848f;
        objArr[2] = em3Var2 != null ? em3Var2.f398296d : "";
        objArr[3] = i13.h.f266210c;
        objArr[4] = 0;
        objArr[5] = i13.h.f266208a;
        g0Var.c(16589, objArr);
    }
}
