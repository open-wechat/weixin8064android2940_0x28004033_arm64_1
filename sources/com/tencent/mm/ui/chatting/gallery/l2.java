package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import com.davemorrissey.labs.subscaleview.view.ImageSource;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes3.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f189089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f189090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f189091f;

    public l2(m2 m2Var, View view, String str) {
        this.f189091f = m2Var;
        this.f189089d = view;
        this.f189090e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageSource imageSourceUri;
        Bitmap bitmap;
        WxImageView wxImageView = (WxImageView) this.f189089d;
        m2 m2Var = this.f189091f;
        String str = m2Var.f189126f;
        n2 n2Var = m2Var.f189128h;
        if (n2Var.f189179m == null || wxImageView == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        Object[] objArr = new Object[4];
        int i16 = m2Var.f189127g;
        boolean z16 = false;
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(n2Var.f189181o);
        objArr[2] = Boolean.valueOf(n2Var.f189188v == null);
        Bitmap bitmap2 = n2Var.f189188v;
        if (bitmap2 != null && bitmap2.isRecycled()) {
            z16 = true;
        }
        objArr[3] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "loadWxImageView position: %d, mLastPosition: %d, previewBitmap == null: %b, recycle: %b", objArr);
        if (i16 != n2Var.f189181o || (bitmap = n2Var.f189188v) == null || bitmap.isRecycled()) {
            String str2 = this.f189090e;
            imageSourceUri = !com.tencent.mm.sdk.platformtools.x8.K0(str2) ? ImageSource.uri(str2) : null;
        } else {
            imageSourceUri = ImageSource.cachedBitmap(n2Var.f189188v);
        }
        ((w1) n2Var.f189179m).getClass();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, options);
        if (bitmapD != null) {
            bitmapD.recycle();
        }
        wxImageView.setOrientation(com.tencent.mm.sdk.platformtools.l.a(str));
        int i17 = options.outWidth;
        int i18 = options.outHeight;
        wxImageView.f64221h = i17;
        wxImageView.f64222i = i18;
        wxImageView.i();
        wxImageView.t(str, imageSourceUri);
    }
}
