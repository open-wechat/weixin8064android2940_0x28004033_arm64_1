package com.tencent.mm.zoomimage.subsampling.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ wa5.e f201720d;

    /* renamed from: e */
    public final /* synthetic */ int f201721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(wa5.e eVar, int i16) {
        super(1);
        this.f201720d = eVar;
        this.f201721e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Exception {
        va5.h decoder = (va5.h) obj;
        kotlin.jvm.internal.o.g(decoder, "decoder");
        d dVar = (d) decoder;
        wa5.e region = this.f201720d;
        kotlin.jvm.internal.o.g(region, "region");
        dVar.a();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = this.f201721e;
        oh5.g gVar = dVar.f201553f;
        e eVar = (e) ((oh5.n) gVar).getValue();
        long j16 = ((va5.c) ((oh5.n) dVar.f201556i).getValue()).f380701a;
        eVar.getClass();
        int i16 = eVar.f201562c;
        boolean z16 = Math.abs(i16 % v2helper.VOIP_ENC_HEIGHT_LV1) != 0;
        int i17 = -i16;
        long jD = wa5.h.d(j16, i17);
        if (z16) {
            region = wa5.f.a(region, j16, i17);
        }
        if (eVar.f201561b) {
            int i18 = wa5.g.f390239c;
            int i19 = (int) (jD >> 32);
            region = new wa5.e(i19 - region.f390236c, region.f390235b, i19 - region.f390234a, region.f390237d);
        }
        BitmapRegionDecoder bitmapRegionDecoder = dVar.f201555h;
        kotlin.jvm.internal.o.d(bitmapRegionDecoder);
        Rect rect = new Rect(region.f390234a, region.f390235b, region.f390236c, region.f390237d);
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(rect);
        Collections.reverse(arrayList);
        ie0.a.d(bitmapRegionDecoder, arrayList.toArray(), "com/tencent/mm/zoomimage/subsampling/internal/AndroidRegionDecoder", "decodeRegion", "(Lcom/tencent/mm/zoomimage/util/IntRectCompat;I)Landroid/graphics/Bitmap;", "android/graphics/BitmapRegionDecoder_EXEC_", "decodeRegion", "(Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeRegion = bitmapRegionDecoder.decodeRegion((Rect) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1));
        ie0.a.e(bitmapRegionDecoder, bitmapDecodeRegion, "com/tencent/mm/zoomimage/subsampling/internal/AndroidRegionDecoder", "decodeRegion", "(Lcom/tencent/mm/zoomimage/util/IntRectCompat;I)Landroid/graphics/Bitmap;", "android/graphics/BitmapRegionDecoder_EXEC_", "decodeRegion", "(Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        if (bitmapDecodeRegion == null) {
            throw new Exception("Invalid image. region decode return null");
        }
        e eVar2 = (e) ((oh5.n) gVar).getValue();
        eVar2.getClass();
        int i26 = eVar2.f201562c;
        boolean z17 = Math.abs(i26 % v2helper.VOIP_ENC_HEIGHT_LV1) != 0;
        boolean z18 = eVar2.f201561b;
        if (!z18 && !z17) {
            return bitmapDecodeRegion;
        }
        Matrix matrix = new Matrix();
        if (z18) {
            matrix.postScale(-1.0f, 1.0f);
        }
        if (z17) {
            matrix.postRotate(i26);
        }
        RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
        matrix.mapRect(rectF);
        matrix.postTranslate(-rectF.left, -rectF.top);
        Bitmap.Config config = bitmapDecodeRegion.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int iWidth = (int) rectF.width();
        int iHeight = (int) rectF.height();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iHeight));
        arrayList2.add(Integer.valueOf(iWidth));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/zoomimage/subsampling/internal/ExifOrientationHelper", "applyToBitmap", "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/zoomimage/subsampling/internal/ExifOrientationHelper", "applyToBitmap", "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeRegion, matrix, new Paint(6));
        return bitmapCreateBitmap;
    }
}
