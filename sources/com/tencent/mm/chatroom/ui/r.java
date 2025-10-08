package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61495d;

    public r(ChatroomInfoUI chatroomInfoUI) {
        this.f61495d = chatroomInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        ChatroomInfoUI chatroomInfoUI = this.f61495d;
        g0Var.c(14553, 3, 3, chatroomInfoUI.B);
        ProgressDialog progressDialog = chatroomInfoUI.f60763e;
        if (progressDialog != null) {
            progressDialog.show();
        }
        chatroomInfoUI.P = false;
        km.l0.e(chatroomInfoUI.B);
        nt0.g9.h(chatroomInfoUI.f60769n.h1(), new c1(chatroomInfoUI, chatroomInfoUI, chatroomInfoUI.f60769n.h1()));
    }
}
