package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.tf;

/* loaded from: classes4.dex */
public class g implements e65.f {
    public g(h hVar) {
    }

    @Override // e65.f
    public void a(Object obj) {
        LinkedList linkedList;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        tf tfVar = (tf) fVar.f66523d;
        m2.j("MicroMsg.AppBrand.CgiBatchSyncPkgVersion", "onCgiBack, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0 || tfVar == null || (linkedList = tfVar.f410725d) == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1422, 2);
            o11.f.INSTANCE.b(0, 2);
        } else {
            o.f71473y.a(linkedList, false);
            z0.a(linkedList, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1422, 1);
            o11.f.INSTANCE.b(0, 1);
        }
    }
}
