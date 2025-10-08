package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;

/* loaded from: classes13.dex */
public class ie implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69618d;

    public ie(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69618d = regByMobileRegAIOUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = RegByMobileRegAIOUI.X;
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69618d;
        String string = regByMobileRegAIOUI.getString(R.string.f46545yv);
        String string2 = regByMobileRegAIOUI.getString(R.string.gic);
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0("facebook@wechat_auth", regByMobileRegAIOUI.I, 0, "", "", "", 0, "", true, false);
        regByMobileRegAIOUI.f69268s = tw4.e1.P(regByMobileRegAIOUI, string, string2, true, true, new ke(regByMobileRegAIOUI, v0Var));
        rg0.j1.d().g(v0Var);
        ThirdAppRegisterStruct thirdAppRegisterStruct = regByMobileRegAIOUI.Q;
        thirdAppRegisterStruct.f58311d = regByMobileRegAIOUI.K;
        thirdAppRegisterStruct.f58312e = 8L;
        thirdAppRegisterStruct.k();
    }
}
