package com.tencent.mm.plugin.aa.ui;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class m3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f68527d;

    /* renamed from: e */
    public final /* synthetic */ n3 f68528e;

    public m3(n3 n3Var, Bitmap bitmap) {
        this.f68528e = n3Var;
        this.f68527d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        n3 n3Var = this.f68528e;
        Bitmap bitmap = this.f68527d;
        if (bitmap != null) {
            n3Var.f68536a.A.setImageBitmap(bitmap);
            return;
        }
        LaunchAAUI launchAAUI = n3Var.f68536a;
        launchAAUI.f68323l1 = 2;
        launchAAUI.A.setVisibility(8);
        n3Var.f68536a.f68347y.setVisibility(0);
        n3Var.f68536a.f68350z.setVisibility(0);
    }
}
