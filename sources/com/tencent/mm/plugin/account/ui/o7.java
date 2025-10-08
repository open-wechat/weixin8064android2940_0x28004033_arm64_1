package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class o7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMFBAuthUI f69735d;

    public o7(MMFBAuthUI mMFBAuthUI) {
        this.f69735d = mMFBAuthUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        MMFBAuthUI mMFBAuthUI = this.f69735d;
        mMFBAuthUI.f69141f = ProgressDialog.show(mMFBAuthUI, mMFBAuthUI.getString(R.string.yv), mMFBAuthUI.getString(R.string.c8e), true);
        mMFBAuthUI.f69141f.setOnCancelListener(mMFBAuthUI.f69142g);
        rg0.j1.d().g(new rz0.e1(3));
    }
}
