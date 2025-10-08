package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class wb implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileLoginOrForceReg f69928d;

    public wb(MobileLoginOrForceReg mobileLoginOrForceReg) {
        this.f69928d = mobileLoginOrForceReg;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f69928d.C = null;
    }
}
