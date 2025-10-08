package com.tencent.mm.plugin.luckymoney.model;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class e3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f136581d;

    public e3(i iVar) {
        this.f136581d = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.f136581d.e();
    }
}
