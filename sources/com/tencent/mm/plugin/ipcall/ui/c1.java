package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134295d;

    public c1(IPCallContactUI iPCallContactUI) {
        this.f134295d = iPCallContactUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f134295d.finish();
    }
}
