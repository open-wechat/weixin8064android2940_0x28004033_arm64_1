package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.Map;

/* loaded from: classes8.dex */
public class g0 extends xc.c {
    @Override // xc.c, l21.a
    public boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.startsWith("http://") || lowerCase.startsWith("https://");
    }

    @Override // xc.c, l21.a
    public Bitmap b(String str, Rect rect, l21.b bVar) {
        if (!a(str)) {
            return null;
        }
        n91.a aVar = rect != null ? new n91.a(rect.left, rect.top, rect.width(), rect.height()) : null;
        wt0.b bVar2 = wt0.d0.f417016a;
        Bitmap bitmapF = bVar2.f(str, aVar);
        if (bitmapF == null) {
            bVar2.n(new e0(this, bVar), str, null, aVar);
        }
        return bitmapF;
    }

    @Override // xc.a, l21.a
    public void c(String str, Map map, l21.c cVar) {
        wt0.d0.f417016a.p(str, map, new f0(this, cVar));
    }
}
