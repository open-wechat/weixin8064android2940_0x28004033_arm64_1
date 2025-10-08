package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes7.dex */
public class x2 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallPackageUI f134594d;

    public x2(IPCallPackageUI iPCallPackageUI) {
        this.f134594d = iPCallPackageUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        IPCallPackageUI iPCallPackageUI = this.f134594d;
        try {
            if (iPCallPackageUI.f134176m != null) {
                n8.e().d(iPCallPackageUI.f134176m);
            }
            iPCallPackageUI.finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallPackageUI", "cancel getPackageProductListNetScene error: %s", e16.getMessage());
        }
    }
}
