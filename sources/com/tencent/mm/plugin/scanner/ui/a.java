package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f150163d;

    /* renamed from: e */
    public final /* synthetic */ b f150164e;

    public a(b bVar, Bitmap bitmap) {
        this.f150164e = bVar;
        this.f150163d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f150164e;
        bVar.M.setImageBitmap(this.f150163d);
        bVar.M.setVisibility(0);
        bVar.getClass();
    }
}
