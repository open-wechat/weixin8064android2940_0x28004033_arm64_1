package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class ac implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ dc f69412d;

    public ac(dc dcVar) {
        this.f69412d = dcVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dc dcVar = this.f69412d;
        w5 w5Var = dcVar.f69483h;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        w5 w5Var2 = dcVar.f69483h;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69914d, w5Var2.f69918h, dcVar.f69482g.getSecImgCode(), dcVar.f69482g.getSecImgSid(), dcVar.f69482g.getSecImgEncryptKey(), 1, "", false, true);
        rg0.j1.d().g(v0Var);
        MobileVerifyUI mobileVerifyUI = dcVar.f69479d;
        tw4.e1.P(mobileVerifyUI, mobileVerifyUI.getString(R.string.yv), dcVar.f69479d.getString(R.string.gic), true, true, new zb(this, v0Var));
    }
}
