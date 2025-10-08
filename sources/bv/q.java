package bv;

import cv.a3;
import java.util.Map;
import r53.b4;

/* loaded from: classes8.dex */
public class q implements b4 {
    @Override // r53.b4
    public void Y(final String str, Map map, final com.tencent.mm.modelbase.p0 p0Var) {
        rj1.m.a("BrandServiceWorkerThread", new Runnable() { // from class: bv.q$$a
            @Override // java.lang.Runnable
            public final void run() {
                a3.f206169a.e(str, yy0.j1.g(p0Var.f66635a.f395287h));
            }
        }, 0L);
    }
}
