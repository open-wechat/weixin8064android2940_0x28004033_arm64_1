package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class q0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148591e;

    public q0(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148591e = remittanceBaseUI;
        this.f148590d = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.remittance.model.q0 q0Var = this.f148590d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f147656f.f147644c);
        RemittanceBaseUI remittanceBaseUI = this.f148591e;
        if (zK0) {
            com.tencent.mm.wallet_core.a.k(remittanceBaseUI, "order", "ShowOrdersInfoProcess", null, null);
            return;
        }
        dr.c0 c0Var = (dr.c0) bv4.n0.c(dr.c0.class);
        String str = q0Var.f147656f.f147644c;
        ((cr.a) c0Var).getClass();
        c01.b.c(remittanceBaseUI, str, 5, true);
    }
}
