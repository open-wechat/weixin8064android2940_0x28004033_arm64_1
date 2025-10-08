package com.tencent.mm.plugin.mmsight.segment;

import android.app.ProgressDialog;

/* loaded from: classes10.dex */
public class o1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p1 f140261d;

    public o1(p1 p1Var) {
        this.f140261d = p1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressDialog progressDialog = this.f140261d.f140269d.f140159h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
