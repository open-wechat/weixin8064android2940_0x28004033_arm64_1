package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes3.dex */
public class r3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134520d;

    public r3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134520d = iPCallRechargeUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        IPCallRechargeUI iPCallRechargeUI = this.f134520d;
        try {
            if (iPCallRechargeUI.f134195x != null) {
                n8.e().d(iPCallRechargeUI.f134195x);
            }
            iPCallRechargeUI.finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallRechargeUI", "cancel getProductListScene error: %s", e16.getMessage());
        }
    }
}
