package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccountDeletedAlphaAlertUI f197036d;

    public b(AccountDeletedAlphaAlertUI accountDeletedAlphaAlertUI) {
        this.f197036d = accountDeletedAlphaAlertUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AccountDeletedAlphaAlertUI.K6(this.f197036d);
    }
}
