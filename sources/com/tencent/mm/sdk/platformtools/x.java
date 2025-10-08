package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.ColorSpace;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.plugin.gif.MMWXGFJNI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigViewImgUseWideColorGamut;
import com.tencent.wxmm.v2helper;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.chromium.net.NetError;

/* loaded from: classes10.dex */
public class x {

    /* renamed from: a */
    public static boolean f182570a;

    /* renamed from: b */
    public static final long f182571b = (long) (Runtime.getRuntime().maxMemory() * 0.05d);

    /* renamed from: c */
    public static DisplayMetrics f182572c = null;

    /* renamed from: d */
    public static Boolean f182573d = null;

    /* renamed from: e */
    public static Boolean f182574e = null;

    public static Bitmap A(Bitmap bitmap, int i16, int i17, int i18, int i19, boolean z16) {
        try {
            int iMin = Math.min(i18, bitmap.getWidth() - i16);
            int iMin2 = Math.min(i19, bitmap.getHeight() - i17);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMin2));
            arrayList.add(Integer.valueOf(iMin));
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(bitmap);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "cropBitmap", "(Landroid/graphics/Bitmap;IIIIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "cropBitmap", "(Landroid/graphics/Bitmap;IIIIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            if (bitmap != bitmapCreateBitmap && z16) {
                bitmap.recycle();
            }
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            if (!z16 || bitmap == null || bitmap.isRecycled()) {
                return null;
            }
            bitmap.recycle();
            return null;
        }
    }

    public static boolean A0(Bitmap bitmap, int i16, Bitmap.CompressFormat compressFormat, OutputStream outputStream, boolean z16) {
        boolean zH = h(bitmap, compressFormat, i16, outputStream);
        if (z16) {
            m2.j("MicroMsg.BitmapUtil", "saveBitmapToStream bitmap recycle. %s", bitmap);
            bitmap.recycle();
        }
        return zH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.InputStream] */
    public static Bitmap B(BitmapFactory.Options options, byte[] bArr, String str, Uri uri, InputStream inputStream, boolean z16, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ?? OpenInputStream;
        Bitmap bitmapG;
        Bitmap bitmapG2 = null;
        try {
            if (x8.M0(bArr) && x8.K0(str) && uri == null && i16 <= 0 && inputStream == null) {
                return null;
            }
            boolean z17 = !x8.M0(bArr);
            if (qy1.d.g().c(new RepairerConfigViewImgUseWideColorGamut()) == 1 && Build.VERSION.SDK_INT >= 26) {
                if (r0()) {
                    options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
                } else {
                    options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
            }
            if (z17) {
                bitmapG = com.tencent.mm.graphics.e.b(bArr, 0, bArr.length, options);
            } else if (i16 > 0) {
                bitmapG = ao.b.decodeResource(a3.f181960a.getResources(), i16, options);
            } else if (inputStream != null) {
                bitmapG = com.tencent.mm.graphics.e.g(inputStream, null, options);
            } else {
                try {
                    if (!z16) {
                        OpenInputStream = uri != null ? a3.f181960a.getContentResolver().openInputStream(uri) : com.tencent.mm.vfs.w6.F(str);
                    } else {
                        if (x8.K0(str)) {
                            return null;
                        }
                        OpenInputStream = a3.f181960a.getAssets().open(str);
                    }
                    try {
                        bitmapG2 = com.tencent.mm.graphics.e.g(OpenInputStream, null, options);
                        if (OpenInputStream != 0) {
                            try {
                                OpenInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        bitmapG = bitmapG2;
                    } catch (Throwable th6) {
                        th = th6;
                        if (OpenInputStream != 0) {
                            try {
                                OpenInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    OpenInputStream = bitmapG2;
                }
            }
            D0(bitmapG);
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapG;
        } catch (Throwable th8) {
            D0(null);
            throw th8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap B0(android.graphics.Bitmap r10, float r11, float r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.B0(android.graphics.Bitmap, float, float, boolean):android.graphics.Bitmap");
    }

    public static Bitmap C(byte[] bArr) {
        return E(bArr, 0, 0, null);
    }

    public static Bitmap C0(Bitmap bitmap, float f16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "setAlpha", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "setAlpha", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAlpha((int) (f16 * 255.0f));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        D0(bitmapCreateBitmap);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapCreateBitmap;
    }

    public static Bitmap D(byte[] bArr, int i16, int i17, float f16, Bitmap.Config config) {
        if (x8.M0(bArr)) {
            m2.s("MicroMsg.BitmapUtil", "error input: data is null", null);
            return null;
        }
        if (i16 >= 0 && i17 >= 0) {
            return b0(0, null, bArr, null, false, f16, i16, i17, config);
        }
        m2.s("MicroMsg.BitmapUtil", "error input: targetWidth %d, targetHeight %d", Integer.valueOf(i16), Integer.valueOf(i17));
        return null;
    }

    public static void D0(Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap != null) {
            bitmap.setDensity(a3.f181960a.getResources().getDisplayMetrics().densityDpi);
            try {
                Method declaredMethod = Bitmap.class.getDeclaredMethod("setDefaultDensity", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, Integer.valueOf(a3.f181960a.getResources().getDisplayMetrics().densityDpi));
            } catch (Exception e16) {
                m2.e("MicroMsg.BitmapUtil", "Exception:%s", e16);
            }
        }
    }

    public static Bitmap E(byte[] bArr, int i16, int i17, Bitmap.Config config) {
        if (x8.M0(bArr)) {
            m2.s("MicroMsg.BitmapUtil", "error input: data is null", null);
            return null;
        }
        if (i16 >= 0 && i17 >= 0) {
            return b0(0, null, bArr, null, false, 0.0f, i16, i17, config);
        }
        m2.s("MicroMsg.BitmapUtil", "error input: targetWidth %d, targetHeight %d", Integer.valueOf(i16), Integer.valueOf(i17));
        return null;
    }

    public static Bitmap E0(Bitmap bitmap, float f16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "setContrast", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "setContrast", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{f16, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f16, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f16, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        D0(bitmapCreateBitmap);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap F(java.lang.String r6, android.graphics.BitmapFactory.Options r7) throws java.lang.Throwable {
        /*
            if (r7 != 0) goto L7
            android.graphics.BitmapFactory$Options r7 = new android.graphics.BitmapFactory$Options
            r7.<init>()
        L7:
            r0 = 0
            java.io.InputStream r1 = com.tencent.mm.vfs.w6.F(r6)     // Catch: java.lang.Throwable -> L18 java.io.IOException -> L1a
            android.graphics.Bitmap r6 = com.tencent.mm.graphics.e.g(r1, r0, r7)     // Catch: java.io.IOException -> L16 java.lang.Throwable -> L36
            if (r1 == 0) goto L15
            r1.close()     // Catch: java.io.IOException -> L15
        L15:
            return r6
        L16:
            r7 = move-exception
            goto L1c
        L18:
            r6 = move-exception
            goto L38
        L1a:
            r7 = move-exception
            r1 = r0
        L1c:
            java.lang.String r2 = "MicroMsg.BitmapUtil"
            java.lang.String r3 = "Cannot decode file '%s': %s"
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L36
            r5 = 0
            r4[r5] = r6     // Catch: java.lang.Throwable -> L36
            java.lang.String r6 = r7.getMessage()     // Catch: java.lang.Throwable -> L36
            r7 = 1
            r4[r7] = r6     // Catch: java.lang.Throwable -> L36
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r4)     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L35
            r1.close()     // Catch: java.io.IOException -> L35
        L35:
            return r0
        L36:
            r6 = move-exception
            r0 = r1
        L38:
            if (r0 == 0) goto L3d
            r0.close()     // Catch: java.io.IOException -> L3d
        L3d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.F(java.lang.String, android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }

    public static void F0(boolean z16) {
        f182570a = z16;
    }

    public static Bitmap G(String str) {
        return H(str, 2500, 2500);
    }

    public static Bitmap G0(Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapK = k(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888, false);
        Canvas canvas = new Canvas(bitmapK);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        D0(bitmapK);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapK;
    }

    public static Bitmap H(String str, int i16, int i17) {
        return I(str, i16, i17, false, null);
    }

    public static boolean H0(String str, String str2) {
        try {
            String strI = com.tencent.mm.vfs.w6.i(str2, true);
            if (strI == null) {
                m2.e("MicroMsg.BitmapUtil", "writeUserCommentInfo destPath: %s is error", str2);
                return false;
            }
            ExifInterface exifInterface = new ExifInterface(strI);
            exifInterface.setAttribute(ExifInterface.TAG_USER_COMMENT, str);
            exifInterface.saveAttributes();
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.BitmapUtil", "writeUserCommentInfo error %s", e16.getMessage());
            return false;
        }
    }

    public static Bitmap I(String str, int i16, int i17, boolean z16, BitmapFactory.Options options) throws Throwable {
        int i18;
        int i19;
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        options.inJustDecodeBounds = true;
        F(str, options);
        m2.j("MicroMsg.BitmapUtil", "decodeFileWithSample >> outWidth: %d, outHeight: %d, targetWidth: %d, targetHeight: %d, adapt: %b", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(i17), Integer.valueOf(i16), Boolean.valueOf(z16));
        if (z16 && (i18 = options.outWidth) <= i16 && (i19 = options.outHeight) <= i17) {
            i16 = i18;
            i17 = i19;
        }
        int iE = e(options.outWidth, options.outHeight, i16, i17);
        options.inSampleSize = iE;
        options.inJustDecodeBounds = false;
        m2.j("MicroMsg.BitmapUtil", "decodeFileWithSample >> inSampleSize: %d", Integer.valueOf(iE));
        return F(str, options);
    }

    public static Bitmap J(String str, int i16, int i17) throws Throwable {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        F(str, options);
        m2.j("MicroMsg.BitmapUtil", "decodeFileWithSample >> outWidth: %d, outHeight: %d, maxHeight: %d, maxWidth: %d", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(i17), Integer.valueOf(i16));
        int i18 = options.outHeight;
        int i19 = options.outWidth;
        if (i19 <= 0 || i18 <= 0 || i16 <= 0 || i17 <= 0) {
            m2.e("MicroMsg.BitmapUtil", "decodeFileWithSample invalid width or height", null);
            return null;
        }
        if (i19 < i16 && i18 < i17) {
            i17 = i18;
            i16 = i19;
        } else if (i19 * i17 >= i18 * i16) {
            i17 = (int) (i18 * (i16 / i19));
        } else {
            i16 = (int) (i19 * (i17 / i18));
        }
        if (i16 <= 0 || i17 <= 0) {
            m2.e("MicroMsg.BitmapUtil", "decodeFileWithSample: width or height became zero after adjustment", null);
            return null;
        }
        int iMax = Math.max(i19 / i16, i18 / i17);
        options.inSampleSize = iMax;
        options.inJustDecodeBounds = false;
        m2.j("MicroMsg.BitmapUtil", "decodeFileWithSample >> inSampleSize: %d", Integer.valueOf(iMax));
        Bitmap bitmapF = F(str, options);
        if (bitmapF == null || bitmapF.getWidth() == 0 || bitmapF.getHeight() == 0) {
            return null;
        }
        return B0(bitmapF, i16 / bitmapF.getWidth(), i17 / bitmapF.getHeight(), true);
    }

    public static Bitmap K(InputStream inputStream) {
        return L(inputStream, 0.0f, 0, 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap L(java.io.InputStream r5, float r6, int r7, int r8, boolean r9) throws java.io.IOException {
        /*
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r1 = 0
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 == 0) goto L10
            r1 = 1126170624(0x43200000, float:160.0)
            float r6 = r6 * r1
            int r6 = (int) r6
            r0.inDensity = r6
        L10:
            java.lang.String r6 = "MicroMsg.BitmapUtil"
            r1 = 0
            if (r7 != 0) goto L17
            if (r8 == 0) goto L7e
        L17:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r7 != 0) goto L1d
            r7 = r2
        L1d:
            if (r8 != 0) goto L20
            r8 = r2
        L20:
            boolean r2 = r5 instanceof java.io.FileInputStream
            if (r2 == 0) goto L2d
            com.tencent.mm.sdk.platformtools.j1 r2 = new com.tencent.mm.sdk.platformtools.j1
            java.io.FileInputStream r5 = (java.io.FileInputStream) r5
            r2.<init>(r5)
        L2b:
            r5 = r2
            goto L3b
        L2d:
            boolean r2 = r5.markSupported()
            if (r2 != 0) goto L3b
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream
            r3 = 65536(0x10000, float:9.1835E-41)
            r2.<init>(r5, r3)
            goto L2b
        L3b:
            r2 = 25165824(0x1800000, float:4.7019774E-38)
            r5.mark(r2)
            r2 = 1
            r0.inJustDecodeBounds = r2
            com.tencent.mm.graphics.e.g(r5, r1, r0)
            int r2 = r0.outWidth
            int r3 = r0.outHeight
            if (r7 <= r8) goto L4e
            if (r2 < r3) goto L52
        L4e:
            if (r7 >= r8) goto L55
            if (r2 <= r3) goto L55
        L52:
            r4 = r3
            r3 = r2
            r2 = r4
        L55:
            if (r9 == 0) goto L5e
            int r7 = e(r2, r3, r7, r8)
            r0.inSampleSize = r7
            goto L6f
        L5e:
            if (r2 > r7) goto L62
            if (r3 <= r8) goto L6f
        L62:
            float r9 = (float) r2
            float r7 = (float) r7
            float r9 = r9 / r7
            float r7 = (float) r3
            float r8 = (float) r8
            float r7 = r7 / r8
            float r7 = java.lang.Math.max(r9, r7)
            int r7 = (int) r7
            r0.inSampleSize = r7
        L6f:
            r7 = 0
            r0.inJustDecodeBounds = r7
            r5.reset()     // Catch: java.io.IOException -> L76
            goto L7e
        L76:
            r8 = move-exception
            java.lang.String r9 = "Failed seeking InputStream."
            java.lang.Object[] r7 = new java.lang.Object[r7]
            com.tencent.mm.sdk.platformtools.m2.n(r6, r8, r9, r7)
        L7e:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
            r0.inPreferredConfig = r7
            android.graphics.Bitmap r1 = com.tencent.mm.graphics.e.g(r5, r1, r0)     // Catch: java.lang.OutOfMemoryError -> L87
            goto L95
        L87:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.RGB_565
            r0.inPreferredConfig = r7
            android.graphics.Bitmap r1 = com.tencent.mm.graphics.e.g(r5, r1, r0)     // Catch: java.lang.OutOfMemoryError -> L90
            goto L95
        L90:
            java.lang.String r5 = "decodeStream OutOfMemoryError return null"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r5, r1)
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.L(java.io.InputStream, float, int, int, boolean):android.graphics.Bitmap");
    }

    public static Bitmap M(Bitmap bitmap, String str, int i16) {
        if (bitmap == null || bitmap.isRecycled() || Color.alpha(i16) == 0) {
            return bitmap;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap.Config config = bitmap.getConfig();
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "drawBackgroundInNeed", "(Landroid/graphics/Bitmap;Ljava/lang/String;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "drawBackgroundInNeed", "(Landroid/graphics/Bitmap;Ljava/lang/String;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(i16);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            bitmap.recycle();
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError unused) {
            return bitmap;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static Bitmap N(Bitmap bitmap, int i16, int i17, boolean z16, boolean z17) throws Throwable {
        BitmapFactory.Options options;
        double d16;
        double d17;
        double d18;
        double d19;
        int i18;
        int i19;
        int i26;
        double dCeil;
        double dCeil2;
        int i27;
        int i28;
        int width;
        int height;
        Bitmap bitmapCreateBitmap = bitmap;
        Bitmap bitmap2 = z17;
        if (bitmapCreateBitmap == null) {
            m2.e("MicroMsg.BitmapUtil", "extractThumbNail bitmap is null.", null);
            return null;
        }
        try {
            if (i16 <= 0 || i17 <= 0) {
                m2.e("MicroMsg.BitmapUtil", "extractThumbNail height:" + i16 + " width:" + i17, null);
                D0(bitmap);
                return null;
            }
            try {
                options = new BitmapFactory.Options();
                options.outHeight = bitmap.getHeight();
                options.outWidth = bitmap.getWidth();
                m2.j("MicroMsg.BitmapUtil", "extractThumbNail: round=" + i17 + "x" + i16 + ", crop=" + z16 + ", recycle=" + ((boolean) bitmap2), null);
                d16 = (double) i16;
                d17 = (((double) options.outHeight) * 1.0d) / d16;
                d18 = i17;
                d19 = (options.outWidth * 1.0d) / d18;
                i18 = (int) ((!z16 ? d17 < d19 : d17 > d19) ? d17 : d19);
            } catch (Throwable th6) {
                th = th6;
                bitmap2 = bitmapCreateBitmap;
            }
            try {
                options.inSampleSize = i18;
                if (i18 <= 1) {
                    options.inSampleSize = 1;
                }
                while (true) {
                    i19 = options.outHeight;
                    i26 = options.outWidth;
                    int i29 = options.inSampleSize;
                    if (((i19 * i26) / i29) / i29 <= 2764800) {
                        break;
                    }
                    options.inSampleSize = i29 + 1;
                }
                if (z16) {
                    if (d17 > d19) {
                        dCeil2 = Math.ceil(((d18 * 1.0d) * i19) / i26);
                        i28 = (int) dCeil2;
                        i27 = i17;
                    } else {
                        dCeil = Math.ceil(((d16 * 1.0d) * i26) / i19);
                        i27 = (int) dCeil;
                        i28 = i16;
                    }
                } else if (d17 < d19) {
                    dCeil2 = Math.ceil(((d18 * 1.0d) * i19) / i26);
                    i28 = (int) dCeil2;
                    i27 = i17;
                } else {
                    dCeil = Math.ceil(((d16 * 1.0d) * i26) / i19);
                    i27 = (int) dCeil;
                    i28 = i16;
                }
                options.inJustDecodeBounds = false;
                m2.j("MicroMsg.BitmapUtil", "bitmap required size=" + i27 + "x" + i28 + ", orig=" + options.outWidth + "x" + options.outHeight + ", sample=" + options.inSampleSize, null);
                Bitmap bitmap3 = bitmap;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap3, i27, i28, true);
                if (bitmapCreateScaledBitmap != null) {
                    if (z17 && bitmap3 != bitmapCreateScaledBitmap) {
                        m2.j("MicroMsg.BitmapUtil", "extractThumbNail bitmap recycle asdfjasjdfja asdfasd. %s", bitmap);
                        bitmap.recycle();
                    }
                    bitmap3 = bitmapCreateScaledBitmap;
                }
                if (z16) {
                    if (bitmap3.getWidth() < i17) {
                        m2.e("MicroMsg.BitmapUtil", "bmw < width %d %d", Integer.valueOf(bitmap3.getWidth()), Integer.valueOf(i17));
                        width = bitmap3.getWidth();
                    } else {
                        width = i17;
                    }
                    if (bitmap3.getHeight() < i16) {
                        m2.e("MicroMsg.BitmapUtil", "bmh < height %d %d", Integer.valueOf(bitmap3.getHeight()), Integer.valueOf(i16));
                        height = bitmap3.getHeight();
                    } else {
                        height = i16;
                    }
                    int width2 = (bitmap3.getWidth() - width) >> 1;
                    int height2 = (bitmap3.getHeight() - height) >> 1;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(height));
                    arrayList.add(Integer.valueOf(width));
                    arrayList.add(Integer.valueOf(height2));
                    arrayList.add(Integer.valueOf(width2));
                    arrayList.add(bitmap3);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumbNail", "(Landroid/graphics/Bitmap;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumbNail", "(Landroid/graphics/Bitmap;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    if (bitmapCreateBitmap == null) {
                        D0(bitmap3);
                        return bitmap3;
                    }
                    if (z17 && bitmap3 != bitmapCreateBitmap) {
                        m2.j("MicroMsg.BitmapUtil", "extractThumbNail bitmap recycle ajdfjajsdfjdsajjfsad. %s", bitmap3);
                        bitmap3.recycle();
                    }
                    bitmapCreateBitmap.getWidth();
                    bitmapCreateBitmap.getHeight();
                    bitmap3 = bitmapCreateBitmap;
                }
                D0(bitmap3);
                return bitmap3;
            } catch (Throwable th7) {
                th = th7;
                bitmap2 = bitmap;
                D0(bitmap2);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    public static Bitmap O(String str, int i16, int i17, boolean z16) throws Throwable {
        InputStream inputStreamF;
        BitmapFactory.Options optionsJ0;
        ?? r26 = 0;
        try {
            if (x8.K0(str)) {
                m2.e("MicroMsg.BitmapUtil", "extractThumbNail path null or nil", null);
                return null;
            }
            try {
                optionsJ0 = j0(str);
                inputStreamF = com.tencent.mm.vfs.w6.F(str);
            } catch (FileNotFoundException e16) {
                e = e16;
                inputStreamF = null;
            } catch (Throwable th6) {
                th = th6;
                if (r26 != 0) {
                    try {
                        r26.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
            try {
                Bitmap bitmapP = P(inputStreamF, optionsJ0, optionsJ0.outWidth, optionsJ0.outHeight, i17, i16, z16);
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (IOException unused2) {
                    }
                }
                return bitmapP;
            } catch (FileNotFoundException e17) {
                e = e17;
                m2.n("MicroMsg.BitmapUtil", e, "Failed decode bitmap.", new Object[0]);
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable th7) {
            th = th7;
            r26 = str;
        }
    }

    public static Bitmap P(InputStream inputStream, BitmapFactory.Options options, int i16, int i17, int i18, int i19, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str;
        BitmapFactory.Options options2;
        double dCeil;
        double dCeil2;
        int i26;
        int i27;
        int width;
        int height;
        if (i18 <= 0 || i19 <= 0) {
            m2.e("MicroMsg.BitmapUtil", "extractThumbNail height:" + i19 + " width:" + i18, null);
            return null;
        }
        if (i16 <= 0 || i17 <= 0) {
            m2.e("MicroMsg.BitmapUtil", "decode[%s] error, outHeight[%d] outWidth[%d]", inputStream, Integer.valueOf(i16), Integer.valueOf(i17));
            return null;
        }
        try {
            options2 = new BitmapFactory.Options();
            m2.j("MicroMsg.BitmapUtil", "extractThumbNail: round=" + i18 + "x" + i19 + ", crop=" + z16, null);
            double d16 = i17;
            double d17 = i19;
            double d18 = (d16 * 1.0d) / d17;
            double d19 = i16;
            double d26 = i18;
            double d27 = (d19 * 1.0d) / d26;
            int i28 = (int) ((!z16 ? d18 < d27 : d18 > d27) ? d18 : d27);
            try {
                options2.inSampleSize = i28;
                if (i28 <= 1) {
                    options2.inSampleSize = 1;
                }
                while (true) {
                    int i29 = options2.inSampleSize;
                    if (((i17 * i16) / i29) / i29 <= 2764800) {
                        break;
                    }
                    options2.inSampleSize = i29 + 1;
                }
                if (z16) {
                    if (d18 > d27) {
                        dCeil2 = Math.ceil(((d26 * 1.0d) * d16) / d19);
                        i27 = (int) dCeil2;
                        i26 = i18;
                    } else {
                        dCeil = Math.ceil(((d17 * 1.0d) * d19) / d16);
                        i26 = (int) dCeil;
                        i27 = i19;
                    }
                } else if (d18 < d27) {
                    dCeil2 = Math.ceil(((d26 * 1.0d) * d16) / d19);
                    i27 = (int) dCeil2;
                    i26 = i18;
                } else {
                    dCeil = Math.ceil(((d17 * 1.0d) * d19) / d16);
                    i26 = (int) dCeil;
                    i27 = i19;
                }
                if (i27 <= 0) {
                    i27 = 1;
                }
                if (i26 <= 0) {
                    i26 = 1;
                }
                options2.inMutable = true;
                str = "MicroMsg.BitmapUtil";
            } catch (OutOfMemoryError e16) {
                e = e16;
                str = "MicroMsg.BitmapUtil";
            }
        } catch (OutOfMemoryError e17) {
            e = e17;
            str = "MicroMsg.BitmapUtil";
        }
        try {
            m2.j(str, "bitmap required size=" + i26 + "x" + i27 + ", orig=" + i16 + "x" + i17 + ", sample=" + options2.inSampleSize, null);
            Bitmap bitmapG = com.tencent.mm.graphics.e.g(inputStream, null, options2);
            if (bitmapG == null) {
                m2.e(str, "bitmap decode failed", null);
                return null;
            }
            bitmapG.getWidth();
            bitmapG.getHeight();
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapG, i26, i27, true);
            if (bitmapG != bitmapCreateScaledBitmap && bitmapCreateScaledBitmap != null) {
                m2.j(str, "extractThumbNail bitmap recycle adsfad. %s", bitmapG);
                bitmapG.recycle();
                bitmapG = bitmapCreateScaledBitmap;
            }
            if (z16) {
                if (bitmapG.getWidth() < i18) {
                    m2.e(str, "bmw < width %d %d", Integer.valueOf(bitmapG.getWidth()), Integer.valueOf(i18));
                    width = bitmapG.getWidth();
                } else {
                    width = i18;
                }
                if (bitmapG.getHeight() < i19) {
                    m2.e(str, "bmh < height %d %d", Integer.valueOf(bitmapG.getHeight()), Integer.valueOf(i19));
                    height = bitmapG.getHeight();
                } else {
                    height = i19;
                }
                int width2 = (bitmapG.getWidth() - width) >> 1;
                int height2 = (bitmapG.getHeight() - height) >> 1;
                if (width2 < 0 || height2 < 0) {
                    m2.e(str, "fix crop image error %d %d %d %d", Integer.valueOf(bitmapG.getWidth()), Integer.valueOf(bitmapG.getHeight()), Integer.valueOf(width), Integer.valueOf(height));
                    if (width2 < 0) {
                        width2 = 0;
                    }
                    if (height2 < 0) {
                        height2 = 0;
                    }
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(width));
                arrayList.add(Integer.valueOf(height2));
                arrayList.add(Integer.valueOf(width2));
                arrayList.add(bitmapG);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumbNailFromStream", "(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;IIIIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumbNailFromStream", "(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;IIIIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                if (bitmapCreateBitmap == null) {
                    return bitmapG;
                }
                if (bitmapCreateBitmap != bitmapG) {
                    m2.j(str, "extractThumbNail bitmap recycle adsfaasdfad. %s", bitmapG);
                    bitmapG.recycle();
                    bitmapG = bitmapCreateBitmap;
                }
                bitmapG.getWidth();
                bitmapG.getHeight();
            }
            D0(bitmapG);
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapG;
        } catch (OutOfMemoryError e18) {
            e = e18;
            m2.e(str, "decode bitmap failed: " + e.getMessage(), null);
            return null;
        }
    }

    public static Bitmap Q(Bitmap bitmap, int i16, int i17, boolean z16) {
        int height;
        int width;
        Bitmap bitmap2 = bitmap;
        float f16 = 2.5f;
        if (bitmap.getHeight() >= bitmap.getWidth()) {
            float height2 = bitmap.getHeight() / bitmap.getWidth();
            if (height2 <= 2.0f) {
                width = (int) (((i16 * 1.0d) * bitmap.getWidth()) / bitmap.getHeight());
                height = i16;
            } else {
                if (height2 > 2.5d) {
                    int height3 = (bitmap.getHeight() - ((int) (bitmap.getWidth() * 2.5f))) / 2;
                    int width2 = bitmap.getWidth();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf((int) (bitmap.getWidth() * 2.5f)));
                    arrayList.add(Integer.valueOf(width2));
                    arrayList.add(Integer.valueOf(height3));
                    arrayList.add(0);
                    arrayList.add(bitmap2);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumeNail", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumeNail", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    bitmap2 = bitmapCreateBitmap;
                } else {
                    f16 = height2;
                }
                height = (int) (56 * f16);
                width = 56;
            }
        } else {
            float width3 = bitmap.getWidth() / bitmap.getHeight();
            if (width3 <= 2.0f) {
                height = (int) (((i17 * 1.0d) * bitmap.getHeight()) / bitmap.getWidth());
                width = i17;
            } else {
                if (width3 > 2.5d) {
                    int width4 = (bitmap.getWidth() - ((int) (bitmap.getHeight() * 2.5f))) / 2;
                    int height4 = bitmap.getHeight();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(height4));
                    arrayList2.add(Integer.valueOf((int) (bitmap.getHeight() * 2.5f)));
                    arrayList2.add(0);
                    arrayList2.add(Integer.valueOf(width4));
                    arrayList2.add(bitmap2);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumeNail", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
                    ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumeNail", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    bitmap2 = bitmapCreateBitmap2;
                } else {
                    f16 = width3;
                }
                height = 56;
                width = (int) (56 * f16);
            }
        }
        bitmap2.getWidth();
        bitmap2.getHeight();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, width, height, true);
        if (bitmapCreateScaledBitmap != null && bitmap2 != bitmapCreateScaledBitmap) {
            m2.j("MicroMsg.BitmapUtil", "extractThumeNail bitmap recycle. %s", bitmap2);
            bitmap2.recycle();
            bitmap2 = bitmapCreateScaledBitmap;
        }
        if (!z16) {
            return bitmap2;
        }
        int width5 = (bitmap2.getWidth() - i17) >> 1;
        int height5 = (bitmap2.getHeight() - i16) >> 1;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i16));
        arrayList3.add(Integer.valueOf(i17));
        arrayList3.add(Integer.valueOf(height5));
        arrayList3.add(Integer.valueOf(width5));
        arrayList3.add(bitmap2);
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumeNail", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((Bitmap) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue(), ((Integer) arrayList3.get(2)).intValue(), ((Integer) arrayList3.get(3)).intValue(), ((Integer) arrayList3.get(4)).intValue());
        ie0.a.e(obj3, bitmapCreateBitmap3, "com/tencent/mm/sdk/platformtools/BitmapUtil", "extractThumeNail", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        if (bitmapCreateBitmap3 == null) {
            return bitmap2;
        }
        if (bitmap2 != bitmapCreateBitmap3) {
            m2.j("MicroMsg.BitmapUtil", "extractThumeNail bitmap recycle 2. %s", bitmap2);
            bitmap2.recycle();
        }
        bitmapCreateBitmap3.getWidth();
        bitmapCreateBitmap3.getHeight();
        return bitmapCreateBitmap3;
    }

    public static Bitmap R(Bitmap bitmap, float f16, int i16, boolean z16, long j16) {
        int i17;
        int i18;
        int i19;
        long j17;
        int i26 = i16;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iRound = Math.round(bitmap.getWidth() * f16);
        int iRound2 = Math.round(bitmap.getHeight() * f16);
        if (iRound <= 10 || iRound2 <= 10) {
            iRound = bitmap.getWidth();
            iRound2 = bitmap.getHeight();
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iRound, iRound2, false);
        Bitmap.Config config = bitmapCreateScaledBitmap.getConfig();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Boolean.TRUE);
        arrayList.add(config);
        Collections.reverse(arrayList);
        ie0.a.d(bitmapCreateScaledBitmap, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "fastBlurBitmap", "(Landroid/graphics/Bitmap;FIZJ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
        ie0.a.e(bitmapCreateScaledBitmap, bitmapCopy, "com/tencent/mm/sdk/platformtools/BitmapUtil", "fastBlurBitmap", "(Landroid/graphics/Bitmap;FIZJ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        if (i26 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i27 = width * height;
        int[] iArr = new int[i27];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i28 = width - 1;
        int i29 = height - 1;
        if (i28 <= 0 || i29 <= 0) {
            return null;
        }
        int i36 = i26 + i26 + 1;
        int[] iArr2 = new int[i27];
        int[] iArr3 = new int[i27];
        int[] iArr4 = new int[i27];
        int[] iArr5 = new int[Math.max(width, height)];
        int i37 = (i36 + 1) >> 1;
        int i38 = i37 * i37;
        int i39 = i38 * 256;
        int[] iArr6 = new int[i39];
        for (int i46 = 0; i46 < i39; i46++) {
            iArr6[i46] = i46 / i38;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i36, 3);
        int i47 = i26 + 1;
        int i48 = 0;
        int i49 = 0;
        int i56 = 0;
        while (true) {
            int i57 = i29;
            String str = "fastBlurBitmap timeOut and return null";
            int[] iArr8 = iArr5;
            String str2 = "MicroMsg.BitmapUtil";
            if (i48 >= height) {
                int[] iArr9 = iArr4;
                int i58 = i36;
                int[] iArr10 = iArr2;
                int[] iArr11 = iArr3;
                int i59 = height;
                int i66 = 0;
                while (i66 < width) {
                    int i67 = -i26;
                    int i68 = i67 * width;
                    if (z16 && g(jCurrentTimeMillis, j16)) {
                        m2.e(str2, str, null);
                        return null;
                    }
                    int[] iArr12 = iArr6;
                    int i69 = i67;
                    String str3 = str;
                    int i76 = 0;
                    int i77 = 0;
                    int i78 = 0;
                    int i79 = 0;
                    int i86 = 0;
                    int i87 = 0;
                    int i88 = 0;
                    int i89 = 0;
                    int i96 = i68;
                    int i97 = 0;
                    while (i69 <= i26) {
                        String str4 = str2;
                        int iMax = Math.max(0, i96) + i66;
                        int[] iArr13 = iArr7[i69 + i26];
                        iArr13[0] = iArr10[iMax];
                        iArr13[1] = iArr11[iMax];
                        iArr13[2] = iArr9[iMax];
                        int iAbs = i47 - Math.abs(i69);
                        i76 += iArr10[iMax] * iAbs;
                        i97 += iArr11[iMax] * iAbs;
                        i77 += iArr9[iMax] * iAbs;
                        if (i69 > 0) {
                            i87 += iArr13[0];
                            i88 += iArr13[1];
                            i89 += iArr13[2];
                        } else {
                            i78 += iArr13[0];
                            i79 += iArr13[1];
                            i86 += iArr13[2];
                        }
                        int i98 = i57;
                        if (i69 < i98) {
                            i96 += width;
                        }
                        i69++;
                        i57 = i98;
                        str2 = str4;
                    }
                    String str5 = str2;
                    int i99 = i57;
                    if (z16 && g(jCurrentTimeMillis, j16)) {
                        m2.e(str5, str3, null);
                        return null;
                    }
                    str = str3;
                    long j18 = jCurrentTimeMillis;
                    int i100 = i66;
                    int i101 = i59;
                    int i102 = 0;
                    int i103 = i26;
                    while (i102 < i101) {
                        iArr[i100] = (iArr[i100] & (-16777216)) | (iArr12[i76] << 16) | (iArr12[i97] << 8) | iArr12[i77];
                        int i104 = i76 - i78;
                        int i105 = i97 - i79;
                        int i106 = i77 - i86;
                        int[] iArr14 = iArr7[((i103 - i26) + i58) % i58];
                        int i107 = i78 - iArr14[0];
                        int i108 = i79 - iArr14[1];
                        int i109 = i86 - iArr14[2];
                        if (i66 == 0) {
                            iArr8[i102] = Math.min(i102 + i47, i99) * width;
                        }
                        int i110 = iArr8[i102] + i66;
                        int i111 = iArr10[i110];
                        iArr14[0] = i111;
                        int i112 = iArr11[i110];
                        iArr14[1] = i112;
                        int i113 = iArr9[i110];
                        iArr14[2] = i113;
                        int i114 = i87 + i111;
                        int i115 = i88 + i112;
                        int i116 = i89 + i113;
                        i76 = i104 + i114;
                        i97 = i105 + i115;
                        i77 = i106 + i116;
                        i103 = (i103 + 1) % i58;
                        int[] iArr15 = iArr7[i103];
                        int i117 = iArr15[0];
                        i78 = i107 + i117;
                        int i118 = iArr15[1];
                        i79 = i108 + i118;
                        int i119 = iArr15[2];
                        i86 = i109 + i119;
                        i87 = i114 - i117;
                        i88 = i115 - i118;
                        i89 = i116 - i119;
                        i100 += width;
                        i102++;
                        i26 = i16;
                    }
                    i66++;
                    i26 = i16;
                    i59 = i101;
                    i57 = i99;
                    iArr6 = iArr12;
                    str2 = str5;
                    jCurrentTimeMillis = j18;
                }
                bitmapCopy.setPixels(iArr, 0, width, 0, 0, width, i59);
                return bitmapCopy;
            }
            if (z16) {
                i18 = i48;
                i19 = height;
                j17 = j16;
                if (g(jCurrentTimeMillis, j17)) {
                    m2.e("MicroMsg.BitmapUtil", "fastBlurBitmap timeOut and return null", null);
                    return null;
                }
                i17 = i36;
            } else {
                i17 = i36;
                i18 = i48;
                i19 = height;
                j17 = j16;
            }
            int[] iArr16 = iArr4;
            int i120 = -i26;
            int i121 = 0;
            int i122 = 0;
            int i123 = 0;
            int i124 = 0;
            int i125 = 0;
            int i126 = 0;
            int i127 = 0;
            int i128 = 0;
            int i129 = 0;
            while (i120 <= i26) {
                int[] iArr17 = iArr2;
                int[] iArr18 = iArr3;
                int i130 = iArr[i49 + Math.min(i28, Math.max(i120, 0))];
                int[] iArr19 = iArr7[i120 + i26];
                iArr19[0] = (i130 & 16711680) >> 16;
                iArr19[1] = (i130 & 65280) >> 8;
                iArr19[2] = i130 & 255;
                int iAbs2 = i47 - Math.abs(i120);
                int i131 = iArr19[0];
                i121 += i131 * iAbs2;
                int i132 = iArr19[1];
                i122 += i132 * iAbs2;
                int i133 = iArr19[2];
                i123 += iAbs2 * i133;
                if (i120 > 0) {
                    i127 += i131;
                    i128 += i132;
                    i129 += i133;
                } else {
                    i124 += i131;
                    i125 += i132;
                    i126 += i133;
                }
                i120++;
                iArr3 = iArr18;
                iArr2 = iArr17;
            }
            int[] iArr20 = iArr2;
            int[] iArr21 = iArr3;
            if (z16 && g(jCurrentTimeMillis, j17)) {
                m2.e("MicroMsg.BitmapUtil", "fastBlurBitmap timeOut and return null", null);
                return null;
            }
            int i134 = i26;
            for (int i135 = 0; i135 < width; i135++) {
                iArr20[i49] = iArr6[i121];
                iArr21[i49] = iArr6[i122];
                iArr16[i49] = iArr6[i123];
                int i136 = i121 - i124;
                int i137 = i122 - i125;
                int i138 = i123 - i126;
                int[] iArr22 = iArr7[((i134 - i26) + i17) % i17];
                int i139 = i124 - iArr22[0];
                int i140 = i125 - iArr22[1];
                int i141 = i126 - iArr22[2];
                if (i18 == 0) {
                    iArr8[i135] = Math.min(i135 + i26 + 1, i28);
                }
                int i142 = iArr[i56 + iArr8[i135]];
                int i143 = (i142 & 16711680) >> 16;
                iArr22[0] = i143;
                int i144 = (i142 & 65280) >> 8;
                iArr22[1] = i144;
                int i145 = i142 & 255;
                iArr22[2] = i145;
                int i146 = i127 + i143;
                int i147 = i128 + i144;
                int i148 = i129 + i145;
                i121 = i136 + i146;
                i122 = i137 + i147;
                i123 = i138 + i148;
                i134 = (i134 + 1) % i17;
                int[] iArr23 = iArr7[i134 % i17];
                int i149 = iArr23[0];
                i124 = i139 + i149;
                int i150 = iArr23[1];
                i125 = i140 + i150;
                int i151 = iArr23[2];
                i126 = i141 + i151;
                i127 = i146 - i149;
                i128 = i147 - i150;
                i129 = i148 - i151;
                i49++;
            }
            i56 += width;
            i48 = i18 + 1;
            i29 = i57;
            iArr5 = iArr8;
            height = i19;
            i36 = i17;
            iArr4 = iArr16;
            iArr3 = iArr21;
            iArr2 = iArr20;
        }
    }

    public static Bitmap S(Bitmap bitmap, int i16) {
        int[] iArr;
        int i17 = i16;
        if (bitmap == null) {
            m2.s("MicroMsg.BitmapUtil", "fastblur: but sentBitmap is null", null);
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Boolean.TRUE);
        arrayList.add(config);
        Collections.reverse(arrayList);
        ie0.a.d(bitmap, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "fastblur", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCopy = bitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
        ie0.a.e(bitmap, bitmapCopy, "com/tencent/mm/sdk/platformtools/BitmapUtil", "fastblur", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        if (i17 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i18 = width * height;
        int[] iArr2 = new int[i18];
        StringBuilder sb6 = new StringBuilder();
        sb6.append(width);
        String str = " ";
        sb6.append(" ");
        sb6.append(height);
        sb6.append(" ");
        sb6.append(i18);
        m2.e("pix", sb6.toString(), null);
        bitmapCopy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i19 = width - 1;
        int i26 = height - 1;
        int i27 = i17 + i17 + 1;
        int[] iArr3 = new int[i18];
        int[] iArr4 = new int[i18];
        int[] iArr5 = new int[i18];
        int[] iArr6 = new int[Math.max(width, height)];
        int i28 = (i27 + 1) >> 1;
        int i29 = i28 * i28;
        int i36 = i29 * 256;
        int[] iArr7 = new int[i36];
        for (int i37 = 0; i37 < i36; i37++) {
            iArr7[i37] = i37 / i29;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i27, 3);
        int i38 = i17 + 1;
        int i39 = 0;
        int i46 = 0;
        int i47 = 0;
        while (i39 < height) {
            String str2 = str;
            int i48 = -i17;
            int i49 = 0;
            int i56 = 0;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            int i66 = 0;
            int i67 = 0;
            int i68 = 0;
            int i69 = 0;
            while (i48 <= i17) {
                int i76 = height;
                int i77 = i26;
                int i78 = iArr2[i46 + Math.min(i19, Math.max(i48, 0))];
                int[] iArr9 = iArr8[i48 + i17];
                iArr9[0] = (i78 & 16711680) >> 16;
                iArr9[1] = (i78 & 65280) >> 8;
                iArr9[2] = i78 & 255;
                int iAbs = i38 - Math.abs(i48);
                int i79 = iArr9[0];
                i49 += i79 * iAbs;
                int i86 = iArr9[1];
                i56 += i86 * iAbs;
                int i87 = iArr9[2];
                i57 += iAbs * i87;
                if (i48 > 0) {
                    i67 += i79;
                    i68 += i86;
                    i69 += i87;
                } else {
                    i58 += i79;
                    i59 += i86;
                    i66 += i87;
                }
                i48++;
                height = i76;
                i26 = i77;
            }
            int i88 = height;
            int i89 = i26;
            int i96 = i17;
            int i97 = 0;
            while (i97 < width) {
                iArr3[i46] = iArr7[i49];
                iArr4[i46] = iArr7[i56];
                iArr5[i46] = iArr7[i57];
                int i98 = i49 - i58;
                int i99 = i56 - i59;
                int i100 = i57 - i66;
                int[] iArr10 = iArr8[((i96 - i17) + i27) % i27];
                int i101 = i58 - iArr10[0];
                int i102 = i59 - iArr10[1];
                int i103 = i66 - iArr10[2];
                if (i39 == 0) {
                    iArr = iArr7;
                    iArr6[i97] = Math.min(i97 + i17 + 1, i19);
                } else {
                    iArr = iArr7;
                }
                int i104 = iArr2[i47 + iArr6[i97]];
                int i105 = (i104 & 16711680) >> 16;
                iArr10[0] = i105;
                int i106 = (i104 & 65280) >> 8;
                iArr10[1] = i106;
                int i107 = i104 & 255;
                iArr10[2] = i107;
                int i108 = i67 + i105;
                int i109 = i68 + i106;
                int i110 = i69 + i107;
                i49 = i98 + i108;
                i56 = i99 + i109;
                i57 = i100 + i110;
                i96 = (i96 + 1) % i27;
                int[] iArr11 = iArr8[i96 % i27];
                int i111 = iArr11[0];
                i58 = i101 + i111;
                int i112 = iArr11[1];
                i59 = i102 + i112;
                int i113 = iArr11[2];
                i66 = i103 + i113;
                i67 = i108 - i111;
                i68 = i109 - i112;
                i69 = i110 - i113;
                i46++;
                i97++;
                iArr7 = iArr;
            }
            i47 += width;
            i39++;
            str = str2;
            height = i88;
            i26 = i89;
        }
        int i114 = height;
        String str3 = str;
        int[] iArr12 = iArr7;
        int i115 = i26;
        int i116 = 0;
        while (i116 < width) {
            int i117 = -i17;
            int i118 = i117 * width;
            int i119 = 0;
            int i120 = 0;
            int i121 = 0;
            int i122 = 0;
            int i123 = 0;
            int i124 = 0;
            int i125 = 0;
            int i126 = 0;
            int i127 = 0;
            while (i117 <= i17) {
                int[] iArr13 = iArr6;
                int iMax = Math.max(0, i118) + i116;
                int[] iArr14 = iArr8[i117 + i17];
                iArr14[0] = iArr3[iMax];
                iArr14[1] = iArr4[iMax];
                iArr14[2] = iArr5[iMax];
                int iAbs2 = i38 - Math.abs(i117);
                i119 += iArr3[iMax] * iAbs2;
                i120 += iArr4[iMax] * iAbs2;
                i121 += iArr5[iMax] * iAbs2;
                if (i117 > 0) {
                    i125 += iArr14[0];
                    i126 += iArr14[1];
                    i127 += iArr14[2];
                } else {
                    i122 += iArr14[0];
                    i123 += iArr14[1];
                    i124 += iArr14[2];
                }
                int i128 = i115;
                if (i117 < i128) {
                    i118 += width;
                }
                i117++;
                i115 = i128;
                iArr6 = iArr13;
            }
            int[] iArr15 = iArr6;
            int i129 = i115;
            int i130 = i116;
            int i131 = i17;
            int i132 = i114;
            int i133 = 0;
            while (i133 < i132) {
                iArr2[i130] = (iArr2[i130] & (-16777216)) | (iArr12[i119] << 16) | (iArr12[i120] << 8) | iArr12[i121];
                int i134 = i119 - i122;
                int i135 = i120 - i123;
                int i136 = i121 - i124;
                int[] iArr16 = iArr8[((i131 - i17) + i27) % i27];
                int i137 = i122 - iArr16[0];
                int i138 = i123 - iArr16[1];
                int i139 = i124 - iArr16[2];
                if (i116 == 0) {
                    iArr15[i133] = Math.min(i133 + i38, i129) * width;
                }
                int i140 = iArr15[i133] + i116;
                int i141 = iArr3[i140];
                iArr16[0] = i141;
                int i142 = iArr4[i140];
                iArr16[1] = i142;
                int i143 = iArr5[i140];
                iArr16[2] = i143;
                int i144 = i125 + i141;
                int i145 = i126 + i142;
                int i146 = i127 + i143;
                i119 = i134 + i144;
                i120 = i135 + i145;
                i121 = i136 + i146;
                i131 = (i131 + 1) % i27;
                int[] iArr17 = iArr8[i131];
                int i147 = iArr17[0];
                i122 = i137 + i147;
                int i148 = iArr17[1];
                i123 = i138 + i148;
                int i149 = iArr17[2];
                i124 = i139 + i149;
                i125 = i144 - i147;
                i126 = i145 - i148;
                i127 = i146 - i149;
                i130 += width;
                i133++;
                i17 = i16;
            }
            i116++;
            i17 = i16;
            i114 = i132;
            i115 = i129;
            iArr6 = iArr15;
        }
        int i150 = i114;
        m2.e("pix", width + str3 + i150 + str3 + i18, null);
        bitmapCopy.setPixels(iArr2, 0, width, 0, 0, width, i150);
        D0(bitmapCopy);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapCopy;
    }

    public static String T(String str) {
        try {
            String strI = com.tencent.mm.vfs.w6.i(str, false);
            if (strI == null) {
                m2.e("MicroMsg.BitmapUtil", "getAIGCInfoFromFile imgPath: %s is error", str);
                return null;
            }
            String attribute = new ExifInterface(strI).getAttribute(ExifInterface.TAG_USER_COMMENT);
            if (attribute == null) {
                ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).getClass();
                byte[] bArrNativeGetAigcInfoFromFile = MMWXGFJNI.nativeGetAigcInfoFromFile(strI);
                return bArrNativeGetAigcInfoFromFile != null ? new String(bArrNativeGetAigcInfoFromFile) : attribute;
            }
            if (!attribute.contains("\"AIGC")) {
                return null;
            }
            m2.j("MicroMsg.BitmapUtil", "getAIGCInfoFromFile imgPath: %s, userComment: %s", str, attribute);
            return attribute;
        } catch (Exception e16) {
            m2.e("MicroMsg.BitmapUtil", "getAIGCInfoFromFile error %s", e16.getMessage());
            return null;
        }
    }

    public static Bitmap U(Bitmap bitmap, Rect rect, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap == null) {
            return null;
        }
        D0(bitmap);
        try {
            int i16 = rect.left;
            int i17 = rect.top;
            int iWidth = rect.width();
            int iHeight = rect.height();
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Boolean.FALSE);
            aVar.c(null);
            aVar.c(Integer.valueOf(iHeight));
            aVar.c(Integer.valueOf(iWidth));
            aVar.c(Integer.valueOf(i17));
            aVar.c(Integer.valueOf(i16));
            aVar.c(bitmap);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "getBitmapFromRect", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "getBitmapFromRect", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            if (z16) {
                m2.j("MicroMsg.BitmapUtil", "getBitmapFromRect bitmap recycle %s", bitmap);
                bitmap.recycle();
            }
            D0(bitmapCreateBitmap);
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapCreateBitmap;
        } catch (Throwable th6) {
            m2.n("MicroMsg.BitmapUtil", th6, "getBitmapFromRect exception", new Object[0]);
            return null;
        }
    }

    public static Bitmap V(Bitmap bitmap, Rect rect, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap == null) {
            return null;
        }
        D0(bitmap);
        try {
            int i16 = rect.left;
            int i17 = rect.top;
            int iWidth = rect.width();
            int iHeight = rect.height();
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Boolean.FALSE);
            aVar.c(null);
            aVar.c(Integer.valueOf(iHeight));
            aVar.c(Integer.valueOf(iWidth));
            aVar.c(Integer.valueOf(i17));
            aVar.c(Integer.valueOf(i16));
            aVar.c(bitmap);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "getBitmapFromRectFixed", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "getBitmapFromRectFixed", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            if (z16) {
                m2.j("MicroMsg.BitmapUtil", "getBitmapFromRect bitmap recycle %s", bitmap);
                bitmap.recycle();
            }
            D0(bitmapCreateBitmap);
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapCreateBitmap;
        } catch (Throwable th6) {
            m2.n("MicroMsg.BitmapUtil", th6, "getBitmapFromRect exception", new Object[0]);
            return null;
        }
    }

    public static Bitmap W(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "getBitmapFromView", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "getBitmapFromView", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable background = view.getBackground();
        if (background != null) {
            background.draw(canvas);
        }
        view.draw(canvas);
        D0(bitmapCreateBitmap);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapCreateBitmap;
    }

    public static Bitmap X(int i16) {
        return a0(i16, null, null, null, false, 0.0f, 0, 0);
    }

    public static Bitmap Y(int i16, float f16) {
        return a0(i16, null, null, null, false, f16, 0, 0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:142|86|(10:89|(1:91)(2:92|(1:94))|140|99|(1:101)|(6:103|(1:108)|(2:111|112)|(2:144|116)|119|136)(1:113)|114|(0)|119|136)(1:88)|98|140|99|(0)|(0)(0)|114|(0)|119|136) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x00b0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00b1, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0050 A[Catch: all -> 0x00b0, TryCatch #1 {all -> 0x00b0, blocks: (B:99:0x0047, B:101:0x0050, B:103:0x0057, B:111:0x0087), top: B:140:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0057 A[Catch: all -> 0x00b0, TryCatch #1 {all -> 0x00b0, blocks: (B:99:0x0047, B:101:0x0050, B:103:0x0057, B:111:0x0087), top: B:140:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.graphics.BitmapFactory$Options] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap Z(int r21, java.lang.String r22, byte[] r23, android.net.Uri r24, java.io.InputStream r25, boolean r26, float r27, int r28, int r29, android.graphics.Bitmap.Config r30) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.Z(int, java.lang.String, byte[], android.net.Uri, java.io.InputStream, boolean, float, int, int, android.graphics.Bitmap$Config):android.graphics.Bitmap");
    }

    public static byte[] a(Bitmap bitmap) {
        return b(bitmap, 100);
    }

    public static Bitmap a0(int i16, String str, byte[] bArr, Uri uri, boolean z16, float f16, int i17, int i18) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        return Z(i16, str, bArr, uri, null, z16, f16, i17, i18, null);
    }

    public static byte[] b(Bitmap bitmap, int i16) throws IOException {
        if (bitmap == null || bitmap.isRecycled()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        h(bitmap, Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e16) {
            m2.n("MicroMsg.BitmapUtil", e16, "", new Object[0]);
        }
        return byteArray;
    }

    public static Bitmap b0(int i16, String str, byte[] bArr, Uri uri, boolean z16, float f16, int i17, int i18, Bitmap.Config config) {
        return Z(i16, str, bArr, uri, null, z16, f16, i17, i18, config);
    }

    public static byte[] c(Bitmap bitmap) throws IOException {
        if (bitmap == null || bitmap.isRecycled()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        h(bitmap, Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e16) {
            m2.n("MicroMsg.BitmapUtil", e16, "", new Object[0]);
        }
        return byteArray;
    }

    public static Bitmap c0(InputStream inputStream) {
        return Z(0, null, null, null, inputStream, false, 0.0f, 0, 0, null);
    }

    public static Bitmap d(Bitmap bitmap, Bitmap bitmap2, RectF rectF) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "blendBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/RectF;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "blendBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/RectF;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), (Paint) null);
        Rect rect = new Rect();
        rectF.round(rect);
        canvas.drawBitmap(bitmap2, rect, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), (Paint) null);
        return bitmapCreateBitmap;
    }

    public static Bitmap d0(String str) {
        return e0(str, 0, 0, 0.0f);
    }

    public static int e(int i16, int i17, int i18, int i19) {
        if (i16 <= i19 && i17 <= i18) {
            return 1;
        }
        int iRound = i17 > i16 ? Math.round((i16 / i19) + 0.5f) : Math.round((i17 / i18) + 0.5f);
        while ((i17 * i16) / (iRound * iRound) > i18 * i19 * 2) {
            iRound++;
        }
        return iRound;
    }

    public static Bitmap e0(String str, int i16, int i17, float f16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        return a0(0, str, null, null, false, f16, i16, i17);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            long jMin = Math.min(l0(), 99614720L);
            long allocationByteCount = bitmap.getAllocationByteCount();
            m2.j("MicroMsg.BitmapUtil", "checkImgInsideCanvasMaxBitmapSize: current free memory: %d, previewDecodedBmLength: %d", Long.valueOf(jMin), Long.valueOf(allocationByteCount));
            if (jMin >= allocationByteCount) {
                return bitmap;
            }
            float fSqrt = (float) Math.sqrt(jMin / allocationByteCount);
            return B0(bitmap, fSqrt, fSqrt, true);
        } catch (Exception e16) {
            m2.n("MicroMsg.BitmapUtil", e16, "checkImgInsideCanvasMaxBitmapSize, others", new Object[0]);
            return bitmap;
        } catch (OutOfMemoryError e17) {
            m2.n("MicroMsg.BitmapUtil", e17, "checkImgInsideCanvasMaxBitmapSize: out of memory! try use fallback bitmap", new Object[0]);
            return bitmap;
        }
    }

    public static Bitmap f0(Bitmap bitmap, int i16, int i17, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapCreateBitmap;
        if (bitmap == null) {
            return null;
        }
        D0(bitmap);
        float f16 = i16;
        float width = bitmap.getWidth();
        float f17 = i17;
        float height = bitmap.getHeight();
        float fMax = Math.max(f16 / width, f17 / height);
        float f18 = width * fMax;
        float f19 = fMax * height;
        float f26 = (f16 - f18) / 2.0f;
        float f27 = (f17 - f19) / 2.0f;
        RectF rectF = new RectF(f26, f27, f18 + f26, f19 + f27);
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            m2.s("MicroMsg.BitmapUtil", "get center crop bitmap, config is null", null);
            config = Bitmap.Config.ARGB_8888;
        }
        try {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(Integer.valueOf(i16));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "getCenterCropBitmap", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "getCenterCropBitmap", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            } catch (Throwable unused) {
                m2.e("MicroMsg.BitmapUtil", "BitmapUtil decode getCenterCropBitmap fail", null);
                return bitmap;
            }
        } catch (Throwable unused2) {
            Bitmap.Config config2 = Bitmap.Config.RGB_565;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(config2);
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            arrayList2.add(Integer.valueOf(i16));
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "getCenterCropBitmap", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "getCenterCropBitmap", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
        if (z16) {
            m2.j("MicroMsg.BitmapUtil", "getCenterCropBitmap bitmap recycle %s", bitmap);
            bitmap.recycle();
        }
        D0(bitmapCreateBitmap);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapCreateBitmap;
    }

    public static boolean g(long j16, long j17) {
        return j17 != -1 && System.currentTimeMillis() - j16 > j17;
    }

    public static DisplayMetrics g0() {
        if (f182572c == null) {
            f182572c = a3.f181960a.getResources().getDisplayMetrics();
        }
        return f182572c;
    }

    public static boolean h(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i16, OutputStream outputStream) {
        if (bitmap == null) {
            m2.e("MicroMsg.BitmapUtil", "bitmap error %s", bitmap);
            return false;
        }
        boolean zCompress = bitmap.compress(compressFormat, i16, outputStream);
        if (!zCompress) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.BitmapUtil", "compress error %s", c4.b(true));
        }
        return zCompress;
    }

    public static String h0(Context context, Uri uri) {
        if (context == null) {
            m2.e("MicroMsg.BitmapUtil", "getFilePath context == null", null);
            return null;
        }
        Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            m2.e("MicroMsg.BitmapUtil", "getFilePath : fail, cursor is null", null);
            return null;
        }
        if (cursorQuery.getCount() <= 0 || !cursorQuery.moveToFirst()) {
            cursorQuery.close();
            m2.e("MicroMsg.BitmapUtil", "getFilePath : fail, cursor getCount is 0 or moveToFirst fail", null);
            return null;
        }
        int columnIndex = cursorQuery.getColumnIndex("_data");
        if (columnIndex == -1) {
            cursorQuery.close();
            m2.e("MicroMsg.BitmapUtil", "getFilePath : columnIdx is -1, column with columnName = _data does not exist", null);
            return null;
        }
        String string = cursorQuery.getString(columnIndex);
        cursorQuery.close();
        return string;
    }

    public static boolean i(com.tencent.mm.vfs.r6 r6Var, com.tencent.mm.vfs.r6 r6Var2, Bitmap.CompressFormat compressFormat) {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                MMBitmapFactory$Options mMBitmapFactory$Options = new MMBitmapFactory$Options();
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(com.tencent.mm.vfs.w6.I(r6Var2));
                try {
                    boolean zJ = j(r6Var, bufferedOutputStream2, mMBitmapFactory$Options, compressFormat);
                    x8.v1(bufferedOutputStream2);
                    return zJ;
                } catch (OutOfMemoryError e16) {
                    e = e16;
                    bufferedOutputStream = bufferedOutputStream2;
                    m2.n("MicroMsg.BitmapUtil", e, "[-] OOM when convert source image: %s", r6Var.o());
                    return false;
                } catch (Throwable th6) {
                    th = th6;
                    bufferedOutputStream = bufferedOutputStream2;
                    m2.n("MicroMsg.BitmapUtil", th, "[-] Fail to convert source image: %s", r6Var.o());
                    return false;
                }
            } catch (OutOfMemoryError e17) {
                e = e17;
            } catch (Throwable th7) {
                th = th7;
            }
        } finally {
            x8.v1(null);
        }
    }

    public static BitmapFactory.Options i0(InputStream inputStream, boolean z16) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (inputStream == null) {
            m2.e("MicroMsg.BitmapUtil", "getImageOptions decode stream is null!!", null);
            return options;
        }
        if (!z16) {
            if (!inputStream.markSupported()) {
                inputStream = inputStream instanceof FileInputStream ? new j1((FileInputStream) inputStream) : new BufferedInputStream(inputStream);
            }
            inputStream.mark(8388608);
        }
        try {
            try {
                Bitmap bitmapG = com.tencent.mm.graphics.e.g(inputStream, null, options);
                if (bitmapG != null) {
                    m2.j("MicroMsg.BitmapUtil", "getImageOptions bitmap recycle. %s", bitmapG);
                    bitmapG.recycle();
                }
                if (z16) {
                    try {
                        inputStream.close();
                    } catch (IOException e16) {
                        m2.n("MicroMsg.BitmapUtil", e16, "hy: stream close failed ", new Object[0]);
                    }
                } else {
                    m2.s("MicroMsg.BitmapUtil", "hy: not auto close. reset for invoker", null);
                    try {
                        inputStream.reset();
                    } catch (Exception e17) {
                        m2.n("MicroMsg.BitmapUtil", e17, "hy: stream reset failed", new Object[0]);
                    }
                }
            } catch (Throwable th6) {
                if (z16) {
                    try {
                        inputStream.close();
                    } catch (IOException e18) {
                        m2.n("MicroMsg.BitmapUtil", e18, "hy: stream close failed ", new Object[0]);
                    }
                } else {
                    m2.s("MicroMsg.BitmapUtil", "hy: not auto close. reset for invoker", null);
                    try {
                        inputStream.reset();
                    } catch (Exception e19) {
                        m2.n("MicroMsg.BitmapUtil", e19, "hy: stream reset failed", new Object[0]);
                    }
                }
                throw th6;
            }
        } catch (OutOfMemoryError e26) {
            m2.n("MicroMsg.BitmapUtil", e26, "Decode bitmap failed.", new Object[0]);
            if (z16) {
                try {
                    inputStream.close();
                } catch (IOException e27) {
                    m2.n("MicroMsg.BitmapUtil", e27, "hy: stream close failed ", new Object[0]);
                }
            } else {
                m2.s("MicroMsg.BitmapUtil", "hy: not auto close. reset for invoker", null);
                try {
                    inputStream.reset();
                } catch (Exception e28) {
                    m2.n("MicroMsg.BitmapUtil", e28, "hy: stream reset failed", new Object[0]);
                }
            }
        }
        return options;
    }

    public static boolean j(com.tencent.mm.vfs.r6 r6Var, OutputStream outputStream, BitmapFactory.Options options, Bitmap.CompressFormat compressFormat) {
        try {
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(r6Var.o(), options);
            if (bitmapD == null) {
                m2.e("MicroMsg.BitmapUtil", "[-] Fail to decode source image: %s", r6Var.o());
                return false;
            }
            int orientationInDegree = Exif.fromFile(r6Var.o()).getOrientationInDegree();
            if (orientationInDegree != 0 && orientationInDegree != 360) {
                bitmapD = s0(bitmapD, orientationInDegree);
            }
            try {
                bitmapD.compress(compressFormat, 95, outputStream);
                outputStream.flush();
                return true;
            } catch (OutOfMemoryError e16) {
                m2.n("MicroMsg.BitmapUtil", e16, "[-] OOM when convert source image: %s", r6Var.o());
                return false;
            } catch (Throwable th6) {
                m2.n("MicroMsg.BitmapUtil", th6, "[-] Fail to compress source image: %s", r6Var.o());
                return false;
            } finally {
                bitmapD.recycle();
            }
        } catch (OutOfMemoryError e17) {
            m2.n("MicroMsg.BitmapUtil", e17, "[-] OOM when decode source image: %s", r6Var.o());
            return false;
        } catch (Throwable th7) {
            m2.n("MicroMsg.BitmapUtil", th7, "[-] Fail to decode source image: %s", r6Var.o());
            return false;
        }
    }

    public static BitmapFactory.Options j0(String str) throws IOException {
        if (x8.K0(str)) {
            m2.e("MicroMsg.BitmapUtil", "getImageOptions invalid path", null);
            return null;
        }
        try {
            return i0(com.tencent.mm.vfs.w6.F(str), true);
        } catch (FileNotFoundException e16) {
            m2.n("MicroMsg.BitmapUtil", e16, "Decode bitmap failed.", new Object[0]);
            return new BitmapFactory.Options();
        }
    }

    public static Bitmap k(int i16, int i17, Bitmap.Config config, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapCreateBitmap;
        int i18;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmap", "(IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmap", "(IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        } catch (Throwable unused) {
            bitmapCreateBitmap = null;
            if (z16) {
                return null;
            }
            try {
                DisplayMetrics displayMetricsG0 = g0();
                int i19 = displayMetricsG0.widthPixels;
                if (i16 > i19 && i17 > (i18 = displayMetricsG0.heightPixels)) {
                    i17 = i18;
                    i16 = i19;
                }
                Bitmap.Config config2 = Bitmap.Config.RGB_565;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config2);
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i17));
                arrayList2.add(Integer.valueOf(i16));
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmap", "(IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmap", "(IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = bitmapCreateBitmap2;
            } catch (Throwable unused2) {
            }
        }
        D0(bitmapCreateBitmap);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapCreateBitmap;
    }

    public static void k0(String str, w wVar) {
        if (str.contains(vj0.b.m()) && !f182570a && Build.VERSION.SDK_INT >= 29) {
            y6.b(a3.f181960a, str, new v(wVar));
        } else {
            wVar.a(com.tencent.mm.vfs.w6.L(str, false));
        }
    }

    public static Bitmap l(Bitmap bitmap, int i16) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmapWithColor", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmapWithColor", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(i16, PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static long l0() {
        return Math.max(((Runtime.getRuntime().maxMemory() - Runtime.getRuntime().totalMemory()) + Runtime.getRuntime().freeMemory()) - f182571b, 0L);
    }

    public static Bitmap m(Bitmap bitmap, int i16, int i17) {
        if (bitmap == null) {
            return null;
        }
        Paint paint = new Paint();
        paint.setShader(new LinearGradient(0.0f, bitmap.getHeight(), bitmap.getWidth(), 0.0f, i16, i17, Shader.TileMode.CLAMP));
        paint.setStrokeWidth(bitmap.getWidth());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmapWithColor", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "createBitmapWithColor", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
        return bitmapCreateBitmap;
    }

    public static Point m0(String str) throws IOException {
        BitmapFactory.Options optionsJ0 = j0(str);
        if (optionsJ0 != null) {
            return new Point(optionsJ0.outWidth, optionsJ0.outHeight);
        }
        return null;
    }

    public static Bitmap n(Bitmap bitmap, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        System.currentTimeMillis();
        if (bitmap == null) {
            m2.s("MicroMsg.BitmapUtil", "sourceBitmap is null .", null);
            return null;
        }
        D0(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            m2.s("MicroMsg.BitmapUtil", "sourceBitmap width or height is 0.", null);
            return null;
        }
        System.currentTimeMillis();
        try {
            Bitmap bitmapK = k(width, height, Bitmap.Config.ARGB_8888, false);
            NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) a3.f181960a.getResources().getDrawable(i16);
            ninePatchDrawable.setBounds(0, 0, width, height);
            ninePatchDrawable.draw(new Canvas(bitmapK));
            System.currentTimeMillis();
            if (bitmapK == null) {
                m2.e("MicroMsg.BitmapUtil", "[createChattingImage] maskBitmap is null.", null);
                return null;
            }
            int width2 = bitmapK.getWidth();
            int height2 = bitmapK.getHeight();
            if (width2 <= 0 || height2 <= 0) {
                m2.s("MicroMsg.BitmapUtil", "maskBitmap width or height is 0.", null);
                return null;
            }
            if (height2 != height || width2 != width) {
                m2.e("MicroMsg.BitmapUtil", "maskHeiht maskWidth != height width.", null);
                return null;
            }
            int[] iArr = new int[width * height];
            int i17 = width2 * height2;
            int[] iArr2 = new int[i17];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            bitmapK.getPixels(iArr2, 0, width, 0, 0, width, height);
            System.currentTimeMillis();
            for (int i18 = 0; i18 < i17; i18++) {
                try {
                    int i19 = iArr2[i18];
                    if (i19 != -16777216) {
                        if (i19 == 0) {
                            iArr[i18] = 0;
                        } else if (i19 != -1) {
                            iArr[i18] = i19 & iArr[i18];
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.BitmapUtil", e16.toString(), null);
                }
            }
            System.currentTimeMillis();
            System.currentTimeMillis();
            bitmapK.setPixels(iArr, 0, width, 0, 0, width, height);
            System.currentTimeMillis();
            System.currentTimeMillis();
            D0(bitmapK);
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapK;
        } catch (Exception unused) {
            m2.e("MicroMsg.BitmapUtil", "[createChattingImage] create nine pathc bitmap faild.", null);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void n0(java.lang.String r5, com.tencent.mm.pointers.PInt r6, com.tencent.mm.pointers.PInt r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.BitmapUtil"
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            r3 = 1
            r2.inJustDecodeBounds = r3
            r3 = 0
            r4 = 0
            java.io.InputStream r5 = com.tencent.mm.vfs.w6.F(r5)     // Catch: java.lang.Throwable -> L26 java.io.FileNotFoundException -> L34
            android.graphics.Bitmap r4 = com.tencent.mm.graphics.e.g(r5, r4, r2)     // Catch: java.lang.Throwable -> L23 java.io.FileNotFoundException -> L35
            if (r5 == 0) goto L41
            r5.close()     // Catch: java.io.IOException -> L1c
            goto L41
        L1c:
            r5 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r5, r0, r3)
            goto L41
        L23:
            r6 = move-exception
            r4 = r5
            goto L27
        L26:
            r6 = move-exception
        L27:
            if (r4 == 0) goto L33
            r4.close()     // Catch: java.io.IOException -> L2d
            goto L33
        L2d:
            r5 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r5, r0, r7)
        L33:
            throw r6
        L34:
            r5 = r4
        L35:
            if (r5 == 0) goto L41
            r5.close()     // Catch: java.io.IOException -> L3b
            goto L41
        L3b:
            r5 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r5, r0, r3)
        L41:
            if (r4 == 0) goto L4f
            java.lang.String r5 = "getRent bitmap recycle %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r0)
            r4.recycle()
        L4f:
            int r5 = r2.outWidth
            r6.value = r5
            int r5 = r2.outHeight
            r7.value = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.n0(java.lang.String, com.tencent.mm.pointers.PInt, com.tencent.mm.pointers.PInt):void");
    }

    public static Bitmap o(int i16, int i17, int i18) {
        try {
            Bitmap bitmapK = k(i17, i18, Bitmap.Config.ARGB_8888, false);
            new Canvas(bitmapK).drawColor(i16);
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapK;
        } catch (Exception e16) {
            m2.n("MicroMsg.BitmapUtil", e16, "", new Object[0]);
            return null;
        }
    }

    public static Bitmap o0(Bitmap bitmap, boolean z16, float f16) {
        return p0(bitmap, z16, f16, false, null);
    }

    public static Bitmap p(Bitmap bitmap, int i16, int i17, int i18) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap == null || i16 < 0 || i17 < 0 || i18 < 0) {
            return null;
        }
        System.currentTimeMillis();
        Bitmap bitmapK = k(i17, i18, Bitmap.Config.ARGB_8888, false);
        WeakHashMap weakHashMap = t.f182494a;
        Canvas canvas = new Canvas(bitmapK);
        bitmap.getWidth();
        bitmap.getHeight();
        canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, i17, i18), new Paint());
        System.currentTimeMillis();
        return n(bitmapK, i16);
    }

    public static Bitmap p0(Bitmap bitmap, boolean z16, float f16, boolean z17, int[] iArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        float f17;
        if (bitmap == null || bitmap.isRecycled()) {
            m2.e("MicroMsg.BitmapUtil", "getRoundedCornerBitmap in bitmap is null", null);
            return null;
        }
        D0(bitmap);
        int[] iArr2 = iArr == null ? new int[]{bitmap.getWidth(), bitmap.getHeight()} : iArr;
        Bitmap bitmapK = k(iArr2[0], iArr2[1], Bitmap.Config.ARGB_8888, z17);
        if (bitmapK == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapK);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = new Rect(0, 0, bitmapK.getWidth(), bitmapK.getHeight());
        RectF rectF = new RectF(rect2);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-4144960);
        Path path = new Path();
        float f18 = f16 < 0.0f ? 0.0f : f16;
        float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
        float fMin2 = Math.min(f18, fMin);
        float fMin3 = Math.min(1.6f * fMin2, fMin);
        float f19 = fMin / 2.0f;
        float f26 = 27.000002f;
        if (f18 <= f19) {
            f17 = 35.999996f;
        } else {
            float f27 = 1.0f - ((fMin2 - f19) / f19);
            f26 = 27.000002f * f27;
            f17 = (1.0f - (0.6f * f27)) * 90.0f;
        }
        float f28 = (90.0f - f17) / 2.0f;
        double d16 = fMin2;
        float fTan = (float) (Math.tan((f28 / 2.0f) * 0.017453292f) * d16);
        float fSin = (float) (Math.sin((f17 / 2.0f) * 0.017453292f) * d16 * Math.sqrt(2.0d));
        double d17 = f26 * 0.017453292f;
        float fCos = (float) (fTan * Math.cos(d17));
        float fTan2 = (float) (fCos * Math.tan(d17));
        float f29 = (((fMin3 - fSin) - fCos) - fTan2) / 3.0f;
        float f36 = 90.0f - (f28 * 2.0f);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f37 = fWidth / 2.0f;
        float f38 = fWidth - fMin3;
        path.moveTo(Math.max(f37, f38), 0.0f);
        float f39 = fMin3 - (f29 * 2.0f);
        float f46 = fWidth - f39;
        float f47 = f39 - f29;
        float f48 = fWidth - f47;
        float f49 = f47 - fCos;
        path.cubicTo(f46, 0.0f, f48, 0.0f, fWidth - f49, fTan2);
        float f56 = fMin2 * 2.0f;
        float f57 = fWidth - f56;
        path.arcTo(new RectF(f57, 0.0f, fWidth, f56), f28 + 270.0f, f36, false);
        float f58 = fHeight / 2.0f;
        path.cubicTo(fWidth, f47, fWidth, f39, fWidth, Math.min(f58, fMin3));
        float f59 = fHeight - fMin3;
        path.lineTo(fWidth, Math.max(f58, f59));
        float f66 = fHeight - f39;
        float f67 = fHeight - f47;
        path.cubicTo(fWidth, f66, fWidth, f67, fWidth - fTan2, fHeight - f49);
        float f68 = fHeight - f56;
        path.arcTo(new RectF(f57, f68, fWidth, fHeight), f28 + 0.0f, f36, false);
        path.cubicTo(f48, fHeight, f46, fHeight, Math.max(f37, f38), fHeight);
        path.lineTo(Math.min(f37, fMin3), fHeight);
        path.cubicTo(f39, fHeight, f47, fHeight, f49, fHeight - fTan2);
        path.arcTo(new RectF(0.0f, f68, f56, fHeight), f28 + 90.0f, f36, false);
        path.cubicTo(0.0f, f67, 0.0f, f66, 0.0f, Math.max(f58, f59));
        path.lineTo(0.0f, Math.min(f58, fMin3));
        path.cubicTo(0.0f, f39, 0.0f, f47, fTan2, f49);
        path.arcTo(new RectF(0.0f, 0.0f, f56, f56), f28 + 180.0f, f36, false);
        path.cubicTo(f47, 0.0f, f39, 0.0f, Math.min(f37, fMin3), 0.0f);
        path.lineTo(Math.max(f37, f38), 0.0f);
        path.close();
        canvas.drawPath(path, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        if (z16) {
            m2.j("MicroMsg.BitmapUtil", "getRoundedCornerBitmap bitmap recycle %s", bitmap);
            bitmap.recycle();
        }
        D0(bitmapK);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapK;
    }

    public static Bitmap q(String str, int i16, int i17, boolean z16, boolean z17) {
        return r(str, i16, i17, z16, z17, 0);
    }

    public static Bitmap q0(Bitmap bitmap, boolean z16, float[] fArr, boolean z17) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap == null || bitmap.isRecycled()) {
            m2.e("MicroMsg.BitmapUtil", "getRoundedCornerBitmap in bitmap is null", null);
            return null;
        }
        if (fArr == null || fArr.length != 4) {
            m2.e("MicroMsg.BitmapUtil", "getRoundedCornerBitmap roundPxArray invalid", null);
            return null;
        }
        D0(bitmap);
        Bitmap bitmapK = k(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888, z17);
        if (bitmapK == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapK);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-4144960);
        float f16 = fArr[0];
        float f17 = fArr[1];
        float f18 = fArr[2];
        float f19 = fArr[3];
        Path path = new Path();
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f19 < 0.0f) {
            f19 = 0.0f;
        }
        if (f18 < 0.0f) {
            f18 = 0.0f;
        }
        path.moveTo(rectF.left + f16, rectF.top);
        path.lineTo(rectF.right - f17, rectF.top);
        float f26 = rectF.right;
        float f27 = rectF.top;
        path.quadTo(f26, f27, f26, f17 + f27);
        path.lineTo(rectF.right, rectF.bottom - f18);
        float f28 = rectF.right;
        float f29 = rectF.bottom;
        path.quadTo(f28, f29, f28 - f18, f29);
        path.lineTo(rectF.left + f19, rectF.bottom);
        float f36 = rectF.left;
        float f37 = rectF.bottom;
        path.quadTo(f36, f37, f36, f37 - f19);
        path.lineTo(rectF.left, rectF.top + f16);
        float f38 = rectF.left;
        float f39 = rectF.top;
        path.quadTo(f38, f39, f16 + f38, f39);
        path.close();
        canvas.drawPath(path, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (z16) {
            m2.j("MicroMsg.BitmapUtil", "getRoundedCornerBitmap bitmap recycle %s", bitmap);
            bitmap.recycle();
        }
        D0(bitmapK);
        WeakHashMap weakHashMap = t.f182494a;
        return bitmapK;
    }

    public static Bitmap r(String str, int i16, int i17, boolean z16, boolean z17, int i18) throws Throwable {
        Bitmap bitmapO = O(str, i16, i17, z17);
        if (bitmapO == null) {
            return null;
        }
        Bitmap bitmapM = M(bitmapO, str, i18);
        return z16 ? x0(bitmapM, Exif.fromFile(str)) : bitmapM;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean r0() {
        /*
            java.lang.Boolean r0 = com.tencent.mm.sdk.platformtools.x.f182573d
            java.lang.String r1 = "MicroMsg.BitmapUtil"
            r2 = 0
            java.lang.String r3 = ""
            r4 = 0
            r5 = 1
            if (r0 != 0) goto L38
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.tencent.mm.sdk.platformtools.x.f182573d = r0
            java.lang.String r0 = vn.w0.m()
            java.lang.String r0 = r0.toLowerCase()
            qy1.d r6 = qy1.d.g()
            java.lang.String r7 = "clicfg_new_widecolor_mode_disable_device"
            java.lang.String r6 = r6.j(r7, r3, r4, r5)
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r7 != 0) goto L38
            boolean r0 = r6.contains(r0)
            if (r0 == 0) goto L38
            java.lang.String r0 = "isWideColorModeDisableDevice ture!!!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.tencent.mm.sdk.platformtools.x.f182573d = r0
            r0 = r5
            goto L3e
        L38:
            java.lang.Boolean r0 = com.tencent.mm.sdk.platformtools.x.f182573d
            boolean r0 = r0.booleanValue()
        L3e:
            if (r0 != 0) goto Lc4
            java.lang.Boolean r0 = com.tencent.mm.sdk.platformtools.x.f182574e
            if (r0 != 0) goto Lb9
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.tencent.mm.sdk.platformtools.x.f182574e = r0
            qy1.d r0 = qy1.d.g()     // Catch: java.lang.Exception -> L5d
            java.lang.String r6 = "clicfg_new_widecolor_mode_brand_api"
            java.lang.String r2 = r0.j(r6, r3, r4, r4)     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = "wideColorModeDisableBrandAPI: %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L5d
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)     // Catch: java.lang.Exception -> L5d
            goto L66
        L5d:
            r0 = move-exception
            java.lang.String r3 = "wideColorModeDisableBrandAPI"
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r3, r6)
        L66:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r0 != 0) goto Lb9
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r3 = ","
            java.lang.String[] r2 = r2.split(r3)
            int r3 = r2.length
            r6 = r4
        L7a:
            if (r6 >= r3) goto Lb9
            r7 = r2[r6]
            boolean r8 = r7.contains(r0)
            if (r8 == 0) goto Lb6
            java.lang.String r8 = "disable widecolor brandAPI: %s"
            java.lang.Object[] r9 = new java.lang.Object[]{r7}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r9)
            java.lang.String r8 = "&"
            java.lang.String[] r7 = r7.split(r8)
            int r8 = r7.length
            r9 = 2
            if (r8 < r9) goto Lb6
            r8 = r7[r5]
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r8 != 0) goto Lb6
            r7 = r7[r5]     // Catch: java.lang.NumberFormatException -> Lae
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> Lae
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NumberFormatException -> Lae
            if (r8 < r7) goto Lb6
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.NumberFormatException -> Lae
            com.tencent.mm.sdk.platformtools.x.f182574e = r7     // Catch: java.lang.NumberFormatException -> Lae
            goto Lb6
        Lae:
            r7 = move-exception
            java.lang.String r8 = "parse widecolor api error!"
            java.lang.Object[] r9 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r7, r8, r9)
        Lb6:
            int r6 = r6 + 1
            goto L7a
        Lb9:
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            java.lang.Boolean r0 = com.tencent.mm.sdk.platformtools.x.f182574e
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc4
            r4 = r5
        Lc4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.r0():boolean");
    }

    public static boolean s(String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2) {
        return x(false, str, i16, i17, compressFormat, i18, str2, false, new PInt(), new PInt(), false, null, 0);
    }

    public static Bitmap s0(Bitmap bitmap, float f16) {
        Bitmap bitmapCreateBitmap;
        Throwable th6;
        if (bitmap == null || f16 % 360.0f == 0.0f) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.setRotate(f16, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Boolean.TRUE);
            aVar.c(matrix);
            aVar.c(Integer.valueOf(height));
            aVar.c(Integer.valueOf(width));
            aVar.c(0);
            aVar.c(0);
            aVar.c(bitmap);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/sdk/platformtools/BitmapUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        } catch (Throwable th7) {
            bitmapCreateBitmap = bitmap;
            th6 = th7;
        }
        try {
            D0(bitmapCreateBitmap);
            if (bitmap != bitmapCreateBitmap) {
                m2.j("MicroMsg.BitmapUtil", "rotate bitmap recycle ajsdfasdf adsf. %s", bitmap);
                bitmap.recycle();
            }
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapCreateBitmap;
        } catch (Throwable th8) {
            th6 = th8;
            boolean z16 = x8.f182599a;
            c4.c(th6);
            return bitmapCreateBitmap;
        }
    }

    public static boolean t(String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2, String str3) {
        return x(false, str, i16, i17, compressFormat, i18, str2 + str3, false, new PInt(), new PInt(), false, null, 0);
    }

    public static Bitmap t0(Bitmap bitmap, float f16, boolean z16) {
        Bitmap bitmapCreateBitmap;
        Throwable th6;
        if (bitmap == null || f16 % 360.0f == 0.0f) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.setRotate(f16, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Boolean.TRUE);
            aVar.c(matrix);
            aVar.c(Integer.valueOf(height));
            aVar.c(Integer.valueOf(width));
            aVar.c(0);
            aVar.c(0);
            aVar.c(bitmap);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/sdk/platformtools/BitmapUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;FZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Landroid/graphics/Bitmap;FZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        } catch (Throwable th7) {
            bitmapCreateBitmap = bitmap;
            th6 = th7;
        }
        try {
            D0(bitmapCreateBitmap);
            if (z16 && bitmap != bitmapCreateBitmap) {
                m2.j("MicroMsg.BitmapUtil", "rotate bitmap recycle ajsdfasdf adsf. %s", bitmap);
                bitmap.recycle();
            }
            WeakHashMap weakHashMap = t.f182494a;
            return bitmapCreateBitmap;
        } catch (Throwable th8) {
            th6 = th8;
            boolean z17 = x8.f182599a;
            c4.c(th6);
            return bitmapCreateBitmap;
        }
    }

    public static boolean u(String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2, boolean z16) {
        return x(false, str, i16, i17, compressFormat, i18, str2, z16, new PInt(), new PInt(), false, null, 0);
    }

    public static boolean u0(String str, int i16, Bitmap.CompressFormat compressFormat, int i17, String str2) {
        Bitmap bitmapD0 = d0(str);
        if (bitmapD0 == null) {
            m2.e("MicroMsg.BitmapUtil", "rotate: create bitmap fialed", null);
            return false;
        }
        float width = bitmapD0.getWidth();
        float height = bitmapD0.getHeight();
        Matrix matrix = new Matrix();
        matrix.setRotate(i16, width / 2.0f, height / 2.0f);
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf((int) height));
        aVar.c(Integer.valueOf((int) width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmapD0);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/sdk/platformtools/BitmapUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Ljava/lang/String;ILandroid/graphics/Bitmap$CompressFormat;ILjava/lang/String;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "(Ljava/lang/String;ILandroid/graphics/Bitmap$CompressFormat;ILjava/lang/String;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        if (bitmapD0 != bitmapCreateBitmap) {
            m2.j("MicroMsg.BitmapUtil", "rotate bitmap recycle adjfjads fadsj fsadjf dsa. %s", bitmapD0.toString());
            bitmapD0.recycle();
        }
        try {
            z0(bitmapCreateBitmap, i17, compressFormat, str2, true);
            return true;
        } catch (IOException e16) {
            m2.n("MicroMsg.BitmapUtil", e16, "create %s from orig failed: " + str2, new Object[0]);
            return false;
        }
    }

    public static boolean v(String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2, boolean z16, PInt pInt, PInt pInt2, boolean z17, int i19) {
        return x(false, str, i16, i17, compressFormat, i18, str2, z16, pInt, pInt2, z17, null, i19);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap v0(android.graphics.Bitmap r20, float r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.v0(android.graphics.Bitmap, float, float, float):android.graphics.Bitmap");
    }

    public static boolean w(String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2, boolean z16, PInt pInt, PInt pInt2, boolean z17, boolean z18, int i19) throws Throwable {
        Exif exifFromFile;
        int orientationInDegree;
        Bitmap bitmapO;
        if (x8.K0(str)) {
            m2.s("MicroMsg.BitmapUtil", "file path is null.", null);
            return false;
        }
        if (!com.tencent.mm.vfs.w6.k(str)) {
            m2.s("MicroMsg.BitmapUtil", "file did not exists.", null);
            return false;
        }
        if (z16) {
            exifFromFile = Exif.fromFile(str);
            orientationInDegree = exifFromFile.getOrientationInDegree();
        } else {
            exifFromFile = null;
            orientationInDegree = 0;
        }
        if (orientationInDegree == 90 || orientationInDegree == 270) {
            bitmapO = O(str, i17, i16, z17);
            if (z16 && exifFromFile != null) {
                bitmapO = x0(bitmapO, exifFromFile);
            }
        } else {
            bitmapO = O(str, i16, i17, z17);
            if (z16 && exifFromFile != null) {
                bitmapO = x0(bitmapO, exifFromFile);
            }
        }
        if (bitmapO == null) {
            return false;
        }
        Bitmap bitmapM = M(bitmapO, str, i19);
        try {
            pInt.value = bitmapM.getWidth();
            pInt2.value = bitmapM.getHeight();
            z0(bitmapM, i18, compressFormat, str2, true);
            return true;
        } catch (IOException unused) {
            m2.e("MicroMsg.BitmapUtil", "create thumbnail from orig failed: " + str2, null);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap w0(android.graphics.Bitmap r20, float r21, float r22, float r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.w0(android.graphics.Bitmap, float, float, float, boolean):android.graphics.Bitmap");
    }

    public static boolean x(boolean z16, String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2, boolean z17, PInt pInt, PInt pInt2, boolean z18, rj.c cVar, int i19) {
        try {
            Bitmap bitmapO = O(str, i16, i17, z18);
            if (bitmapO == null) {
                return false;
            }
            if (z17) {
                bitmapO = x0(bitmapO, Exif.fromFile(str));
            }
            pInt.value = bitmapO.getWidth();
            pInt2.value = bitmapO.getHeight();
            Bitmap bitmapM = M(bitmapO, str, i19);
            if (!z16) {
                z0(bitmapM, i18, compressFormat, str2, true);
                return true;
            }
            int iCompressByQualityOptim = (bitmapM == null || bitmapM.isRecycled()) ? -1 : MMJpegOptim.compressByQualityOptim(bitmapM, i18, false, rj.w.a(str2, false));
            m2.j("MicroMsg.BitmapUtil", "dkimgopt compressByQualityOptim ret:%d  [%d,%d,%d] path:%s", Integer.valueOf(iCompressByQualityOptim), Integer.valueOf(i18), Integer.valueOf(bitmapM.getWidth()), Integer.valueOf(bitmapM.getHeight()), str2);
            return iCompressByQualityOptim == 1;
        } catch (Throwable unused) {
            m2.e("MicroMsg.BitmapUtil", "create thumbnail from orig failed: " + str2, null);
            return false;
        }
    }

    public static Bitmap x0(Bitmap bitmap, Exif exif) {
        Bitmap bitmapCreateBitmap;
        Throwable th6;
        int orientationInDegree = exif.getOrientationInDegree();
        if (bitmap == null || orientationInDegree % v2helper.VOIP_ENC_HEIGHT_LV1 == 0) {
            return bitmap;
        }
        boolean zIsFlipHorizontal = exif.isFlipHorizontal();
        boolean zIsFlipVertical = exif.isFlipVertical();
        Matrix matrix = new Matrix();
        matrix.reset();
        if (zIsFlipHorizontal) {
            orientationInDegree += NetError.ERR_TLS13_DOWNGRADE_DETECTED;
        }
        matrix.setRotate(orientationInDegree, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        if (zIsFlipVertical || zIsFlipHorizontal) {
            matrix.postScale(-1.0f, 1.0f);
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Boolean.TRUE);
            aVar.c(matrix);
            aVar.c(Integer.valueOf(height));
            aVar.c(Integer.valueOf(width));
            aVar.c(0);
            aVar.c(0);
            aVar.c(bitmap);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "rotateByExif", "(Landroid/graphics/Bitmap;Lcom/tencent/mm/compatible/util/Exif;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "rotateByExif", "(Landroid/graphics/Bitmap;Lcom/tencent/mm/compatible/util/Exif;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            try {
                D0(bitmapCreateBitmap);
                if (bitmap != bitmapCreateBitmap) {
                    m2.j("MicroMsg.BitmapUtil", "rotate bitmap recycle ajsdfasdf adsf. %s", bitmap);
                    bitmap.recycle();
                }
                WeakHashMap weakHashMap = t.f182494a;
                return bitmapCreateBitmap;
            } catch (Throwable th7) {
                th6 = th7;
                boolean z16 = x8.f182599a;
                c4.c(th6);
                return bitmapCreateBitmap;
            }
        } catch (Throwable th8) {
            bitmapCreateBitmap = bitmap;
            th6 = th8;
        }
    }

    public static int y(boolean z16, String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2, rj.c cVar, int i19) throws Throwable {
        Bitmap bitmapO = O(str, i16, i17, false);
        int iCompressByQualityOptim = -1;
        if (bitmapO == null) {
            return -1;
        }
        Bitmap bitmapM = M(x0(bitmapO, Exif.fromFile(str)), str, i19);
        try {
            if (!z16) {
                z0(bitmapM, i18, compressFormat, str2, true);
                return 1;
            }
            if (bitmapM != null && !bitmapM.isRecycled()) {
                iCompressByQualityOptim = MMJpegOptim.compressByQualityOptim(bitmapM, i18, false, rj.w.a(str2, false));
            }
            m2.j("MicroMsg.BitmapUtil", "dkimgopt compressByQualityOptim ret:%d  [%d,%d,%d] path:%s", Integer.valueOf(iCompressByQualityOptim), Integer.valueOf(i18), Integer.valueOf(bitmapM.getWidth()), Integer.valueOf(bitmapM.getHeight()), str2);
            return iCompressByQualityOptim;
        } catch (IOException unused) {
            m2.e("MicroMsg.BitmapUtil", "create thumbnail from orig failed: " + str2, null);
            return -2;
        }
    }

    public static Bitmap y0(String str, BitmapFactory.Options options) {
        try {
            return F(str, options);
        } catch (OutOfMemoryError unused) {
            options.inSampleSize *= 2;
            return y0(str, options);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap z(java.lang.String r10, int r11, int r12) throws java.io.IOException {
        /*
            fo.d r8 = new fo.d
            r8.<init>()
            r9 = 0
            r8.setDataSource(r10)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            long r0 = (long) r12     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            je0.a r10 = new je0.a     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            r10.<init>()     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            java.lang.ThreadLocal r12 = je0.c.f279565a     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            java.lang.Long r12 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            r10.c(r12)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            java.lang.Object[] r1 = r10.b()     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            java.lang.String r2 = "com/tencent/mm/sdk/platformtools/BitmapUtil"
            java.lang.String r3 = "createVideoThumbnail"
            java.lang.String r4 = "(Ljava/lang/String;II)Landroid/graphics/Bitmap;"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "getFrameAtTime"
            java.lang.String r7 = "(J)Landroid/graphics/Bitmap;"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            java.lang.ThreadLocal r12 = je0.c.f279565a     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            r12.set(r10)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            r12 = 0
            java.lang.Object r10 = r10.a(r12)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            java.lang.Long r10 = (java.lang.Long) r10     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            long r0 = r10.longValue()     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            je0.c.a()     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            android.graphics.Bitmap r10 = r8.getFrameAtTime(r0)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            java.lang.String r2 = "com/tencent/mm/sdk/platformtools/BitmapUtil"
            java.lang.String r3 = "createVideoThumbnail"
            java.lang.String r4 = "(Ljava/lang/String;II)Landroid/graphics/Bitmap;"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "getFrameAtTime"
            java.lang.String r7 = "(J)Landroid/graphics/Bitmap;"
            r0 = r8
            r1 = r10
            ie0.a.e(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L58 java.lang.Throwable -> L5d
            r8.release()     // Catch: java.lang.Throwable -> L61
            goto L61
        L58:
            r10 = move-exception
            r8.release()     // Catch: java.lang.Throwable -> L5c
        L5c:
            throw r10
        L5d:
            r8.release()     // Catch: java.lang.Throwable -> L60
        L60:
            r10 = r9
        L61:
            if (r10 != 0) goto L64
            return r9
        L64:
            r12 = 1
            if (r11 != r12) goto L93
            int r11 = r10.getWidth()
            int r0 = r10.getHeight()
            int r1 = java.lang.Math.max(r11, r0)
            r2 = 512(0x200, float:7.17E-43)
            if (r1 <= r2) goto L90
            r2 = 1140850688(0x44000000, float:512.0)
            float r1 = (float) r1
            float r2 = r2 / r1
            float r11 = (float) r11
            float r11 = r11 * r2
            int r11 = java.lang.Math.round(r11)
            float r0 = (float) r0
            float r2 = r2 * r0
            int r0 = java.lang.Math.round(r2)
            if (r11 <= 0) goto L91
            if (r0 <= 0) goto L91
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createScaledBitmap(r10, r11, r0, r12)
            goto L91
        L90:
            r9 = r10
        L91:
            r10 = r9
            goto L9d
        L93:
            r12 = 3
            if (r11 != r12) goto L9d
            r11 = 2
            r12 = 96
            android.graphics.Bitmap r10 = android.media.ThumbnailUtils.extractThumbnail(r10, r12, r12, r11)
        L9d:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x.z(java.lang.String, int, int):android.graphics.Bitmap");
    }

    public static boolean z0(Bitmap bitmap, int i16, Bitmap.CompressFormat compressFormat, String str, boolean z16) throws IOException {
        if (x8.K0(str)) {
            throw new IOException("saveBitmapToImage pathName null or nil");
        }
        OutputStream outputStream = null;
        m2.j("MicroMsg.BitmapUtil", "saving to " + str, null);
        com.tencent.mm.vfs.w6.v(com.tencent.mm.vfs.w6.s(str));
        try {
            try {
                if (!(str.contains(vj0.b.m()) && !f182570a && Build.VERSION.SDK_INT >= 29)) {
                    OutputStream outputStreamL = com.tencent.mm.vfs.w6.L(str, false);
                    boolean zA0 = A0(bitmap, i16, compressFormat, outputStreamL, z16);
                    if (z16) {
                        m2.j("MicroMsg.BitmapUtil", "bitmap recycle %s", bitmap.toString());
                        bitmap.recycle();
                    }
                    if (outputStreamL != null) {
                        try {
                            outputStreamL.close();
                        } catch (IOException unused) {
                        }
                    }
                    return zA0;
                }
                e7[] e7VarArr = new e7[1];
                y6.b(a3.f181960a, str, new u(e7VarArr));
                e7 e7Var = e7VarArr[0];
                if (e7Var == null) {
                    if (z16) {
                        m2.j("MicroMsg.BitmapUtil", "bitmap recycle %s", bitmap.toString());
                        bitmap.recycle();
                    }
                    return false;
                }
                OutputStream outputStreamB = e7Var.b();
                boolean zA02 = A0(bitmap, i16, compressFormat, outputStreamB, z16);
                e7VarArr[0].c();
                if (z16) {
                    m2.j("MicroMsg.BitmapUtil", "bitmap recycle %s", bitmap.toString());
                    bitmap.recycle();
                }
                if (outputStreamB != null) {
                    try {
                        outputStreamB.close();
                    } catch (IOException unused2) {
                    }
                }
                return zA02;
            } catch (Exception e16) {
                m2.n("MicroMsg.BitmapUtil", e16, "saveBitmapToImage failed: %s", str);
                throw new IOException(e16);
            }
        } catch (Throwable th6) {
            if (z16) {
                m2.j("MicroMsg.BitmapUtil", "bitmap recycle %s", bitmap.toString());
                bitmap.recycle();
            }
            if (0 != 0) {
                try {
                    outputStream.close();
                } catch (IOException unused3) {
                }
            }
            throw th6;
        }
    }
}
