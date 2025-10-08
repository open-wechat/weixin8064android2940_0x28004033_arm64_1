package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdNewUI;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.mm4;

/* loaded from: classes10.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f143917d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(t3 t3Var) {
        super(1);
        this.f143917d = t3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        t3 t3Var = this.f143917d;
        t3Var.f143927a.hideLoading();
        if (fVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEnableUIC", "enable token response: " + fVar.f66520a + ", " + fVar.f66521b + ", " + ((mm4) fVar.f66523d).f405027d, null);
            int i16 = fVar.f66520a;
            WalletCheckPwdNewUI walletCheckPwdNewUI = t3Var.f143927a;
            if (i16 == 0 && fVar.f66521b == 0) {
                mm4 mm4Var = (mm4) fVar.f66523d;
                int i17 = mm4Var.f405027d;
                if (i17 == 0) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_ENABLECODEPAGE_STRING_SYNC, "");
                    walletCheckPwdNewUI.setResult(-1);
                    walletCheckPwdNewUI.finish();
                } else if (!w95.t.a(walletCheckPwdNewUI, fVar.f66524e, 1000, i17, mm4Var.f405028e) && !x8.K0(((mm4) fVar.f66523d).f405028e)) {
                    tw4.e1.s(walletCheckPwdNewUI, ((mm4) fVar.f66523d).f405028e, "", new q3(t3Var));
                }
            } else {
                tw4.e1.x(walletCheckPwdNewUI, walletCheckPwdNewUI.getString(R.string.krl), "", walletCheckPwdNewUI.getString(R.string.f46426vj), new r3(t3Var));
                walletCheckPwdNewUI.f169946h.a();
            }
        }
        return null;
    }
}
