package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ob implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.z0 f69741d;

    public ob(MobileLoginOrForceReg mobileLoginOrForceReg, com.tencent.mm.modelsimple.z0 z0Var) {
        this.f69741d = z0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69741d);
    }
}
