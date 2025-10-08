package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class z5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wq4.v f68688d;

    /* renamed from: e */
    public final /* synthetic */ a6 f68689e;

    public z5(a6 a6Var, wq4.v vVar) {
        this.f68689e = a6Var;
        this.f68688d = vVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a6 a6Var = this.f68689e;
        PaylistAAUI.Y6(a6Var.f68381a, this.f68688d);
        PaylistAAUI paylistAAUI = a6Var.f68381a;
        paylistAAUI.f68357n = com.tencent.mm.wallet_core.ui.b2.j(paylistAAUI, false, false, null);
    }
}
