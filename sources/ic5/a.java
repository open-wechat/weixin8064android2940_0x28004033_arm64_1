package ic5;

import android.graphics.Bitmap;
import android.graphics.Point;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gc5.k0;
import gc5.w;
import gc5.x;
import gc5.z;
import go3.a2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;
import v80.l2;
import v80.w2;
import w80.u2;
import xm3.r;

/* loaded from: classes13.dex */
public abstract class a {
    public static List a(Bitmap bitmap, int[] iArr, boolean z16) {
        List listG;
        m2.j("MicroMsg.ScanImageUtil", "directScanBitmap enableMultiCode: %b", Boolean.valueOf(z16));
        ((w2) ((u2) n0.c(u2.class))).getClass();
        x type = (x) ((n) k0.f237391b).getValue();
        o.g(type, "type");
        w wVar = new w();
        r rVar = new r(1);
        rVar.f425372c = z16;
        rVar.f425371b = ((l2) ((w80.m2) n0.c(w80.m2.class))).aa(1, false);
        rVar.f425374e = iArr;
        wVar.c(rVar.f425372c);
        wVar.b(a3.f181960a, 1, rVar);
        if (bitmap != null) {
            m2.j("MicroMsg.ScanImageUtil", "directScanBitmap width: %d, height: %d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
            int[] iArr2 = new int[bitmap.getWidth() * bitmap.getHeight()];
            bitmap.getPixels(iArr2, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
            listG = wVar.g(iArr2, new Point(bitmap.getWidth(), bitmap.getHeight()));
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(listG == null ? 0 : ((ArrayList) listG).size());
            m2.j("MicroMsg.ScanImageUtil", "directScanBitmap get %d decode results", objArr);
            if (listG != null) {
                Iterator it = ((ArrayList) listG).iterator();
                while (it.hasNext()) {
                    z zVar = (z) it.next();
                    m2.j("MicroMsg.ScanImageUtil", "result " + zVar.f237464e + "," + zVar.f237465f, null);
                }
            }
        } else {
            listG = null;
        }
        wVar.release();
        int i16 = a2.e() == 1 ? 1722 : 1229;
        m2.j("MicroMsg.ScanImageUtil", "QBar init report, directScanBitmap idKey:" + i16, null);
        g0.INSTANCE.B((long) i16, 20L, 1L);
        return listG;
    }

    public static z b(Bitmap bitmap, int[] iArr) {
        List listA = a(bitmap, iArr, false);
        if (listA == null || listA.size() <= 0) {
            return null;
        }
        return (z) listA.get(0);
    }
}
