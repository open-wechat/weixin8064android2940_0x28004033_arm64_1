package com.tencent.mm.plugin.appbrand.appcache.predownload;

import android.util.LongSparseArray;
import java.util.List;
import wq4.sf;
import wq4.tf;

/* loaded from: classes4.dex */
public class i extends com.tencent.mm.modelbase.i {

    /* renamed from: m */
    public static final LongSparseArray f71453m = new LongSparseArray();

    static {
        new LongSparseArray();
    }

    public i(List list, h hVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        sf sfVar = new sf();
        sfVar.f409846d.addAll(list);
        lVar.f66574a = sfVar;
        lVar.f66575b = new tf();
        lVar.f66577d = 2763;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxasync/wxabatchsyncversion";
        k(lVar.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:321:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List p() {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.predownload.i.p():java.util.List");
    }

    public static void q() {
        long jNanoTime = System.nanoTime();
        LongSparseArray longSparseArray = f71453m;
        synchronized (longSparseArray) {
            longSparseArray.put(jNanoTime, longSparseArray);
        }
        ((rd5.t0) rd5.t0.f344539d).h(new h(jNanoTime), "MicroMsg.AppBrand.CgiBatchSyncPkgVersion");
    }

    @Override // com.tencent.mm.modelbase.i
    public synchronized ma5.g j() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1422, 3);
        return super.j();
    }
}
