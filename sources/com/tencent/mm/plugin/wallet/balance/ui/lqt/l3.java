package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes10.dex */
public class l3 implements s20.e {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f168239d;

    /* renamed from: e */
    public final /* synthetic */ WalletLqtPlanAddUI f168240e;

    public l3(WalletLqtPlanAddUI walletLqtPlanAddUI, Bankcard bankcard) {
        this.f168240e = walletLqtPlanAddUI;
        this.f168239d = bankcard;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        com.tencent.mm.sdk.platformtools.x3.h(new k3(this, bitmap));
    }
}
