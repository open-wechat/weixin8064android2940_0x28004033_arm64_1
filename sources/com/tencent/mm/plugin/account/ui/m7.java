package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class m7 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ MMFBAuthUI f69694d;

    public m7(MMFBAuthUI mMFBAuthUI) {
        this.f69694d = mMFBAuthUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        MMFBAuthUI mMFBAuthUI = this.f69694d;
        if (mMFBAuthUI.f69143h != null) {
            rg0.j1.d().d(mMFBAuthUI.f69143h);
        }
    }
}
