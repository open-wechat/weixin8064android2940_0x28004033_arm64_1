package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class h3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginByMobileSendSmsUI f69576d;

    public h3(LoginByMobileSendSmsUI loginByMobileSendSmsUI, int i16) {
        this.f69576d = loginByMobileSendSmsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LoginByMobileSendSmsUI loginByMobileSendSmsUI = this.f69576d;
        w5 w5Var = loginByMobileSendSmsUI.f69051h;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        String str2 = loginByMobileSendSmsUI.f69061u;
        if (str2 != null) {
            str2.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(loginByMobileSendSmsUI.f69061u);
        String str3 = loginByMobileSendSmsUI.f69051h.f69913c;
        if (str3 != null) {
            str3.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(loginByMobileSendSmsUI.f69051h.f69913c);
        w5 w5Var2 = loginByMobileSendSmsUI.f69051h;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69913c, w5Var2.f69918h, loginByMobileSendSmsUI.f69057q.getSecImgCode(), loginByMobileSendSmsUI.f69057q.getSecImgSid(), loginByMobileSendSmsUI.f69057q.getSecImgEncryptKey(), 0, "", false, false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(loginByMobileSendSmsUI.f69051h.f69913c) && !com.tencent.mm.sdk.platformtools.x8.K0(loginByMobileSendSmsUI.f69061u)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginByMobileSendSmsUI", "summervoice resetMd5BeforeDoSceneByVoice mAuthPwd:", com.tencent.mm.sdk.platformtools.x8.G1(loginByMobileSendSmsUI.f69061u));
            v0Var.W(loginByMobileSendSmsUI.f69061u);
        }
        rg0.j1.d().g(v0Var);
        LoginByMobileSendSmsUI loginByMobileSendSmsUI2 = this.f69576d;
        loginByMobileSendSmsUI2.f69062v = tw4.e1.P(loginByMobileSendSmsUI2, loginByMobileSendSmsUI2.getString(R.string.yv), loginByMobileSendSmsUI.getString(R.string.gic), true, true, new g3(this, v0Var));
    }
}
