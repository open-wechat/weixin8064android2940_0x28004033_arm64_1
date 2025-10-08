package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f167862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f167863e;

    public g(h hVar, Bitmap bitmap) {
        this.f167863e = hVar;
        this.f167862d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView;
        h hVar = this.f167863e;
        if (hVar.f167867e.f167757f == null || (imageView = hVar.f167866d) == null || imageView.getTag() == null || !hVar.f167866d.getTag().equals(hVar.f167867e.f167757f.field_bindSerial)) {
            return;
        }
        hVar.f167866d.setImageBitmap(this.f167862d);
    }
}
