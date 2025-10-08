package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class s3 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134530a;

    public s3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134530a = iPCallRechargeUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "start restore", null);
        IPCallRechargeUI iPCallRechargeUI = this.f134530a;
        iPCallRechargeUI.f134190s.d();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 14L, 1L, true);
        Intent intent = new Intent();
        intent.putExtra("key_action_type", 200002);
        intent.putExtra("key_force_google", true);
        oq4.l.n(iPCallRechargeUI, "wallet_index", ".ui.WalletIapUI", intent, 2002);
        if (iPCallRechargeUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "[showLoadingDialog] acitivity is finished.", null);
        } else {
            iPCallRechargeUI.f134194w = tw4.e1.P(iPCallRechargeUI.getContext(), iPCallRechargeUI.getString(R.string.f46545yv), iPCallRechargeUI.getString(R.string.g3z), true, false, null);
        }
    }
}
