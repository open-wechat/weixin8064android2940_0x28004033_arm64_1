package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ch implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dh f69464d;

    public ch(dh dhVar) {
        this.f69464d = dhVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        dh dhVar = this.f69464d;
        dhVar.f69490b.f69350m.dismiss();
        dhVar.f69490b.finish();
    }
}
