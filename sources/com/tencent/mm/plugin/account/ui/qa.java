package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class qa implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ qu0.g f69778d;

    public qa(v9 v9Var, qu0.g gVar) {
        this.f69778d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69778d);
    }
}
