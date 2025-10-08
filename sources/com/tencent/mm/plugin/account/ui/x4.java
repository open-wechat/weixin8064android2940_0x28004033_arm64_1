package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class x4 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69942d;

    public x4(LoginIndepPass loginIndepPass) {
        this.f69942d = loginIndepPass;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f69942d.f69092g = null;
    }
}
