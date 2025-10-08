package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.renderscript.RSInvalidStateException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class pb {
    public pb(kotlin.jvm.internal.i iVar) {
    }

    public final Bitmap a(Bitmap coverBitmap, int i16, int i17) throws Throwable {
        Bitmap bitmap;
        Canvas canvas;
        float f16;
        float f17;
        yw4.k kVar;
        String str;
        kotlin.jvm.internal.o.g(coverBitmap, "coverBitmap");
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$Companion", "blurCover", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$Companion", "blurCover", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        Bitmap bitmapN = com.tencent.mm.sdk.platformtools.x.N(coverBitmap, i17 / 20, i16 / 20, true, false);
        if (bitmapN == null) {
            Bitmap.Config config2 = coverBitmap.getConfig();
            if (config2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Boolean.TRUE);
                arrayList2.add(config2);
                Collections.reverse(arrayList2);
                bitmap = bitmapCreateBitmap;
                canvas = canvas2;
                ie0.a.d(coverBitmap, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$Companion", "blurCover", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCopy = coverBitmap.copy((Bitmap.Config) arrayList2.get(0), ((Boolean) arrayList2.get(1)).booleanValue());
                ie0.a.e(coverBitmap, bitmapCopy, "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$Companion", "blurCover", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                if (bitmapCopy != null) {
                    bitmapN = bitmapCopy;
                }
            }
            return coverBitmap;
        }
        bitmap = bitmapCreateBitmap;
        canvas = canvas2;
        int width = bitmapN.getWidth();
        int height = bitmapN.getHeight();
        float f18 = 0.0f;
        if (width * i17 > i16 * height) {
            f16 = (i17 * 1.0f) / height;
            float f19 = (i16 - (width * f16)) * 0.5f;
            f17 = 0.0f;
            f18 = f19;
        } else {
            f16 = (i16 * 1.0f) / width;
            f17 = (i17 - (height * f16)) * 0.5f;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f16, f16);
        matrix.postTranslate(f18, f17);
        try {
            kVar = new yw4.k(com.tencent.mm.sdk.platformtools.a3.f181960a);
        } catch (Throwable th6) {
            th = th6;
            kVar = null;
        }
        try {
            kVar.b(bitmapN, 20.0f);
        } catch (Throwable th7) {
            th = th7;
            try {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPreviewCoverUI", "setBlurBitmap error:" + th.getMessage(), null);
                bitmapN = com.tencent.mm.sdk.platformtools.x.S(bitmapN, 20);
                if (kVar != null) {
                    try {
                        kVar.destroy();
                    } catch (RSInvalidStateException e16) {
                        str = "RSInvalidStateException " + e16.getMessage();
                        com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderPreviewCoverUI", str, null);
                        Canvas canvas3 = canvas;
                        canvas3.drawBitmap(bitmapN, matrix, null);
                        canvas3.drawColor(Color.parseColor("#14000000"));
                        canvas3.drawColor(Color.parseColor("#60D2D2D2"));
                        return bitmap;
                    }
                }
                Canvas canvas32 = canvas;
                canvas32.drawBitmap(bitmapN, matrix, null);
                canvas32.drawColor(Color.parseColor("#14000000"));
                canvas32.drawColor(Color.parseColor("#60D2D2D2"));
                return bitmap;
            } finally {
            }
        }
        try {
            kVar.destroy();
        } catch (RSInvalidStateException e17) {
            str = "RSInvalidStateException " + e17.getMessage();
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderPreviewCoverUI", str, null);
            Canvas canvas322 = canvas;
            canvas322.drawBitmap(bitmapN, matrix, null);
            canvas322.drawColor(Color.parseColor("#14000000"));
            canvas322.drawColor(Color.parseColor("#60D2D2D2"));
            return bitmap;
        }
        Canvas canvas3222 = canvas;
        canvas3222.drawBitmap(bitmapN, matrix, null);
        canvas3222.drawColor(Color.parseColor("#14000000"));
        canvas3222.drawColor(Color.parseColor("#60D2D2D2"));
        return bitmap;
    }
}
