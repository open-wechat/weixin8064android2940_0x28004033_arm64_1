package lg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.RectF;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.github.henryye.nativeiv.LegacyBitmap;
import hg.i;
import j7.f0;
import j7.q2;
import j7.s1;
import j7.t0;
import j7.t2;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a extends LegacyBitmap {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t2 f298063c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f298064d;

    public a(t2 t2Var, c cVar) {
        this.f298063c = t2Var;
        this.f298064d = cVar;
    }

    @Override // com.github.henryye.nativeiv.LegacyBitmap
    public Bitmap a(InputStream inputStream, ImageDecodeConfig imageDecodeConfig, v7.c cVar) {
        Picture pictureG;
        q2 q2Var;
        t0 t0Var;
        int i16;
        t2 t2Var = this.f298063c;
        int iC = (int) t2Var.c();
        int iB = (int) t2Var.b();
        if (cVar != v7.c.CUSTOM || iC <= 0 || iC <= 0) {
            Bitmap bitmapA = super.a(inputStream, imageDecodeConfig, cVar);
            o.f(bitmapA, "{\n                      \u2026                        }");
            return bitmapA;
        }
        if (imageDecodeConfig != null) {
            i.f261300a.d(this.f298064d.f298067g.f298068g, "hy: image config width %d, height %d, scale %f", Integer.valueOf(imageDecodeConfig.mPreferredWidth), Integer.valueOf(imageDecodeConfig.mPreferredHeight), Double.valueOf(imageDecodeConfig.mPreferredScale));
            int i17 = imageDecodeConfig.mPreferredWidth;
            if (i17 <= 0 || (i16 = imageDecodeConfig.mPreferredHeight) <= 0) {
                double d16 = imageDecodeConfig.mPreferredScale;
                i17 = d16 > 0.0d ? (int) (0 * d16) : 0;
                i16 = i17;
            }
            Integer numValueOf = Integer.valueOf(i17);
            Integer numValueOf2 = Integer.valueOf(i16);
            if (numValueOf.intValue() > 0 && numValueOf2.intValue() > 0) {
                iC = numValueOf.intValue();
                iB = numValueOf2.intValue();
            }
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iB));
        arrayList.add(Integer.valueOf(iC));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/magicbrush/image/BitmapDecoderMagicBrushExtension$createBitmapWrapper$1$providePictureInfo$1$produceBitmap$1", "decodeInputStreamImp", "(Ljava/io/InputStream;Lcom/github/henryye/nativeiv/ImageDecodeConfig;Lcom/github/henryye/nativeiv/bitmap/PictureFormat;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/magicbrush/image/BitmapDecoderMagicBrushExtension$createBitmapWrapper$1$providePictureInfo$1$produceBitmap$1", "decodeInputStreamImp", "(Ljava/io/InputStream;Lcom/github/henryye/nativeiv/ImageDecodeConfig;Lcom/github/henryye/nativeiv/bitmap/PictureFormat;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(preferredWi\u2026 Bitmap.Config.ARGB_8888)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        s1 s1Var = t2Var.f277979a;
        f0 f0Var = s1Var.f277783o;
        t0 t0Var2 = s1Var.f277974r;
        if (t0Var2 != null && t0Var2.f277978e != (q2Var = q2.percent) && (t0Var = s1Var.f277975s) != null && t0Var.f277978e != q2Var) {
            pictureG = t2Var.g((int) Math.ceil(t0Var2.a(t2Var.f277980b)), (int) Math.ceil(t2Var.f277979a.f277975s.a(t2Var.f277980b)), null);
        } else if (t0Var2 == null || f0Var == null) {
            t0 t0Var3 = s1Var.f277975s;
            if (t0Var3 == null || f0Var == null) {
                pictureG = t2Var.g(512, 512, null);
            } else {
                pictureG = t2Var.g((int) Math.ceil((f0Var.f277788c * r14) / f0Var.f277789d), (int) Math.ceil(t0Var3.a(t2Var.f277980b)), null);
            }
        } else {
            pictureG = t2Var.g((int) Math.ceil(t0Var2.a(t2Var.f277980b)), (int) Math.ceil((f0Var.f277789d * r14) / f0Var.f277788c), null);
        }
        canvas.drawPicture(pictureG, new RectF(0.0f, 0.0f, iC, iB));
        return bitmapCreateBitmap;
    }
}
