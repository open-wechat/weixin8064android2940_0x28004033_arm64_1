package com.tencent.mm.plugin.ipcall.ui;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class l3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134424a;

    public l3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134424a = iPCallRechargeUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 1002) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.IPCallRechargeUI", "unknow message, cannt handle.", null);
            return;
        }
        IPCallRechargeUI iPCallRechargeUI = this.f134424a;
        iPCallRechargeUI.f134191t.setVisibility(0);
        if (x8.K0(iPCallRechargeUI.f134186o) || x8.K0(iPCallRechargeUI.f134187p)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "showGotoExchangeRecordsAlert", null);
        tw4.e1.B(iPCallRechargeUI, iPCallRechargeUI.f134187p, iPCallRechargeUI.f134186o, iPCallRechargeUI.getString(R.string.g4c), iPCallRechargeUI.getString(R.string.g4d), false, null, new m3(iPCallRechargeUI));
    }
}
