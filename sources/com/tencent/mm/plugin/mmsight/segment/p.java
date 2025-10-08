package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.media.MediaMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

/* loaded from: classes10.dex */
public class p implements j {

    /* renamed from: a, reason: collision with root package name */
    public MediaMetadataRetriever f140262a;

    /* renamed from: b, reason: collision with root package name */
    public int f140263b;

    /* renamed from: c, reason: collision with root package name */
    public int f140264c;

    /* renamed from: e, reason: collision with root package name */
    public Matrix f140266e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f140267f = new Paint(1);

    /* renamed from: d, reason: collision with root package name */
    public Canvas f140265d = new Canvas();

    @Override // com.tencent.mm.plugin.mmsight.segment.j
    public int getDurationMs() {
        String strExtractMetadata = this.f140262a.extractMetadata(9);
        if (strExtractMetadata == null) {
            return 0;
        }
        try {
            return Integer.valueOf(strExtractMetadata).intValue();
        } catch (Exception e16) {
            m2.e("MediaCodecThumbFetcher", "getDuration error %s", e16.getMessage());
            return 0;
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.j
    public Bitmap getFrameAtTime(long j16) {
        Bitmap bitmapCreateBitmap;
        System.currentTimeMillis();
        MediaMetadataRetriever mediaMetadataRetriever = this.f140262a;
        long j17 = j16 * 1000;
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Long.valueOf(j17));
        ie0.a.d(mediaMetadataRetriever, aVar.b(), "com/tencent/mm/plugin/mmsight/segment/MediaMetadataRetrieverThumbFetcher", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
        je0.c.f279565a.set(aVar);
        long jLongValue = ((Long) aVar.a(0)).longValue();
        je0.c.a();
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(jLongValue);
        ie0.a.e(mediaMetadataRetriever, frameAtTime, "com/tencent/mm/plugin/mmsight/segment/MediaMetadataRetrieverThumbFetcher", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
        Bitmap bitmap = null;
        if (frameAtTime == null) {
            m2.s("MediaCodecThumbFetcher", "get frame fail at time:%s, rawBitmap is null", Long.valueOf(j17));
            return null;
        }
        int i16 = this.f140263b;
        int i17 = this.f140264c;
        if (!frameAtTime.isRecycled() && i16 > 0 && i17 > 0) {
            frameAtTime.getWidth();
            frameAtTime.getHeight();
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(Integer.valueOf(i16));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/segment/MediaMetadataRetrieverThumbFetcher", "tryGetBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/mmsight/segment/MediaMetadataRetrieverThumbFetcher", "tryGetBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            } catch (OutOfMemoryError e16) {
                m2.e("MediaCodecThumbFetcher", "%s OutOfMemory %s", eo.k.c(), e16.getMessage());
                System.gc();
                try {
                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(config2);
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i17));
                    arrayList2.add(Integer.valueOf(i16));
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/mmsight/segment/MediaMetadataRetrieverThumbFetcher", "tryGetBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                    ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/mmsight/segment/MediaMetadataRetrieverThumbFetcher", "tryGetBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                } catch (Exception e17) {
                    m2.e("MediaCodecThumbFetcher", "%s try again Exception %s", eo.k.c(), e17.getMessage());
                    bitmapCreateBitmap = null;
                }
            }
            if (bitmapCreateBitmap != null) {
                if (this.f140266e == null) {
                    int width = frameAtTime.getWidth();
                    int height = frameAtTime.getHeight();
                    Matrix matrix = new Matrix();
                    matrix.reset();
                    matrix.setTranslate((i16 - width) / 2.0f, (i17 - height) / 2.0f);
                    float f16 = height;
                    float f17 = width;
                    float f18 = i17;
                    float f19 = i16;
                    float f26 = f16 / f17 > f18 / f19 ? f19 / f17 : f18 / f16;
                    matrix.postScale(f26, f26, f19 / 2.0f, f18 / 2.0f);
                    this.f140266e = matrix;
                }
                this.f140265d.setBitmap(bitmapCreateBitmap);
                this.f140265d.drawBitmap(frameAtTime, this.f140266e, this.f140267f);
                bitmap = bitmapCreateBitmap;
            }
        }
        frameAtTime.recycle();
        System.currentTimeMillis();
        return bitmap;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.j
    public int getScaledHeight() {
        return this.f140264c;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.j
    public int getScaledWidth() {
        return this.f140263b;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.j
    public void init(String str, int i16, int i17, int i18) throws IllegalArgumentException {
        if (i17 <= 0 || i18 <= 0) {
            throw new IllegalArgumentException(String.format(Locale.CHINA, "destination width and height error, width %d, height %d", Integer.valueOf(i17), Integer.valueOf(i18)));
        }
        try {
            fo.d dVar = new fo.d();
            this.f140262a = dVar;
            dVar.setDataSource(str);
        } catch (Exception e16) {
            m2.n("MediaCodecThumbFetcher", e16, "init error:%s", e16.getMessage());
        }
        this.f140263b = i17;
        this.f140264c = i18;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.j
    public void release() throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = this.f140262a;
        if (mediaMetadataRetriever != null) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused) {
            }
        }
        this.f140266e = null;
        this.f140267f = null;
        this.f140265d = null;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.j
    public void reuseBitmap(Bitmap bitmap) {
    }
}
