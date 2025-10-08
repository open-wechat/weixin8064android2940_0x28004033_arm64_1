package com.tencent.mm.plugin.wallet_core.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f170872d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f170873e;

    public j(l lVar, ImageView imageView, Bitmap bitmap) {
        this.f170872d = imageView;
        this.f170873e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f170872d.setImageBitmap(this.f170873e);
    }
}
