package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class p6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f61455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q6 f61456e;

    public p6(q6 q6Var, ProgressDialog progressDialog) {
        this.f61456e = q6Var;
        this.f61455d = progressDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ProgressDialog progressDialog = this.f61455d;
        progressDialog.show();
        RoomInfoDetailUI roomInfoDetailUI = this.f61456e.f61484a;
        roomInfoDetailUI.f60916r = false;
        RoomInfoDetailUI.M6(roomInfoDetailUI, progressDialog);
    }
}
