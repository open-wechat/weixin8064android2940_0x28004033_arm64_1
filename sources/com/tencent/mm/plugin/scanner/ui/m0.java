package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes13.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f150249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f150250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150251f;

    public m0(ProductUI productUI, String str, Bitmap bitmap) {
        this.f150251f = productUI;
        this.f150249d = str;
        this.f150250e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView;
        ProductUI productUI = this.f150251f;
        String str = productUI.f149974r.field_thumburl;
        String str2 = this.f150249d;
        boolean zEquals = str2.equals(str);
        Bitmap bitmap = this.f150250e;
        if (zEquals && productUI.f149965f != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "onGetPictureFinish: notifyKey=" + str2, null);
            try {
                productUI.f149965f.setImageBitmap(bitmap);
                productUI.f149965f.setBackgroundDrawable(null);
                productUI.f149965f.setBackgroundColor(-1);
                productUI.Y6();
                productUI.getClass();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "onGetPictureFinish : [%s]", e16.getLocalizedMessage());
            }
        }
        if (!str2.equals(productUI.f149974r.field_headerbackgroundurl) || (imageView = productUI.f149966g) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }
}
