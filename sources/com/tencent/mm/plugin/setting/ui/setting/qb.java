package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class qb implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ vz0.a0 f151931d;

    public qb(vz0.a0 a0Var) {
        this.f151931d = a0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151931d);
    }
}
