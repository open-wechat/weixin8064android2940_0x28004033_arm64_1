package cr4;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.j;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes9.dex */
public abstract class a {
    public static Bitmap a(Context context, Bitmap bitmap, byte[] bArr, int[] iArr, double d16) {
        int width = bitmap.getWidth();
        int iD = j.d(context, 197.0f);
        if (iD < width) {
            iD = width;
        }
        int i16 = iArr[0];
        int i17 = (int) (i16 * d16);
        int i18 = i17 * 2;
        int i19 = iD / (i16 + i18);
        if (i19 == 0) {
            i19 = 1;
        }
        int i26 = i17 * i19;
        int i27 = (i16 + i18) * i19;
        int i28 = (iArr[1] * i19) + (i19 * 2 * i17);
        int i29 = i27 < width ? width : i27;
        int i36 = i28 < width ? width : i28;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i36));
        arrayList.add(Integer.valueOf(i29));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/qrcode/encoder/QRCodeBitmapFactory", "createAvatarQRCodeBitmap", "(Landroid/content/Context;Landroid/graphics/Bitmap;[B[ID)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/qrcode/encoder/QRCodeBitmapFactory", "createAvatarQRCodeBitmap", "(Landroid/content/Context;Landroid/graphics/Bitmap;[B[ID)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        int[] iArr2 = new int[i29 * i36];
        int i37 = (i29 - width) / 2;
        int i38 = i37;
        for (int i39 = 0; i38 < i29 - i37 && i39 < width; i39++) {
            int i46 = i37;
            for (int i47 = 0; i46 < i36 - i37 && i47 < width; i47++) {
                iArr2[(i38 * i29) + i46] = bitmap.getPixel(i47, i39);
                i46++;
            }
            i38++;
        }
        for (int i48 = 0; i48 < iArr[1]; i48++) {
            int i49 = 0;
            while (true) {
                int i56 = iArr[0];
                if (i49 < i56) {
                    if (bArr[(i56 * i48) + i49] == 1) {
                        for (int i57 = 0; i57 < i19; i57++) {
                            for (int i58 = 0; i58 < i19; i58++) {
                                int i59 = (((i48 * i19) + i26 + i57) * i29) + (i49 * i19) + i26 + i58;
                                if (iArr2[i59] == 0) {
                                    iArr2[i59] = -16777216;
                                }
                            }
                        }
                    } else {
                        for (int i66 = 0; i66 < i19; i66++) {
                            for (int i67 = 0; i67 < i19; i67++) {
                                int i68 = (((i48 * i19) + i26 + i66) * i29) + (i49 * i19) + i26 + i67;
                                if (iArr2[i68] == 0) {
                                    iArr2[i68] = -1;
                                }
                            }
                        }
                    }
                    i49++;
                }
            }
        }
        bitmapCreateBitmap.setPixels(iArr2, 0, i29, 0, 0, i29, i36);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap b(android.content.Context r27, java.lang.String r28, int r29, int r30, double r31) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cr4.a.b(android.content.Context, java.lang.String, int, int, double):android.graphics.Bitmap");
    }
}
