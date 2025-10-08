package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.R;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public abstract class k9 {
    public static boolean a(Context context, j9 j9Var, int i16, boolean z16) {
        String strO;
        String strO2;
        if (context == null || j9Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "add fail, invalid argument", null);
            return false;
        }
        String[] strArr = j9Var.f74064b;
        if (strArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "no such user", null);
            return false;
        }
        Bitmap bitmapD = d(strArr);
        if (bitmapD == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "bitmap do not exist, delay get.", null);
            return true;
        }
        Intent intentC = c(context, j9Var, i16, e(context, bitmapD, i16), true);
        if (intentC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "add fail, intent is null", null);
            return false;
        }
        if (((Intent) intentC.getParcelableExtra("android.intent.extra.shortcut.INTENT")) != null) {
            m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
            StringBuilder sb6 = new StringBuilder();
            String str = j9Var.f74066d;
            sb6.append(str);
            sb6.append(i16);
            String string = sb6.toString();
            String strG = vn.w0.g(true);
            ((l90.e) hVar).getClass();
            String strH = qi1.c.h(string, strG);
            if (strH != null) {
                m90.h hVar2 = (m90.h) bv4.n0.c(m90.h.class);
                byte[] bytes = strH.getBytes();
                ((l90.e) hVar2).getClass();
                strO2 = qi1.c.o(bytes);
            } else {
                strO2 = null;
            }
            m90.h hVar3 = (m90.h) bv4.n0.c(m90.h.class);
            String strC = vn.w0.c();
            ((l90.e) hVar3).getClass();
            String strH2 = qi1.c.h(str + i16, strC);
            if (strH != null) {
                m90.h hVar4 = (m90.h) bv4.n0.c(m90.h.class);
                byte[] bytes2 = strH2.getBytes();
                ((l90.e) hVar4).getClass();
                strO = qi1.c.o(bytes2);
            } else {
                strO = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "appId: %s, shortcutId: %s", str, strO2);
        } else {
            strO = null;
            strO2 = null;
        }
        try {
            ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
            qi1.c.a(context, intentC, strO, strO2, z16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "add shortcut %s", j9Var.f74067e);
            return true;
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandShortcutManager", e16.toString(), null);
            return false;
        }
    }

    public static void b(Context context, Bitmap bitmap, String str) {
        RectF rectF;
        if (context == null || bitmap == null || bitmap.isRecycled() || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float fG = is4.a.g(context);
        float f16 = fG * 4.0f;
        float f17 = fG * 2.0f;
        Paint paint = new Paint();
        paint.setTextSize(fG * 6.0f);
        paint.setFakeBoldText(true);
        paint.setAntiAlias(true);
        float fMeasureText = paint.measureText(str);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f18 = fontMetrics.bottom - fontMetrics.top;
        paint.setColor(Color.parseColor("#459AE9"));
        Canvas canvas = new Canvas(bitmap);
        if (Build.VERSION.SDK_INT < 26) {
            float f19 = width;
            float f26 = height;
            rectF = new RectF((f19 - fMeasureText) - (f16 * 2.0f), (f26 - f18) - (2.0f * f17), f19, f26);
        } else {
            float f27 = height;
            rectF = new RectF(0.0f, (f27 - f18) - (f17 * 2.0f), fMeasureText + (2.0f * f16), f27);
        }
        canvas.drawRoundRect(rectF, 4.0f, 4.0f, paint);
        paint.setColor(-1);
        canvas.drawText(str, rectF.left + f16, (rectF.top + f17) - fontMetrics.ascent, paint);
    }

    public static Intent c(Context context, j9 j9Var, int i16, Bitmap bitmap, boolean z16) throws NoSuchAlgorithmException {
        String str;
        if (j9Var == null || context == null || (str = j9Var.f74067e) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "buildIntent, wrong parameters", null);
            return null;
        }
        if (bitmap == null && z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "no bmp", null);
            return null;
        }
        String str2 = j9Var.f74065c;
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Intent intentAa = f9.f73625a.aa(context.getPackageName(), i16, j9Var.f74067e, j9Var.f74065c, j9Var.f74064b, j9Var.f74066d, j9Var.f74063a, 1);
        Intent intent = new Intent(z16 ? "com.android.launcher.action.INSTALL_SHORTCUT" : "com.android.launcher.action.UNINSTALL_SHORTCUT");
        intent.putExtra("android.intent.extra.shortcut.NAME", str);
        intent.putExtra("duplicate", false);
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentAa);
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmap);
        intent.putExtra("shortcut_is_adaptive_icon", true);
        return intent;
    }

    public static Bitmap d(String[] strArr) throws Throwable {
        Bitmap bitmapF;
        int length = strArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                bitmapF = null;
                break;
            }
            String str = strArr[i16];
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "getAvatarBitmap :url:%s", str);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (bitmapF = wt0.d0.f417016a.f(str, null)) != null && !bitmapF.isRecycled()) {
                break;
            }
            i16++;
        }
        if (bitmapF != null && !bitmapF.isRecycled()) {
            return bitmapF;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "use default Icon", null);
        Bitmap bitmapDecodeResource = ao.b.decodeResource(com.tencent.mm.sdk.platformtools.a3.f181964e, R.raw.miniprogram_default_avatar, null);
        if (bitmapDecodeResource.isRecycled()) {
            return null;
        }
        return bitmapDecodeResource;
    }

    public static Bitmap e(Context context, Bitmap bitmap, int i16) {
        Bitmap bitmapCopy = null;
        if (context != null && bitmap != null && !bitmap.isRecycled()) {
            int iG = (int) (is4.a.g(context) * 48.0f);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iG, iG, true);
            if (bitmapCreateScaledBitmap != null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Boolean.TRUE);
                arrayList.add(config);
                Collections.reverse(arrayList);
                ie0.a.d(bitmapCreateScaledBitmap, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/AppBrandShortcutManager", "getFinalBitmap", "(Landroid/content/Context;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                bitmapCopy = bitmapCreateScaledBitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
                ie0.a.e(bitmapCreateScaledBitmap, bitmapCopy, "com/tencent/mm/plugin/appbrand/AppBrandShortcutManager", "getFinalBitmap", "(Landroid/content/Context;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "bitmap recycle %s", bitmapCreateScaledBitmap);
                bitmapCreateScaledBitmap.recycle();
            }
            if (i16 == 2) {
                b(context, bitmapCopy, is4.a.r(context, R.string.qz));
            } else if (i16 == 1) {
                b(context, bitmapCopy, is4.a.r(context, R.string.r0));
            }
        }
        return bitmapCopy;
    }

    public static boolean f(Context context, j9 j9Var, int i16) {
        if (context == null || j9Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "remove fail, context or config is null.", null);
            return false;
        }
        String[] strArr = j9Var.f74064b;
        if (strArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "no such user", null);
            return false;
        }
        Intent intentC = c(context, j9Var, i16, e(context, d(strArr), i16), false);
        if (intentC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "remove fail, intent is null", null);
            return false;
        }
        ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
        qi1.c.i(context, intentC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "remove shortcut %s", j9Var.f74067e);
        return true;
    }
}
