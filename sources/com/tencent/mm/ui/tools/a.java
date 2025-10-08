package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AccountDeletedAlphaAlertUI f197016d;

    public a(AccountDeletedAlphaAlertUI accountDeletedAlphaAlertUI) {
        this.f197016d = accountDeletedAlphaAlertUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AccountDeletedAlphaAlertUI.K6(this.f197016d);
    }
}
