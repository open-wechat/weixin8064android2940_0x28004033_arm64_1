package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class da implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w5 f69476d;

    /* renamed from: e */
    public final /* synthetic */ v9 f69477e;

    public da(v9 v9Var, w5 w5Var) {
        this.f69477e = v9Var;
        this.f69476d = w5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        w5 w5Var = this.f69476d;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        String str2 = w5Var.f69912b;
        String str3 = w5Var.f69913c;
        int i17 = w5Var.f69918h;
        v9 v9Var = this.f69477e;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(str2, str3, i17, v9Var.f69891e.getSecImgCode(), v9Var.f69891e.getSecImgSid(), v9Var.f69891e.getSecImgEncryptKey(), 1, "", false, false);
        rg0.j1.d().g(v0Var);
        MobileInputUI mobileInputUI = v9Var.f69890d;
        mobileInputUI.f69186o = tw4.e1.P(mobileInputUI, mobileInputUI.getString(R.string.yv), v9Var.f69890d.getString(R.string.gic), true, true, new ca(this, v0Var));
    }
}
