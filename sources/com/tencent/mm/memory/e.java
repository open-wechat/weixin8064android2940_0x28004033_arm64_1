package com.tencent.mm.memory;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Vector;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f64951d;

    public e(g gVar) {
        this.f64951d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            g gVar = this.f64951d;
            Vector vector = gVar.f64953b;
            if (vector.size() <= 0) {
                return;
            }
            System.currentTimeMillis();
            int i16 = 0;
            f fVar = (f) vector.remove(0);
            d dVarJ = gVar.j(gVar.i(fVar.c()));
            long jB = fVar.b();
            int iA = fVar.a();
            m2.j("MicroMsg.BucketPool", "%s preload start preloadSize: %s sizeInBytes: %s  preLoadBytes: %s and nums: %s", gVar, fVar.c(), gVar.i(fVar.c()), Long.valueOf(jB), Integer.valueOf(iA));
            long jE = 0;
            while (gVar.f64954c < gVar.h() && ((jB <= 0 || jE < jB) && (iA <= 0 || i16 < iA))) {
                Object objB = gVar.b(fVar.c());
                ((ConcurrentLinkedQueue) dVarJ.f64949a).add(objB);
                jE += gVar.e(objB);
                i16++;
                long jE2 = gVar.e(objB);
                synchronized (gVar) {
                    gVar.f64954c += jE2;
                }
            }
            System.currentTimeMillis();
            ((ConcurrentLinkedQueue) dVarJ.f64949a).size();
            ((ConcurrentSkipListMap) gVar.f64952a).put(gVar.i(fVar.c()), dVarJ);
        }
    }
}
