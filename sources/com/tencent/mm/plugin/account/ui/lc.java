package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class lc implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ qu0.g f69680d;

    /* renamed from: e */
    public final /* synthetic */ tc f69681e;

    public lc(tc tcVar, qu0.g gVar) {
        this.f69681e = tcVar;
        this.f69680d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69680d);
        rg0.j1.d().s(145, this.f69681e);
    }
}
