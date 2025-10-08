package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class r6 implements nt0.n9 {

    /* renamed from: d */
    public final /* synthetic */ ProgressDialog f61501d;

    /* renamed from: e */
    public final /* synthetic */ RoomInfoDetailUI f61502e;

    public r6(RoomInfoDetailUI roomInfoDetailUI, ProgressDialog progressDialog) {
        this.f61502e = roomInfoDetailUI;
        this.f61501d = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f61502e.f60916r;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f61501d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
