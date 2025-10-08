package com.tencent.mm.plugin.offline.ui;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class h3 implements qf4.p {

    /* renamed from: a */
    public final /* synthetic */ i3 f143831a;

    public h3(i3 i3Var) {
        this.f143831a = i3Var;
    }

    @Override // qf4.p
    public boolean run(int i16, int i17, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "getDisclaimer   resultCode=" + i16 + ";errCode=" + i17 + ";errMsg=" + str + ";hadAgree = " + z16, null);
        i3 i3Var = this.f143831a;
        if (i16 == 2) {
            i3Var.f143837d.f143844g.doSceneProgress(new pf4.j(1, "collect"), false);
        } else if (i16 == 0 && z16) {
            i3Var.f143837d.f143844g.doSceneProgress(new pf4.j(1, "collect"), false);
        } else {
            Dialog dialog = i3Var.f143837d.f143844g.f143719l1;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        return true;
    }
}
