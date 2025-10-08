package oq0;

import android.graphics.Bitmap;
import android.util.Size;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.j0;
import com.tencent.maas.moviecomposing.k0;
import com.tencent.maas.moviecomposing.l0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import pq0.a0;
import pq0.x;
import pq0.y;

/* loaded from: classes12.dex */
public final class c implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f321365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MJID f321366b;

    public c(g gVar, MJID mjid) {
        this.f321365a = gVar;
        this.f321366b = mjid;
    }

    @Override // com.tencent.maas.moviecomposing.j0
    public final void a(k0 k0Var, int i16, l0 l0Var) {
        Bitmap bitmapC;
        kotlin.jvm.internal.o.g(k0Var, "<anonymous parameter 0>");
        Bitmap bitmap = l0Var != null ? l0Var.f29953a : null;
        MJID segmentID = this.f321366b;
        g gVar = this.f321365a;
        if (bitmap != null) {
            ConcurrentHashMap concurrentHashMap = gVar.f321380e;
            Bitmap bitmap2 = l0Var.f29953a;
            kotlin.jvm.internal.o.f(bitmap2, "bitmap");
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            if (height == 0 || width == 0) {
                bitmapC = null;
                concurrentHashMap.put(segmentID, new p(bitmapC, l0Var.f29955c));
            } else {
                Size size = gVar.f321377b;
                float f16 = width;
                float f17 = height;
                float fMax = Math.max(size.getWidth() / f16, size.getHeight() / f17);
                if (fMax == 1.0f) {
                    bitmapC = gVar.c(bitmap2);
                } else {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, (int) (f16 * fMax), (int) (f17 * fMax), false);
                    kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                    try {
                        bitmapC = gVar.c(bitmapCreateScaledBitmap);
                    } catch (Exception e16) {
                        m2.e("MJCoverThumbnailProvider", "getScaledCenterCropBitmap: ", e16);
                    }
                }
                concurrentHashMap.put(segmentID, new p(bitmapC, l0Var.f29955c));
            }
        }
        y yVar = (y) gVar.f321378c;
        yVar.getClass();
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a0 a0Var = yVar.f329865a;
        kotlinx.coroutines.l.d(a0Var.f329773c, a0Var.f329774d, null, new x(a0Var, segmentID, null), 2, null);
    }
}
