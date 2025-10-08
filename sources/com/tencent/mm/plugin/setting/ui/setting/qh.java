package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class qh implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ vz0.a0 f151936d;

    public qh(rh rhVar, vz0.a0 a0Var) {
        this.f151936d = a0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151936d);
    }
}
