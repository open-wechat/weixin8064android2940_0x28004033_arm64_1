package pt2;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f330640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f330641f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ImageCropUI imageCropUI, kotlin.jvm.internal.h0 h0Var, Intent intent) {
        super(0);
        this.f330639d = imageCropUI;
        this.f330640e = h0Var;
        this.f330641f = intent;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        ImageCropUI imageCropUI = this.f330639d;
        boolean z16 = imageCropUI.f130093x;
        Intent intent = this.f330641f;
        kotlin.jvm.internal.h0 h0Var = this.f330640e;
        if (!z16) {
            try {
                String strA = z2.a(String.valueOf(System.currentTimeMillis()));
                Bitmap bitmap = imageCropUI.f130095z;
                if (bitmap == null) {
                    m2.e("MicroMsg.AvatarCropUI", "emojiBmp is null", null);
                    ah0.v.V(new b0(imageCropUI));
                } else {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > 640 || height > 640) {
                        if (width > height) {
                            height = (int) ((height * 640) / width);
                            width = 640;
                        } else {
                            width = (int) ((width * 640) / height);
                            height = 640;
                        }
                    }
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                    if (bitmapCreateScaledBitmap == null) {
                        m2.e("MicroMsg.AvatarCropUI", "commpressedImg is null", null);
                        ah0.v.V(new c0(imageCropUI));
                    } else {
                        com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateScaledBitmap, 100, Bitmap.CompressFormat.PNG, imageCropUI.P6() + strA, false);
                        m2.j("MicroMsg.AvatarCropUI", "save bitmap to image successful", null);
                        String strB = z2.b(w6.O(imageCropUI.P6() + strA, 0, -1));
                        kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
                        h0Var.f292782d = strB;
                        if (w6.k(imageCropUI.P6() + ((String) h0Var.f292782d))) {
                            w6.h(imageCropUI.P6() + strA);
                        } else {
                            w6.Q(imageCropUI.P6(), strA, (String) h0Var.f292782d);
                        }
                        intent.putExtra("emoji_type", 0);
                    }
                }
            } catch (IOException e16) {
                m2.n("MicroMsg.AvatarCropUI", e16, "", null);
                ah0.v.V(new d0(imageCropUI, e16));
            }
            return oh5.f0.f319900a;
        }
        byte[] bArrO = w6.O(imageCropUI.O6(), 0, -1);
        String strB2 = z2.b(bArrO);
        kotlin.jvm.internal.o.f(strB2, "getMD5String(...)");
        h0Var.f292782d = strB2;
        if (w6.k(imageCropUI.P6() + ((String) h0Var.f292782d))) {
            m2.j("MicroMsg.AvatarCropUI", "file is exist. do not need to copy!", null);
        } else {
            w6.T(imageCropUI.P6() + ((String) h0Var.f292782d), bArrO, 0, bArrO.length);
        }
        intent.putExtra("emoji_type", 1);
        ah0.v.V(new e0(imageCropUI, intent, h0Var));
        return oh5.f0.f319900a;
    }
}
