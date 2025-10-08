package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class vd implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegByFacebookSetPwdUI f69900d;

    public vd(RegByFacebookSetPwdUI regByFacebookSetPwdUI) {
        this.f69900d = regByFacebookSetPwdUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f69900d.finish();
    }
}
