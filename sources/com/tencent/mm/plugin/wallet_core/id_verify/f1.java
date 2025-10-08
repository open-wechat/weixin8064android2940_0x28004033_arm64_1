package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f169354d;

    /* renamed from: e */
    public final /* synthetic */ WalletRealNameVerifyUI f169355e;

    public f1(WalletRealNameVerifyUI walletRealNameVerifyUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f169355e = walletRealNameVerifyUI;
        this.f169354d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameVerifyUI", "NetSceneRealNameVerify dialog lOk", null);
        int i17 = WalletRealNameVerifyUI.f169210x;
        this.f169355e.L6(this.f169354d);
        rf4.y0.a(1);
    }
}
