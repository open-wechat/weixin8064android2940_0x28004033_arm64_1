package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class w4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69910d;

    public w4(LoginIndepPass loginIndepPass) {
        this.f69910d = loginIndepPass;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        LoginIndepPass loginIndepPass = this.f69910d;
        w5 w5Var = loginIndepPass.f69093h;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        w5 w5Var2 = loginIndepPass.f69093h;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69913c, w5Var2.f69918h, loginIndepPass.f69092g.getSecImgCode(), loginIndepPass.f69092g.getSecImgSid(), loginIndepPass.f69092g.getSecImgEncryptKey(), 1, "", false, false);
        rg0.j1.d().g(v0Var);
        LoginIndepPass loginIndepPass2 = this.f69910d;
        loginIndepPass2.f69091f = tw4.e1.P(loginIndepPass2, loginIndepPass2.getString(R.string.f46545yv), loginIndepPass.getString(R.string.gic), true, true, new v4(this, v0Var));
    }
}
