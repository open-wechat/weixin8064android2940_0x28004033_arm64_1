package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class vb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileLoginOrForceReg f69899d;

    public vb(MobileLoginOrForceReg mobileLoginOrForceReg) {
        this.f69899d = mobileLoginOrForceReg;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        MobileLoginOrForceReg mobileLoginOrForceReg = this.f69899d;
        w5 w5Var = mobileLoginOrForceReg.N;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        w5 w5Var2 = mobileLoginOrForceReg.N;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69914d, w5Var2.f69918h, mobileLoginOrForceReg.C.getSecImgCode(), mobileLoginOrForceReg.C.getSecImgSid(), mobileLoginOrForceReg.C.getSecImgEncryptKey(), 1, "", false, true);
        rg0.j1.d().g(v0Var);
        MobileLoginOrForceReg mobileLoginOrForceReg2 = this.f69899d;
        tw4.e1.P(mobileLoginOrForceReg2, mobileLoginOrForceReg2.getString(R.string.f46545yv), mobileLoginOrForceReg.getString(R.string.gic), true, true, new ub(this, v0Var));
    }
}
