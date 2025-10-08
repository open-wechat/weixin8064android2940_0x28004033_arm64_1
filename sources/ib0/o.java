package ib0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.vlog.model.f1;
import com.tencent.mm.plugin.vlog.model.g1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.extractor.ExtractorDelegateFactory;
import iw1.c0;
import iw1.e0;
import java.io.Closeable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

@cv4.b
/* loaded from: classes13.dex */
public class o extends w implements jb0.w {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.Closeable] */
    public void aa(l65.w wVar, int i16, int i17, Integer num) {
        l65.w wVar2;
        Bitmap bitmap;
        Bitmap bitmapDecodeStream;
        ?? r16 = i17;
        Bitmap bitmap2 = null;
        ?? r46 = 0;
        bitmap2 = null;
        Closeable closeable = null;
        m2.j("HDRUtilService", "try enable hdr lut, colorStandard = " + i16 + ", colorTransfer = " + r16, null);
        if (r16 == 6) {
            ExtractorDelegateFactory.setExtractorDelegateCreator(new f1());
        } else {
            ExtractorDelegateFactory.setExtractorDelegateCreator(new g1());
        }
        Context context = a3.f181960a;
        if (context != null) {
            try {
                try {
                    try {
                    } catch (Exception e16) {
                        e = e16;
                        r16 = 0;
                        m2.s("HDRUtilService", "open lut fail", e);
                        x8.v1(r16);
                        wVar2 = wVar;
                        bitmap = bitmap2;
                        wVar2.f296267n = bitmap;
                    } catch (Throwable th6) {
                        th = th6;
                        x8.v1(closeable);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    closeable = r16;
                    x8.v1(closeable);
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
                m2.s("HDRUtilService", "open lut fail", e);
                x8.v1(r16);
                wVar2 = wVar;
                bitmap = bitmap2;
                wVar2.f296267n = bitmap;
            }
            if (i16 == 6 && r16 == 6) {
                InputStream inputStreamOpen = context.getAssets().open("HDR_lut/HDR10.png");
                ArrayList arrayList = new ArrayList();
                arrayList.add(inputStreamOpen);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/feature/vlog/HDRUtilService", "checkHdrLut", "(Lcom/tencent/mm/videocomposition/VideoComposition;IILjava/lang/Integer;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
                ie0.a.e(obj, bitmapDecodeStream, "com/tencent/mm/feature/vlog/HDRUtilService", "checkHdrLut", "(Lcom/tencent/mm/videocomposition/VideoComposition;IILjava/lang/Integer;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                r16 = inputStreamOpen;
            } else if (i16 == 6 && r16 == 7) {
                InputStream inputStreamOpen2 = context.getAssets().open("HDR_lut/HLG.png");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(inputStreamOpen2);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/feature/vlog/HDRUtilService", "checkHdrLut", "(Lcom/tencent/mm/videocomposition/VideoComposition;IILjava/lang/Integer;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList2.get(0));
                ie0.a.e(obj2, bitmapDecodeStream, "com/tencent/mm/feature/vlog/HDRUtilService", "checkHdrLut", "(Lcom/tencent/mm/videocomposition/VideoComposition;IILjava/lang/Integer;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                r16 = inputStreamOpen2;
            } else {
                boolean z16 = true;
                if (((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_finder_post_p3_to_bt709_lut, 1) != 1) {
                    z16 = false;
                }
                if (!z16 || num == null || (num.intValue() != 11 && num.intValue() != 12)) {
                    bitmapDecodeStream = null;
                    x8.v1(r46);
                    wVar2 = wVar;
                    bitmap = bitmapDecodeStream;
                    wVar2.f296267n = bitmap;
                }
                InputStream inputStreamOpen3 = context.getAssets().open("HDR_lut/P3toBT709.png");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(inputStreamOpen3);
                Object obj3 = new Object();
                Collections.reverse(arrayList3);
                ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/feature/vlog/HDRUtilService", "checkHdrLut", "(Lcom/tencent/mm/videocomposition/VideoComposition;IILjava/lang/Integer;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList3.get(0));
                ie0.a.e(obj3, bitmapDecodeStream, "com/tencent/mm/feature/vlog/HDRUtilService", "checkHdrLut", "(Lcom/tencent/mm/videocomposition/VideoComposition;IILjava/lang/Integer;)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
                r16 = inputStreamOpen3;
            }
            bitmap2 = r16;
            r46 = bitmap2;
            x8.v1(r46);
            wVar2 = wVar;
            bitmap = bitmapDecodeStream;
            wVar2.f296267n = bitmap;
        }
    }

    public String da() {
        return com.tencent.mm.plugin.vlog.model.e0.f165515b;
    }
}
