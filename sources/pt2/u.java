package pt2;

import android.graphics.RectF;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;
import com.tencent.mm.sdk.platformtools.t2;

/* loaded from: classes3.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxMediaCropLayout f330696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330697e;

    public u(WxMediaCropLayout wxMediaCropLayout, ImageCropUI imageCropUI) {
        this.f330696d = wxMediaCropLayout;
        this.f330697e = imageCropUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f16;
        float f17;
        float f18;
        float f19;
        ImageCropUI imageCropUI = this.f330697e;
        int[] iArr = imageCropUI.f130094y;
        if (iArr == null) {
            kotlin.jvm.internal.o.o("mattingImageInfo");
            throw null;
        }
        int i16 = iArr[0];
        if (iArr == null) {
            kotlin.jvm.internal.o.o("mattingImageInfo");
            throw null;
        }
        int i17 = iArr[1];
        WxMediaCropLayout this_apply = this.f330696d;
        int width = this_apply.getWidth();
        int height = this_apply.getHeight();
        int i18 = imageCropUI.f130092w;
        int i19 = (i18 == 90 || i18 == 270) ? i17 : i16;
        if (i18 != 90 && i18 != 270) {
            i16 = i17;
        }
        if (i16 < height && i19 < width) {
            f18 = (width - i19) / 2.0f;
            f19 = i19 + f18;
            f16 = (height - i16) / 2.0f;
            f17 = i16 + f16;
        } else if (t2.e(i19, i16)) {
            f19 = width;
            f17 = height;
            f18 = 0.0f;
            f16 = 0.0f;
        } else if (t2.c(i19, i16)) {
            f19 = width;
            f16 = (height - i16) / 2.0f;
            f17 = f16 + f19;
            f18 = 0.0f;
        } else {
            float f26 = i16;
            float f27 = i19;
            float f28 = height;
            float f29 = width;
            if (f26 / f27 > f28 / f29) {
                float f36 = (height * i19) / f26;
                float f37 = (f29 - f36) / 2.0f;
                f19 = f37 + f36;
                f18 = f37;
                f16 = 0.0f;
                f17 = f28;
            } else {
                float f38 = (width * i16) / f27;
                f16 = (f28 - f38) / 2.0f;
                f17 = f38 + f16;
                f18 = 0.0f;
                f19 = f29;
            }
        }
        this_apply.f(new RectF(f18, f16, f19, f17), cj3.o.f24219f);
        kotlin.jvm.internal.o.f(this_apply, "$this_apply");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strO6 = imageCropUI.O6();
        kotlin.jvm.internal.o.f(strO6, "access$getImgPath(...)");
        WxMediaCropLayout.g(this_apply, jCurrentTimeMillis, strO6, true, null, imageCropUI.C, 8, null);
    }
}
