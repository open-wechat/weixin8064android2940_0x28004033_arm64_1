package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class w0 implements nt0.n9 {

    /* renamed from: d */
    public final /* synthetic */ x0 f195262d;

    public w0(x0 x0Var) {
        this.f195262d = x0Var;
    }

    @Override // nt0.n9
    public boolean a() {
        ProgressDialog progressDialog;
        x0 x0Var = this.f195262d;
        return x0Var.f195282e.value || (progressDialog = x0Var.f195283f) == null || !progressDialog.isShowing();
    }

    @Override // nt0.n9
    public void c() {
        x0 x0Var = this.f195262d;
        cu0.r.b(x0Var.f195284g, false, null);
        ProgressDialog progressDialog = x0Var.f195283f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
