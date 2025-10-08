package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class bf implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.z0 f69439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69440e;

    public bf(RegByMobileSendSmsUI regByMobileSendSmsUI, com.tencent.mm.modelsimple.z0 z0Var) {
        this.f69440e = regByMobileSendSmsUI;
        this.f69439d = z0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69439d);
        rg0.j1.d().s(126, this.f69440e);
    }
}
