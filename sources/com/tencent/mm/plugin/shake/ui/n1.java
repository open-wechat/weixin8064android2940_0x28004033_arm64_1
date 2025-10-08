package com.tencent.mm.plugin.shake.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f152559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f152560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TVInfoUI f152561f;

    public n1(TVInfoUI tVInfoUI, String str, Bitmap bitmap) {
        this.f152561f = tVInfoUI;
        this.f152559d = str;
        this.f152560e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        TVInfoUI tVInfoUI = this.f152561f;
        String str = tVInfoUI.f152474g;
        if (str != null && str.equals(this.f152559d)) {
            ImageView imageView = tVInfoUI.f152473f;
            if (imageView != null && (bitmap = this.f152560e) != null) {
                imageView.setImageBitmap(bitmap);
                tVInfoUI.O6();
            }
            tVInfoUI.f152481q = true;
        }
        com.tencent.mm.ui.base.preference.r rVar = tVInfoUI.f152472e;
    }
}
