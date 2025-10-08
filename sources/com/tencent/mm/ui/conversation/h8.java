package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class h8 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f194851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NewBizConversationUI f194852e;

    public h8(NewBizConversationUI newBizConversationUI, ProgressDialog progressDialog) {
        this.f194852e = newBizConversationUI;
        this.f194851d = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f194852e.f194466v;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f194851d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
