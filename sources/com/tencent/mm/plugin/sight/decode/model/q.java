package com.tencent.mm.plugin.sight.decode.model;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;

/* loaded from: classes4.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f152689d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f152690e;

    public q(r rVar, View view, Bitmap bitmap) {
        this.f152689d = view;
        this.f152690e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f152689d.setBackgroundDrawable(new BitmapDrawable(this.f152690e));
    }
}
