package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import wq4.lc;

/* loaded from: classes10.dex */
public class b9 implements a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lc f170121a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletSwitchVerifyPhoneUI f170122b;

    public b9(WalletSwitchVerifyPhoneUI walletSwitchVerifyPhoneUI, lc lcVar) {
        this.f170122b = walletSwitchVerifyPhoneUI;
        this.f170121a = lcVar;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        WalletSwitchVerifyPhoneUI walletSwitchVerifyPhoneUI = this.f170122b;
        lc lcVar = this.f170121a;
        int i16 = WalletSwitchVerifyPhoneUI.f170070h;
        walletSwitchVerifyPhoneUI.getClass();
        Bankcard bankcard = new Bankcard();
        bankcard.field_bindSerial = lcVar.f403941g;
        bankcard.field_mobile = lcVar.f403939e;
        bankcard.field_bankcardType = lcVar.f403940f;
        bankcard.field_desc = lcVar.f403942h;
        walletSwitchVerifyPhoneUI.getInput().putParcelable("key_bankcard", bankcard);
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.a(bankcard.field_bankcardType) == null) {
            walletSwitchVerifyPhoneUI.doSceneProgress(new jf4.z("", "", null), true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchVerifyPhoneUI", "go to reset directly", null);
            walletSwitchVerifyPhoneUI.L6();
        }
    }
}
