package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardDetailUI f168616d;

    public k(WalletBankcardDetailUI walletBankcardDetailUI) {
        this.f168616d = walletBankcardDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().i(this.f168616d, 1);
        r1.s0(1, 1);
    }
}
