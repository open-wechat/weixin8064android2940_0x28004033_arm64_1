package a2;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* loaded from: classes12.dex */
public abstract class l {
    public static final b2.d a(Bitmap bitmap) {
        b2.d dVarB;
        kotlin.jvm.internal.o.g(bitmap, "<this>");
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (dVarB = b(colorSpace)) != null) {
            return dVarB;
        }
        b2.h hVar = b2.h.f11156a;
        return b2.h.f11159d;
    }

    public static final b2.d b(ColorSpace colorSpace) {
        kotlin.jvm.internal.o.g(colorSpace, "<this>");
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.SRGB))) {
            b2.h hVar = b2.h.f11156a;
            return b2.h.f11159d;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.ACES))) {
            b2.h hVar2 = b2.h.f11156a;
            return b2.h.f11171p;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.ACESCG))) {
            b2.h hVar3 = b2.h.f11156a;
            return b2.h.f11172q;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.ADOBE_RGB))) {
            b2.h hVar4 = b2.h.f11156a;
            return b2.h.f11169n;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.BT2020))) {
            b2.h hVar5 = b2.h.f11156a;
            return b2.h.f11164i;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.BT709))) {
            b2.h hVar6 = b2.h.f11156a;
            return b2.h.f11163h;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.CIE_LAB))) {
            b2.h hVar7 = b2.h.f11156a;
            return b2.h.f11174s;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.CIE_XYZ))) {
            b2.h hVar8 = b2.h.f11156a;
            return b2.h.f11173r;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.DCI_P3))) {
            b2.h hVar9 = b2.h.f11156a;
            return b2.h.f11165j;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
            b2.h hVar10 = b2.h.f11156a;
            return b2.h.f11166k;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB))) {
            b2.h hVar11 = b2.h.f11156a;
            return b2.h.f11161f;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB))) {
            b2.h hVar12 = b2.h.f11156a;
            return b2.h.f11162g;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.LINEAR_SRGB))) {
            b2.h hVar13 = b2.h.f11156a;
            return b2.h.f11160e;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.NTSC_1953))) {
            b2.h hVar14 = b2.h.f11156a;
            return b2.h.f11167l;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB))) {
            b2.h hVar15 = b2.h.f11156a;
            return b2.h.f11170o;
        }
        if (kotlin.jvm.internal.o.b(colorSpace, ColorSpace.get(ColorSpace.Named.SMPTE_C))) {
            b2.h hVar16 = b2.h.f11156a;
            return b2.h.f11168m;
        }
        b2.h hVar17 = b2.h.f11156a;
        return b2.h.f11159d;
    }

    public static final Bitmap c(int i16, int i17, int i18, boolean z16, b2.d colorSpace) {
        kotlin.jvm.internal.o.g(colorSpace, "colorSpace");
        Bitmap.Config configC = e.c(i18);
        ColorSpace colorSpaceD = d(colorSpace);
        je0.a aVar = new je0.a();
        aVar.c(colorSpaceD);
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.valueOf(z16));
        aVar.c(configC);
        aVar.c(Integer.valueOf(i17));
        aVar.c(Integer.valueOf(i16));
        aVar.c(null);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "androidx/compose/ui/graphics/Api26Bitmap", "createBitmap-x__-hDU$ui_graphics_release", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;ZLandroid/graphics/ColorSpace;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), (Bitmap.Config) aVar.a(3), ((Boolean) aVar.a(4)).booleanValue(), (ColorSpace) aVar.a(5));
        ie0.a.e(obj, bitmapCreateBitmap, "androidx/compose/ui/graphics/Api26Bitmap", "createBitmap-x__-hDU$ui_graphics_release", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;ZLandroid/graphics/ColorSpace;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(\n          \u2026orkColorSpace()\n        )");
        return bitmapCreateBitmap;
    }

    public static final ColorSpace d(b2.d dVar) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        b2.h hVar = b2.h.f11156a;
        ColorSpace colorSpace = ColorSpace.get(kotlin.jvm.internal.o.b(dVar, b2.h.f11159d) ? ColorSpace.Named.SRGB : kotlin.jvm.internal.o.b(dVar, b2.h.f11171p) ? ColorSpace.Named.ACES : kotlin.jvm.internal.o.b(dVar, b2.h.f11172q) ? ColorSpace.Named.ACESCG : kotlin.jvm.internal.o.b(dVar, b2.h.f11169n) ? ColorSpace.Named.ADOBE_RGB : kotlin.jvm.internal.o.b(dVar, b2.h.f11164i) ? ColorSpace.Named.BT2020 : kotlin.jvm.internal.o.b(dVar, b2.h.f11163h) ? ColorSpace.Named.BT709 : kotlin.jvm.internal.o.b(dVar, b2.h.f11174s) ? ColorSpace.Named.CIE_LAB : kotlin.jvm.internal.o.b(dVar, b2.h.f11173r) ? ColorSpace.Named.CIE_XYZ : kotlin.jvm.internal.o.b(dVar, b2.h.f11165j) ? ColorSpace.Named.DCI_P3 : kotlin.jvm.internal.o.b(dVar, b2.h.f11166k) ? ColorSpace.Named.DISPLAY_P3 : kotlin.jvm.internal.o.b(dVar, b2.h.f11161f) ? ColorSpace.Named.EXTENDED_SRGB : kotlin.jvm.internal.o.b(dVar, b2.h.f11162g) ? ColorSpace.Named.LINEAR_EXTENDED_SRGB : kotlin.jvm.internal.o.b(dVar, b2.h.f11160e) ? ColorSpace.Named.LINEAR_SRGB : kotlin.jvm.internal.o.b(dVar, b2.h.f11167l) ? ColorSpace.Named.NTSC_1953 : kotlin.jvm.internal.o.b(dVar, b2.h.f11170o) ? ColorSpace.Named.PRO_PHOTO_RGB : kotlin.jvm.internal.o.b(dVar, b2.h.f11168m) ? ColorSpace.Named.SMPTE_C : ColorSpace.Named.SRGB);
        kotlin.jvm.internal.o.f(colorSpace, "get(frameworkNamedSpace)");
        return colorSpace;
    }
}
