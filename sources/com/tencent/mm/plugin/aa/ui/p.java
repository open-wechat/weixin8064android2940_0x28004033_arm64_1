package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f68551d;

    /* renamed from: e */
    public final /* synthetic */ q f68552e;

    public p(q qVar, Bitmap bitmap) {
        this.f68552e = qVar;
        this.f68551d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f68552e;
        Dialog dialog = qVar.f68561b.f68255m;
        if (dialog != null && dialog.isShowing()) {
            qVar.f68561b.f68255m.dismiss();
        }
        Bitmap bitmap = this.f68551d;
        if (bitmap != null) {
            qVar.f68561b.L6(qVar.f68560a, bitmap);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreviewHdHeadImg", "showAAImag onLoadImageEnd bm == null", null);
            qVar.f68561b.finish();
        }
    }
}
