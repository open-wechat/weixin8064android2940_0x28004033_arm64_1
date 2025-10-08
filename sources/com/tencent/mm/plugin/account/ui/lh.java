package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class lh implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLoginUI f69684d;

    public lh(SimpleLoginUI simpleLoginUI) {
        this.f69684d = simpleLoginUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SimpleLoginUI simpleLoginUI = this.f69684d;
        w5 w5Var = simpleLoginUI.f69358o;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        w5 w5Var2 = simpleLoginUI.f69358o;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69913c, w5Var2.f69918h, simpleLoginUI.f69357n.getSecImgCode(), simpleLoginUI.f69357n.getSecImgSid(), simpleLoginUI.f69357n.getSecImgEncryptKey(), 0, "", false, false);
        rg0.j1.d().g(v0Var);
        SimpleLoginUI simpleLoginUI2 = this.f69684d;
        simpleLoginUI2.f69356m = tw4.e1.P(simpleLoginUI2, simpleLoginUI2.getString(R.string.f46545yv), simpleLoginUI.getString(R.string.gic), true, true, new kh(this, v0Var));
    }
}
