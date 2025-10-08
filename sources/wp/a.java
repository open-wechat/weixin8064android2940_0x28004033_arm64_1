package wp;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import je0.c;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a {
    /* JADX WARN: Can't wrap try/catch for region: R(11:151|239|152|(6:154|238|155|(1:165)(3:157|(1:163)(1:162)|(0))|(1:(1:228))(1:229)|230)(2:171|172)|173|234|(3:175|(1:177)(1:178)|(2:180|181)(2:183|(2:185|186)(8:187|236|188|231|189|190|(0)(0)|230)))(2:199|(2:201|202)(3:208|(0)(0)|230))|233|225|(0)(0)|230) */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x01d0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x01d1, code lost:
    
        r6 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x01d3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0133 A[Catch: IOException -> 0x014d, MMGIFException -> 0x0150, TRY_LEAVE, TryCatch #7 {MMGIFException -> 0x0150, IOException -> 0x014d, blocks: (B:155:0x0111, B:157:0x0123, B:159:0x0127, B:173:0x015d, B:175:0x0162, B:180:0x0172, B:183:0x0182, B:185:0x0188, B:187:0x018f, B:199:0x01bc, B:201:0x01c0, B:165:0x0133), top: B:238:0x0111 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0220 A[PHI: r5 r10 r12
  0x0220: PHI (r5v11 ??) = (r5v9 ??), (r5v20 ??) binds: [B:219:0x01f3, B:233:0x0220] A[DONT_GENERATE, DONT_INLINE]
  0x0220: PHI (r10v6 int) = (r10v2 int), (r10v12 int) binds: [B:219:0x01f3, B:233:0x0220] A[DONT_GENERATE, DONT_INLINE]
  0x0220: PHI (r12v2 android.graphics.drawable.Drawable) = (r12v1 android.graphics.drawable.Drawable), (r12v7 android.graphics.drawable.Drawable) binds: [B:219:0x01f3, B:233:0x0220] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0233  */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable a(com.tencent.mm.storage.emotion.EmojiInfo r19, di5.p r20) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wp.a.a(com.tencent.mm.storage.emotion.EmojiInfo, di5.p):android.graphics.drawable.Drawable");
    }

    public final Bitmap b(byte[] content, Bitmap originalBitmap) {
        o.g(content, "content");
        o.g(originalBitmap, "originalBitmap");
        try {
            int attributeInt = new ExifInterface(new ByteArrayInputStream(content)).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 0);
            Matrix matrix = new Matrix();
            if (attributeInt == 3) {
                matrix.postRotate(180.0f);
            } else if (attributeInt == 6) {
                matrix.postRotate(90.0f);
            } else if (attributeInt == 8) {
                matrix.postRotate(270.0f);
            }
            int width = originalBitmap.getWidth();
            int height = originalBitmap.getHeight();
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = c.f279565a;
            aVar.c(Boolean.TRUE);
            aVar.c(matrix);
            aVar.c(Integer.valueOf(height));
            aVar.c(Integer.valueOf(width));
            aVar.c(0);
            aVar.c(0);
            aVar.c(originalBitmap);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/emoji/loader/decoder/AnimateDecoder", "fixOrientation", "([BLandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/emoji/loader/decoder/AnimateDecoder", "fixOrientation", "([BLandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            return bitmapCreateBitmap;
        } catch (IOException e16) {
            m2.n("MicroMsg.EmojiLoader.AnimateDecoder", e16, "", new Object[0]);
            return originalBitmap;
        }
    }
}
