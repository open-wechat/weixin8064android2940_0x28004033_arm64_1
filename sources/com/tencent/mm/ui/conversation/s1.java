package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class s1 implements nt0.n9 {

    /* renamed from: d */
    public final /* synthetic */ t1 f195194d;

    public s1(t1 t1Var) {
        this.f195194d = t1Var;
    }

    @Override // nt0.n9
    public boolean a() {
        ProgressDialog progressDialog;
        t1 t1Var = this.f195194d;
        return t1Var.f195215f.value || (progressDialog = t1Var.f195216g) == null || !progressDialog.isShowing();
    }

    @Override // nt0.n9
    public void c() {
        t1 t1Var = this.f195194d;
        cu0.r.b(t1Var.f195214e, false, null);
        ProgressDialog progressDialog = t1Var.f195216g;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
