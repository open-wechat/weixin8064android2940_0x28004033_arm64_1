package com.tencent.mm.plugin.wallet_core.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f170875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f170876e;

    public k(l lVar, ImageView imageView, Bitmap bitmap) {
        this.f170875d = imageView;
        this.f170876e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f170875d.setImageBitmap(this.f170876e);
    }
}
