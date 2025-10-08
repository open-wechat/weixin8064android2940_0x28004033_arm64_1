package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f91492d;

    /* renamed from: e */
    public final /* synthetic */ h f91493e;

    public g(h hVar, int i16) {
        this.f91493e = hVar;
        this.f91492d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f91493e;
        ProgressDialog progressDialog = hVar.f91497a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        int i16 = this.f91492d;
        co.a.makeText(hVar.f91499c, i16 == 0 ? String.format("Database recovery succeeded, elapsed %.2f seconds.", Float.valueOf((System.nanoTime() - hVar.f91498b) / 1.0E9f)) : i16 == 1 ? "Database recovery canceled." : "Database recovery failed.", 0).show();
    }
}
