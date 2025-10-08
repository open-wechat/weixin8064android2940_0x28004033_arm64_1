package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class i6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q5 f194865d;

    public i6(q5 q5Var) {
        this.f194865d = q5Var;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        q5 q5Var = this.f194865d;
        q5Var.f195129g.a();
        dv0.m0 m0Var = q5Var.f195132m;
        if (m0Var != null) {
            m0Var.hashCode();
        }
        ProgressDialog progressDialog = q5Var.f195133n;
        if (progressDialog != null && progressDialog.isShowing()) {
            q5Var.f195133n.dismiss();
        }
        Activity activity = q5Var.f195134o;
        q5Var.f195133n = tw4.e1.P(activity, activity.getString(R.string.yv), q5Var.f195134o.getString(R.string.vy), true, false, new h6(this));
        if (((Boolean) ((oh5.n) q5Var.f195139t.f195061a).getValue()).booleanValue()) {
            return;
        }
        rg0.j1.e().n();
    }
}
