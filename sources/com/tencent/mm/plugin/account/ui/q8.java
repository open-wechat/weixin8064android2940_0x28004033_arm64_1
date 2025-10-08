package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class q8 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ MMFBLoginUI f69777d;

    public q8(MMFBLoginUI mMFBLoginUI) {
        this.f69777d = mMFBLoginUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        MMFBLoginUI mMFBLoginUI = this.f69777d;
        if (mMFBLoginUI.f69164i != null) {
            rg0.j1.d().d(mMFBLoginUI.f69164i);
        }
    }
}
