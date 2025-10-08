package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;

/* loaded from: classes10.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f91500d;

    /* renamed from: e */
    public final /* synthetic */ j f91501e;

    public i(j jVar, int i16) {
        this.f91501e = jVar;
        this.f91500d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f91501e;
        ProgressDialog progressDialog = jVar.f91502a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        int i16 = this.f91500d;
        co.a.makeText(jVar.f91504c, i16 == 0 ? String.format("Database recovery succeeded, elapsed %.2f seconds.", Float.valueOf((System.nanoTime() - jVar.f91503b) / 1.0E9f)) : i16 == 1 ? "Database recovery canceled." : "Database recovery failed.", 0).show();
    }
}
