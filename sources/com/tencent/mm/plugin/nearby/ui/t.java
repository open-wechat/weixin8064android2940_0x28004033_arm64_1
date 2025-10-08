package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class t implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f143391d;

    public t(u uVar) {
        this.f143391d = uVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f143391d.f143393d.f143395d.f143265i);
    }
}
