package com.tencent.mm.ui;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class qh implements nt0.n9 {

    /* renamed from: d */
    public final /* synthetic */ ProgressDialog f196395d;

    /* renamed from: e */
    public final /* synthetic */ SingleChatInfoUI f196396e;

    public qh(SingleChatInfoUI singleChatInfoUI, ProgressDialog progressDialog) {
        this.f196396e = singleChatInfoUI;
        this.f196395d = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return SingleChatInfoUI.f185479y;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f196395d;
        if (progressDialog != null) {
            progressDialog.dismiss();
            ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).da(this.f196396e.f185487o);
        }
    }
}
