package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class c3 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ qu0.g f69450d;

    public c3(LoginByMobileSendSmsUI loginByMobileSendSmsUI, qu0.g gVar) {
        this.f69450d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69450d);
    }
}
