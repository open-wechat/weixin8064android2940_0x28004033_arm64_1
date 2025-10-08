package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class gc implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ qu0.g f69560d;

    public gc(tc tcVar, qu0.g gVar) {
        this.f69560d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69560d);
    }
}
