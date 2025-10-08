package ho3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.wcdb.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes4.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f263786a = {480, FileUtils.S_IRWXU, km.f31538e, 240};

    public static byte[] a(Bitmap bitmap, int i16) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanImageJpegCompressUtils", e16, "compressImageByQuality exception", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dd A[EDGE_INSN: B:63:0x00dd->B:57:0x00dd BREAK  A[LOOP:0: B:3:0x0007->B:56:0x00d9], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] b(java.lang.String r18, int r19, int r20, ho3.k r21) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ho3.l.b(java.lang.String, int, int, ho3.k):byte[]");
    }

    public static Bitmap c(String str, int i16) throws Throwable {
        int i17;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            x.F(str, options);
            int i18 = options.outWidth;
            int i19 = options.outHeight;
            if (i18 > i19) {
                int i26 = (int) (((i18 * 1.0f) * i16) / i19);
                i17 = i16;
                i16 = i26;
            } else {
                i17 = (int) (((i19 * 1.0f) * i16) / i18);
            }
            Point point = new Point(i16, i17);
            int i27 = point.x;
            int i28 = point.y;
            options.inSampleSize = x.e(options.outWidth, options.outHeight, i27, i28);
            options.inJustDecodeBounds = false;
            m2.j("MicroMsg.ScanImageJpegCompressUtils", "resizeImage width: %d, height: %d, targetWidth: %d, targetHeight: %d, sampleSize: %d", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(options.inSampleSize));
            Bitmap bitmapF = x.F(str, options);
            return (bitmapF == null || bitmapF.isRecycled() || bitmapF.getWidth() <= i27) ? bitmapF : x.N(bitmapF, i28, i27, false, true);
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanImageJpegCompressUtils", e16, "resizeImage exception", new Object[0]);
            return null;
        }
    }
}
