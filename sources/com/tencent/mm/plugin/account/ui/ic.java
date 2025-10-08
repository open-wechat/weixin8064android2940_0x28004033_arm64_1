package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ic implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ qu0.g f69611d;

    /* renamed from: e */
    public final /* synthetic */ tc f69612e;

    public ic(tc tcVar, qu0.g gVar) {
        this.f69612e = tcVar;
        this.f69611d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69611d);
        rg0.j1.d().s(145, this.f69612e);
    }
}
