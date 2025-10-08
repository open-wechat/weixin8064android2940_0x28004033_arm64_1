package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.tencent.mm.plugin.appbrand.jsapi.media.w1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.io.InputStream;

/* loaded from: classes8.dex */
public class h implements l21.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f75965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f75966b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f75967c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTouchImageView f75968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f75969e;

    public h(i iVar, String str, String str2, MultiTouchImageView multiTouchImageView, float f16) {
        this.f75965a = iVar;
        this.f75966b = str;
        this.f75967c = str2;
        this.f75968d = multiTouchImageView;
        this.f75969e = f16;
    }

    @Override // l21.c
    public void a(InputStream inputStream) {
        MultiTouchImageView multiTouchImageView = this.f75968d;
        String str = this.f75967c;
        String str2 = this.f75966b;
        i iVar = this.f75965a;
        if (inputStream == null) {
            if (iVar != null) {
                ((ZoomImagePreviewer) iVar).e(str2, "null InputStream, finalUrl: " + str);
            }
            m2.e("MicroMsg.ImagePreviewerUtils", "openRead failed, url=%s", str);
            return;
        }
        InputStream inputStreamA = u31.b.a(inputStream);
        "HUAWEI".equals(Build.MANUFACTURER);
        inputStreamA.mark(8388608);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        w1.a().O9(inputStreamA, null, options);
        String str3 = options.outMimeType;
        str3.getClass();
        if (str3.equals("image/GIF") || str3.equals("image/gif")) {
            if (iVar != null) {
                ((ZoomImagePreviewer) iVar).e(str2, "not support gif");
            }
            m2.e("MicroMsg.ImagePreviewerUtils", "not support gift image", null);
            return;
        }
        try {
            inputStreamA.reset();
            Bitmap bitmapFg = w1.a().fg(inputStreamA);
            wm5.d.a(inputStreamA);
            if (bitmapFg != null && !bitmapFg.isRecycled()) {
                multiTouchImageView.setImageBitmap(bitmapFg);
                int width = bitmapFg.getWidth();
                int height = bitmapFg.getHeight();
                multiTouchImageView.f186055o = width;
                multiTouchImageView.f186056p = height;
                multiTouchImageView.postDelayed(new g(this), 100L);
            } else if (iVar != null) {
                ((ZoomImagePreviewer) iVar).e(str2, "bmp is null or recycled");
            }
        } catch (Throwable th6) {
            if (iVar != null) {
                ((ZoomImagePreviewer) iVar).e(str2, "exception found: " + th6.toString());
            }
            m2.e("MicroMsg.ImagePreviewerUtils", "setImageBitmap failed, url=%s", str);
        }
    }
}
