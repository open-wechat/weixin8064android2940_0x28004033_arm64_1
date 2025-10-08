package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ d f168731d;

    public b(d dVar) {
        this.f168731d = dVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f168731d.a();
    }
}
