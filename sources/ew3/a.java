package ew3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import bv4.n0;
import c70.h3;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.memory.o;
import com.tencent.mm.memory.r;
import com.tencent.mm.plugin.performance.watchdogs.b0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import iw1.c0;
import iw1.e0;
import oy1.e;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a */
    public static final boolean f224402a = ((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_color_space_fix, true);

    public static void a(BitmapFactory.Options options, BitmapFactory.Options options2) {
        SnsMethodCalculate.markStartTimeMs("checkSupportWideColor", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
        if (Build.VERSION.SDK_INT > 26 && f224402a && options2 != null && (options2.outColorSpace == ColorSpace.get(ColorSpace.Named.DCI_P3) || options2.outColorSpace == ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        SnsMethodCalculate.markEndTimeMs("checkSupportWideColor", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
    }

    public static Bitmap b(String str, BitmapFactory.Options options, float f16) {
        Bitmap bitmapO0;
        SnsMethodCalculate.markStartTimeMs("decode", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
        System.currentTimeMillis();
        Bitmap bitmapB = o.c().b(str, options);
        if (f16 == 0.0f) {
            System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("decode", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            return bitmapB;
        }
        if (bitmapB != null) {
            bitmapO0 = x.o0(bitmapB, true, f16 * bitmapB.getWidth());
            System.currentTimeMillis();
        } else {
            bitmapO0 = null;
        }
        SnsMethodCalculate.markEndTimeMs("decode", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
        return bitmapO0;
    }

    public static r c(String str, BitmapFactory.Options options) {
        SnsMethodCalculate.markStartTimeMs("decodeWithRotateByExif", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
        a(options, options);
        System.currentTimeMillis();
        try {
            Bitmap bitmapB = o.c().b(str, options);
            if (bitmapB != null) {
                bitmapB = x0.j(str, bitmapB);
            }
            System.currentTimeMillis();
            r rVarC = r.c(bitmapB);
            SnsMethodCalculate.markEndTimeMs("decodeWithRotateByExif", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            return rVarC;
        } catch (OutOfMemoryError e16) {
            ((c2) ((h3) n0.c(h3.class))).getClass();
            m2.e("MicroMsg.SnsBitmapUtil", "%s", b0.A.g());
            m2.e("MicroMsg.SnsBitmapUtil", "OutOfMemoryError e " + e16.getMessage(), null);
            SnsMethodCalculate.markEndTimeMs("decodeWithRotateByExif", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            return null;
        }
    }

    public static Bitmap d(String str, BitmapFactory.Options options, BitmapFactory.Options options2) {
        SnsMethodCalculate.markStartTimeMs("decodeWithRotateByExifReturnBitmap", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
        a(options, options2);
        System.currentTimeMillis();
        try {
            Bitmap bitmapB = o.c().b(str, options);
            if (bitmapB != null) {
                bitmapB = x0.j(str, bitmapB);
            }
            System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("decodeWithRotateByExifReturnBitmap", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            return bitmapB;
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsBitmapUtil", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("decodeWithRotateByExifReturnBitmap", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            return null;
        } catch (OutOfMemoryError e17) {
            ((c2) ((h3) n0.c(h3.class))).getClass();
            m2.e("MicroMsg.SnsBitmapUtil", "%s", b0.A.g());
            m2.e("MicroMsg.SnsBitmapUtil", "OutOfMemoryError e " + e17.getMessage(), null);
            SnsMethodCalculate.markEndTimeMs("decodeWithRotateByExifReturnBitmap", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
            return null;
        }
    }

    public static Bitmap e(String str, Rect rect, BitmapFactory.Options options) {
        SnsMethodCalculate.markStartTimeMs("regionDecodeWithRotateByExif", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
        System.currentTimeMillis();
        Bitmap bitmapE = o.c().e(str, rect, options);
        if (bitmapE != null) {
            bitmapE = x0.j(str, bitmapE);
        }
        System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("regionDecodeWithRotateByExif", "com.tencent.mm.plugin.sns.bitmap.SnsBitmapUtil");
        return bitmapE;
    }
}
