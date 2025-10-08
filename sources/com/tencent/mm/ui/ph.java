package com.tencent.mm.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ph implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProgressDialog f196356d;

    /* renamed from: e */
    public final /* synthetic */ SingleChatInfoUI f196357e;

    public ph(SingleChatInfoUI singleChatInfoUI, ProgressDialog progressDialog) {
        this.f196357e = singleChatInfoUI;
        this.f196356d = progressDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        SingleChatInfoUI singleChatInfoUI = this.f196357e;
        g0Var.c(14553, 6, 3, singleChatInfoUI.f185487o);
        ProgressDialog progressDialog = this.f196356d;
        progressDialog.show();
        SingleChatInfoUI.f185479y = false;
        singleChatInfoUI.O6(progressDialog);
    }
}
