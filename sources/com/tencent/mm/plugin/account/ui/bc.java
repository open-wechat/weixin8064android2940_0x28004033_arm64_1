package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class bc implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ dc f69436d;

    public bc(dc dcVar) {
        this.f69436d = dcVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f69436d.f69482g = null;
    }
}
