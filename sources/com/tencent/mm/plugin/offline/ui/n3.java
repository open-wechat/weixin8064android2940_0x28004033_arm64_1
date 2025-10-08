package com.tencent.mm.plugin.offline.ui;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class n3 implements qf4.p {

    /* renamed from: a */
    public final /* synthetic */ o3 f143883a;

    public n3(o3 o3Var) {
        this.f143883a = o3Var;
    }

    @Override // qf4.p
    public boolean run(int i16, int i17, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "getDisclaimer   resultCode=" + i16 + ";errCode=" + i17 + ";errMsg=" + str + ";hadAgree = " + z16, null);
        o3 o3Var = this.f143883a;
        if (i16 == 2) {
            o3Var.f143892d.f143896g.doSceneProgress(new pf4.j(1, "reward"), false);
        } else if (i16 == 0 && z16) {
            o3Var.f143892d.f143896g.doSceneProgress(new pf4.j(1, "reward"), false);
        } else {
            Dialog dialog = o3Var.f143892d.f143896g.f143719l1;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        return true;
    }
}
