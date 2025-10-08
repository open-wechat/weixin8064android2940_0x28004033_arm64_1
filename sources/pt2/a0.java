package pt2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330614d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ImageCropUI imageCropUI) {
        super(0);
        this.f330614d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        int i16 = ImageCropUI.E;
        ImageCropUI imageCropUI = this.f330614d;
        imageCropUI.f130092w = com.tencent.mm.sdk.platformtools.l.a(imageCropUI.O6());
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(imageCropUI.O6());
        boolean z16 = false;
        boolean z17 = t2.c(optionsJ0.outWidth, optionsJ0.outHeight) && optionsJ0.outWidth > 480;
        if (t2.e(optionsJ0.outWidth, optionsJ0.outHeight) && optionsJ0.outHeight > 480) {
            z16 = true;
        }
        if (z17 || z16) {
            ah0.v.V(new y(imageCropUI));
        } else {
            Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(imageCropUI.O6(), 940, 940, true);
            Bitmap bitmapS0 = bitmapO != null ? com.tencent.mm.sdk.platformtools.x.s0(bitmapO, imageCropUI.f130092w) : null;
            if (bitmapS0 == null) {
                m2.j("ImageCropReport", "inc: 8", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, 8, 1L);
                imageCropUI.setResult(-1);
                imageCropUI.finish();
            } else {
                ah0.v.V(new z(imageCropUI, bitmapS0));
            }
        }
        return oh5.f0.f319900a;
    }
}
