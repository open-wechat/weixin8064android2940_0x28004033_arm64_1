package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;

/* loaded from: classes10.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f91478d;

    /* renamed from: e */
    public final /* synthetic */ f f91479e;

    public e(f fVar, int i16) {
        this.f91479e = fVar;
        this.f91478d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        f fVar = this.f91479e;
        ProgressDialog progressDialog = fVar.f91487a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        int i16 = this.f91478d;
        if (i16 == 0) {
            Object[] objArr = new Object[2];
            objArr[0] = fVar.f91488b ? "incremental" : "new";
            objArr[1] = Float.valueOf((System.nanoTime() - fVar.f91489c) / 1.0E9f);
            str = String.format("Database (%s) backup succeeded, elapsed %.2f seconds.", objArr);
        } else {
            str = i16 == 1 ? "Database backup canceled." : "Database backup failed.";
        }
        co.a.makeText(fVar.f91490d, str, 0).show();
    }
}
