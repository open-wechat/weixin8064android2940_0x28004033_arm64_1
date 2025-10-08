package com.tencent.mm.sdk.platformtools;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.pointers.PInt;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes7.dex */
public abstract class t2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap a(java.lang.String r27, int r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.t2.a(java.lang.String, int, int):android.graphics.Bitmap");
    }

    public static boolean b(String str, Bitmap.CompressFormat compressFormat, int i16, String str2, int i17) throws Throwable {
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        Bitmap bitmapA = a(str, i17, 0);
        try {
            pInt.value = bitmapA.getWidth();
            pInt2.value = bitmapA.getHeight();
            x.z0(bitmapA, i16, compressFormat, str2, true);
            return true;
        } catch (IOException unused) {
            m2.e("MicroMsg.LongBitmapHandler", "create thumbnail from orig failed: " + str2, null);
            return false;
        }
    }

    public static boolean c(int i16, int i17) {
        return ((double) i16) > ((double) i17) * 2.0d;
    }

    public static int d(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapG = null;
        try {
            InputStream inputStreamF = com.tencent.mm.vfs.w6.F(str);
            bitmapG = com.tencent.mm.graphics.e.g(inputStreamF, null, options);
            inputStreamF.close();
        } catch (FileNotFoundException | IOException unused) {
        }
        if (bitmapG != null) {
            m2.j("MicroMsg.LongBitmapHandler", "isLongPicture bitmap recycle. %s", bitmapG);
            bitmapG.recycle();
        }
        int i16 = options.outWidth;
        int i17 = options.outHeight;
        float f16 = i16 / i17;
        float f17 = i17 / i16;
        if (f16 >= 2.0f) {
            return 1;
        }
        return f17 >= 2.0f ? 2 : -1;
    }

    public static boolean e(int i16, int i17) {
        return ((double) i17) > ((double) i16) * 2.0d;
    }
}
