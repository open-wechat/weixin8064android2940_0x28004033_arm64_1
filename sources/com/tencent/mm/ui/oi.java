package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class oi implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SingleChatInfoUI f196300d;

    public oi(SingleChatInfoUI singleChatInfoUI) {
        this.f196300d = singleChatInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        SingleChatInfoUI singleChatInfoUI = this.f196300d;
        g0Var.c(14553, 6, 4, singleChatInfoUI.f185487o);
        SingleChatInfoUI.f185479y = true;
        if (singleChatInfoUI.f185491s) {
            singleChatInfoUI.finish();
            return;
        }
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI != null) {
            launcherUI.startChatting(singleChatInfoUI.f185481f.h1(), null, true);
        }
    }
}
