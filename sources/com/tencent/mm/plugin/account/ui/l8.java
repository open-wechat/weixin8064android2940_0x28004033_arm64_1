package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class l8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMFBLoginUI f69678d;

    public l8(MMFBLoginUI mMFBLoginUI) {
        this.f69678d = mMFBLoginUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String[] strArr = MMFBLoginUI.f69159q;
        MMFBLoginUI mMFBLoginUI = this.f69678d;
        mMFBLoginUI.getClass();
        rg0.j1.e().g(new k8(mMFBLoginUI));
    }
}
