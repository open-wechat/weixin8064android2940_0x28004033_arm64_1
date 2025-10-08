package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class vf implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.z0 f69902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69903e;

    public vf(RegSetInfoUI regSetInfoUI, com.tencent.mm.modelsimple.z0 z0Var) {
        this.f69903e = regSetInfoUI;
        this.f69902d = z0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69902d);
        rg0.j1.d().s(126, this.f69903e);
    }
}
