package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class j6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f194882d;

    /* renamed from: e */
    public final /* synthetic */ q5 f194883e;

    public j6(q5 q5Var, int i16) {
        this.f194883e = q5Var;
        this.f194882d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        q5 q5Var = this.f194883e;
        ProgressDialog progressDialog = q5Var.f195133n;
        if (progressDialog != null) {
            progressDialog.setMessage(q5Var.f195134o.getString(R.string.vy) + this.f194882d + "%");
        }
    }
}
