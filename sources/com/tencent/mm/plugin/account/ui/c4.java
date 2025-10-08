package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class c4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69451d;

    public c4(LoginHistoryUI loginHistoryUI, int i16) {
        this.f69451d = loginHistoryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LoginHistoryUI loginHistoryUI = this.f69451d;
        w5 w5Var = loginHistoryUI.f69081u;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        String str2 = loginHistoryUI.P;
        if (str2 != null) {
            str2.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(loginHistoryUI.P);
        String str3 = loginHistoryUI.f69081u.f69913c;
        if (str3 != null) {
            str3.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(loginHistoryUI.f69081u.f69913c);
        w5 w5Var2 = loginHistoryUI.f69081u;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69913c, w5Var2.f69918h, loginHistoryUI.f69080t.getSecImgCode(), loginHistoryUI.f69080t.getSecImgSid(), loginHistoryUI.f69080t.getSecImgEncryptKey(), 0, "", false, false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(loginHistoryUI.f69081u.f69913c) && !com.tencent.mm.sdk.platformtools.x8.K0(loginHistoryUI.P)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "summervoice resetMd5BeforeDoSceneByVoice mAuthPwd:", com.tencent.mm.sdk.platformtools.x8.G1(loginHistoryUI.P));
            v0Var.W(loginHistoryUI.P);
        }
        rg0.j1.d().g(v0Var);
        LoginHistoryUI loginHistoryUI2 = this.f69451d;
        loginHistoryUI2.f69079s = tw4.e1.P(loginHistoryUI2, loginHistoryUI2.getString(R.string.f46545yv), loginHistoryUI.getString(R.string.gic), true, true, new b4(this, v0Var));
    }
}
