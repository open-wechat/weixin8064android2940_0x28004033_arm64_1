package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RequestFaceVerifyForPayEvent;
import dl.kr;

/* loaded from: classes10.dex */
public class c0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdSelectUI f168964d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(WalletForgotPwdSelectUI walletForgotPwdSelectUI) {
        super(false);
        this.f168964d = walletForgotPwdSelectUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = WalletForgotPwdSelectUI.f168849g;
        WalletForgotPwdSelectUI walletForgotPwdSelectUI = this.f168964d;
        if (walletForgotPwdSelectUI.getProcess() != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(15774, Integer.valueOf(walletForgotPwdSelectUI.getProcess().f200444c.getInt("key_forgot_scene", 1)), 2);
            g0Var.idkeyStat(917L, 33L, 1L, false);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdSelectUI", "gotToFaceCheck", null);
        RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent = new RequestFaceVerifyForPayEvent();
        kr krVar = requestFaceVerifyForPayEvent.f52041g;
        krVar.f213443j = walletForgotPwdSelectUI;
        krVar.f213434a = walletForgotPwdSelectUI.getInput().getInt("key_face_action_scene");
        krVar.f213435b = walletForgotPwdSelectUI.getInput().getString("key_face_action_package");
        krVar.f213436c = walletForgotPwdSelectUI.getInput().getString("key_face_action_package_sign");
        krVar.f213437d = walletForgotPwdSelectUI.getString(R.string.km5);
        krVar.f213441h = 233;
        requestFaceVerifyForPayEvent.e();
    }
}
