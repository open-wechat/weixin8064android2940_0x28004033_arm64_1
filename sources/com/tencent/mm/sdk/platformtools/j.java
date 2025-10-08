package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public abstract class j {
    public static Bitmap a(String str, float f16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        float f17 = 160.0f * f16;
        Bitmap bitmapE0 = x.e0(str, 0, 0, f16);
        if (bitmapE0 != null) {
            bitmapE0.setDensity((int) f17);
        }
        return bitmapE0;
    }

    public static Bitmap b(String str, int i16) throws IOException {
        int i17;
        BitmapFactory.Options optionsJ0 = x.j0(str);
        if (optionsJ0 == null || TextUtils.isEmpty(optionsJ0.outMimeType)) {
            m2.e("MicroMsg.SDK.BackwardSupportUtil", "[-] [tomys] Fail to get image size: %s", str);
            return null;
        }
        int i18 = optionsJ0.outWidth;
        if (i18 == 0 || (i17 = optionsJ0.outHeight) == 0) {
            m2.s("MicroMsg.SDK.BackwardSupportUtil", "[!] [tomys] Bad image size: %s x %s, try to decode it directly.", Integer.valueOf(i18), Integer.valueOf(optionsJ0.outHeight));
            return x.d0(str);
        }
        optionsJ0.inJustDecodeBounds = false;
        optionsJ0.inSampleSize = 1;
        long j16 = i18 * i17 * 8;
        while (true) {
            int i19 = optionsJ0.inSampleSize;
            j16 = (j16 / i19) / i19;
            if (j16 <= 0) {
                if (i19 > 1) {
                    optionsJ0.inSampleSize = i19 - 1;
                }
            } else {
                if (j16 <= i16) {
                    break;
                }
                optionsJ0.inSampleSize = i19 + 1;
            }
        }
        return com.tencent.mm.graphics.e.d(str, optionsJ0);
    }

    public static Bitmap c(InputStream inputStream, float f16) throws IOException {
        float f17 = 160.0f * f16;
        Bitmap bitmapL = x.L(inputStream, f16, 0, 0, false);
        if (bitmapL != null) {
            bitmapL.setDensity((int) f17);
        }
        return bitmapL;
    }

    public static int d(Context context, float f16) {
        return Math.round((f16 * context.getResources().getDisplayMetrics().densityDpi) / 160.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap e(java.lang.String r5) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "MicroMsg.SDK.BackwardSupportUtil"
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            java.net.URLConnection r5 = r2.openConnection()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            r2 = 1
            r5.setDoInput(r2)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L5e
            r5.connect()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L5e
            java.io.InputStream r2 = r5.getInputStream()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L5e
            android.graphics.Bitmap r3 = com.tencent.mm.sdk.platformtools.x.K(r2)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L5e
            r2.close()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L5e
            java.io.InputStream r2 = r5.getInputStream()     // Catch: java.lang.Exception -> L28
            r2.close()     // Catch: java.lang.Exception -> L28
            goto L30
        L28:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
        L30:
            r5.disconnect()
            return r3
        L34:
            r2 = move-exception
            goto L3b
        L36:
            r2 = move-exception
            r5 = r1
            goto L5f
        L39:
            r2 = move-exception
            r5 = r1
        L3b:
            java.lang.String r3 = "get bitmap from url failed"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r1)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = ""
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L5e
            com.tencent.mm.sdk.platformtools.m2.n(r0, r2, r3, r4)     // Catch: java.lang.Throwable -> L5e
            if (r5 == 0) goto L5d
            java.io.InputStream r2 = r5.getInputStream()     // Catch: java.lang.Exception -> L52
            r2.close()     // Catch: java.lang.Exception -> L52
            goto L5a
        L52:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
        L5a:
            r5.disconnect()
        L5d:
            return r1
        L5e:
            r2 = move-exception
        L5f:
            if (r5 == 0) goto L74
            java.io.InputStream r3 = r5.getInputStream()     // Catch: java.lang.Exception -> L69
            r3.close()     // Catch: java.lang.Exception -> L69
            goto L71
        L69:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r1)
        L71:
            r5.disconnect()
        L74:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.j.e(java.lang.String):android.graphics.Bitmap");
    }

    public static String f(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Configuration configuration = context.getResources().getConfiguration();
        float f16 = displayMetrics.density;
        String str = f16 < 1.0f ? "LDPI" : f16 >= 1.5f ? "HDPI" : "MDPI";
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(configuration.orientation == 2 ? "_L" : "_P");
        return sb6.toString();
    }

    public static String g(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return "" + displayMetrics.heightPixels + "x" + displayMetrics.widthPixels;
    }
}
