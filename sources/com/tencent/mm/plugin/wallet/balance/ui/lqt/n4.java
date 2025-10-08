package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f168267d;

    /* renamed from: e */
    public final /* synthetic */ p4 f168268e;

    public n4(p4 p4Var, int i16) {
        this.f168268e = p4Var;
        this.f168267d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        WalletLqtPlanDetailUI.L6(this.f168268e.f168305e, this.f168267d);
    }
}
