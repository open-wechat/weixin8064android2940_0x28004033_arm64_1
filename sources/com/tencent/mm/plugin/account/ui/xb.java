package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class xb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.w0 f69952d;

    public xb(MobileLoginOrForceReg mobileLoginOrForceReg, com.tencent.mm.modelsimple.w0 w0Var) {
        this.f69952d = w0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69952d);
    }
}
