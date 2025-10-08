package com.tencent.mm.plugin.shake.ui;

import android.app.ProgressDialog;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f152492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f152493e;

    public c(ProgressDialog progressDialog, q3 q3Var) {
        this.f152492d = progressDialog;
        this.f152493e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressDialog progressDialog = this.f152492d;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f152493e.sendEmptyMessage(0);
        }
    }
}
