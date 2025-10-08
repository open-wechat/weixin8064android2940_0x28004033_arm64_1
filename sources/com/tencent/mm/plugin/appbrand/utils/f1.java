package com.tencent.mm.plugin.appbrand.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import com.tencent.mm.appbrand.commonjni.BitmapUtilsJni;
import com.tencent.mm.appbrand.commonjni.CheckBitmapIsBlankResultDetails;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public static final f1 f85197a = new f1();

    public static final boolean a(Bitmap _bitmap, float f16, CheckBitmapIsBlankResultDetails checkBitmapIsBlankResultDetails) {
        Bitmap bitmapB0 = _bitmap;
        kotlin.jvm.internal.o.g(_bitmap, "_bitmap");
        int[] iArr = {_bitmap.getWidth(), _bitmap.getHeight()};
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (_bitmap.isRecycled()) {
                throw new IllegalArgumentException("cannot use a recycled source");
            }
            int iMin = Math.min(_bitmap.getWidth(), _bitmap.getHeight());
            if (iMin <= 0) {
                throw new IllegalArgumentException("width and height must be > 0");
            }
            if (iMin > 300) {
                float f17 = 300.0f / iMin;
                bitmapB0 = com.tencent.mm.sdk.platformtools.x.B0(_bitmap, f17, f17, true);
            }
            int iNativeCheckBitmapIsBlank = BitmapUtilsJni.nativeCheckBitmapIsBlank(bitmapB0, f16, checkBitmapIsBlankResultDetails);
            if (iNativeCheckBitmapIsBlank == 1) {
                return true;
            }
            if (iNativeCheckBitmapIsBlank == 2) {
                return false;
            }
            throw new IOException("BitmapUtilsJni check failed:" + iNativeCheckBitmapIsBlank);
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.BitmapUtils", "checkBitmapIsBlank bitmap[" + iArr[0] + 'x' + iArr[1] + "], cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
        }
    }

    public final boolean b(BitmapFactory.Options options) {
        String str;
        if (options == null || (str = options.outMimeType) == null) {
            return false;
        }
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.o.f(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        return wk5.n0.I(lowerCase, "wxam", 0, false, 6, null) >= 0;
    }

    public boolean c(String str) throws Throwable {
        Throwable th6;
        InputStream inputStreamF;
        InputStream inputStream = null;
        try {
            kotlin.jvm.internal.o.d(str);
            inputStreamF = w6.F(str);
        } catch (Exception unused) {
        } catch (Throwable th7) {
            th6 = th7;
            inputStreamF = null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.g(inputStreamF, null, options);
            boolean zB = b(options);
            if (inputStreamF == null) {
                return zB;
            }
            try {
                inputStreamF.close();
                return zB;
            } catch (IOException unused2) {
                return zB;
            }
        } catch (Exception unused3) {
            inputStream = inputStreamF;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused4) {
                }
            }
            return false;
        } catch (Throwable th8) {
            th6 = th8;
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused5) {
                }
            }
            throw th6;
        }
    }
}
