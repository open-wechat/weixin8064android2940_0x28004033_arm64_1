package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class k6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69655d;

    public k6(LoginUI loginUI) {
        this.f69655d = loginUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LoginUI loginUI = this.f69655d;
        if (loginUI.f69120p == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LoginUI", "secimg is null!", null);
            return;
        }
        w5 w5Var = loginUI.f69121q;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        w5 w5Var2 = loginUI.f69121q;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69913c, w5Var2.f69918h, loginUI.f69120p.getSecImgCode(), loginUI.f69120p.getSecImgSid(), loginUI.f69120p.getSecImgEncryptKey(), 2, "", false, false);
        rg0.j1.d().g(v0Var);
        LoginUI loginUI2 = this.f69655d;
        loginUI2.f69116i = tw4.e1.P(loginUI2, loginUI2.getString(R.string.f46545yv), loginUI.getString(R.string.gic), true, true, new j6(this, v0Var));
    }
}
