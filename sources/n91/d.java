package n91;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import l21.e;
import w11.i;
import w11.j;
import w11.k;

/* loaded from: classes8.dex */
public class d implements k {
    public Bitmap a(i iVar, String str, Rect rect, j jVar) {
        l lVar = iVar.f388319h;
        String strZ = ((e) lVar.B(e.class)).Z(lVar, str);
        return ((xc.b) ((l21.d) lVar.B(l21.d.class))).b(strZ, rect, new c(this, jVar, iVar, str));
    }
}
