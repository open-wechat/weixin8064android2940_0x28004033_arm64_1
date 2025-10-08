package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class ea implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ v9 f69501d;

    public ea(v9 v9Var) {
        this.f69501d = v9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f69501d.f69891e = null;
    }
}
