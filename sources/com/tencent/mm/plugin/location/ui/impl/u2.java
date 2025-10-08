package com.tencent.mm.plugin.location.ui.impl;

import android.app.ProgressDialog;

/* loaded from: classes13.dex */
public class u2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p2 f136231d;

    public u2(p2 p2Var) {
        this.f136231d = p2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p2 p2Var = this.f136231d;
        if (p2Var.K) {
            ProgressDialog progressDialog = p2Var.L;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            p2Var.G();
        }
        p2Var.K = false;
    }
}
