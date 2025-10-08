package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class l5 implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 f84614d;

    public l5(com.tencent.mm.ui.widget.dialog.h2 h2Var) {
        this.f84614d = h2Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        com.tencent.mm.ui.widget.dialog.h2 h2Var = this.f84614d;
        if (h2Var.getWindow() != null) {
            h2Var.getWindow().setDimAmount(0.0f);
        }
    }
}
