package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.R;
import nt0.n8;
import wq4.ms6;

/* loaded from: classes7.dex */
public class b3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ms6 f134285d;

    /* renamed from: e */
    public final /* synthetic */ d3 f134286e;

    public b3(d3 d3Var, ms6 ms6Var) {
        this.f134286e = d3Var;
        this.f134285d = ms6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        IPCallPackageUI iPCallPackageUI = this.f134286e.f134305d.f134351e;
        iPCallPackageUI.f134178o.f448208d++;
        String str = this.f134285d.f405134m;
        iPCallPackageUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallPackageUI", "startPurchasePackage productID:%s", str);
        ProgressDialog progressDialog = iPCallPackageUI.f134174h;
        if (progressDialog == null) {
            iPCallPackageUI.f134174h = tw4.e1.P(iPCallPackageUI.getContext(), iPCallPackageUI.getString(R.string.yv), iPCallPackageUI.getString(R.string.g5w), true, false, new y2(iPCallPackageUI));
        } else {
            progressDialog.show();
        }
        iPCallPackageUI.f134177n = new yy2.j(str);
        n8.e().g(iPCallPackageUI.f134177n);
    }
}
