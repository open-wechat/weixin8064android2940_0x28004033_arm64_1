package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class ke implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f69665d;

    public ke(RegByMobileRegAIOUI regByMobileRegAIOUI, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f69665d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f69665d);
    }
}
