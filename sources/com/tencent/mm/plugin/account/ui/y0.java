package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class y0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactsSyncUI f69964d;

    public y0(ContactsSyncUI contactsSyncUI) {
        this.f69964d = contactsSyncUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f69964d.finish();
    }
}
