package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public class b1 implements hj1.p {

    /* renamed from: a */
    public final /* synthetic */ Map f135284a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.f f135285b;

    /* renamed from: c */
    public final /* synthetic */ List f135286c;

    /* renamed from: d */
    public final /* synthetic */ LiteAppReporter f135287d;

    /* renamed from: e */
    public final /* synthetic */ z0 f135288e;

    public b1(z0 z0Var, Map map, com.tencent.mm.plugin.lite.api.f fVar, List list, LiteAppReporter liteAppReporter) {
        this.f135288e = z0Var;
        this.f135284a = map;
        this.f135285b = fVar;
        this.f135286c = list;
        this.f135287d = liteAppReporter;
    }

    @Override // hj1.p
    public void b(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hj1.q qVar = (hj1.q) it.next();
            boolean zK0 = x8.K0(qVar.f262091d);
            z0 z0Var = this.f135288e;
            if (zK0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp, url is null, appId:%s errorCode:%d responseState:%d", qVar.f262088a, Integer.valueOf(qVar.f262096i), qVar.f262089b);
                if (qVar.f262088a.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
                    z0Var.getClass();
                    WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = z0.r().s(null);
                    com.tencent.mm.plugin.lite.api.f fVar = this.f135285b;
                    if (wxaLiteAppBaselibInfoS != null) {
                        arrayList2.add(qVar.f262088a);
                        if (fVar != null) {
                            fVar.b(wxaLiteAppBaselibInfoS, 1);
                        }
                    } else {
                        arrayList3.add(qVar.f262088a);
                        if (fVar != null) {
                            fVar.a(2);
                        }
                    }
                } else {
                    WxaLiteAppInfo wxaLiteAppInfoX = z0Var.x(qVar.f262088a, null);
                    if (wxaLiteAppInfoX != null) {
                        arrayList2.add(qVar.f262088a);
                        com.tencent.mm.plugin.lite.api.h hVar = z0Var.f135456c;
                        if (hVar != null) {
                            ((v1) hVar).success(wxaLiteAppInfoX, 1);
                        }
                    } else {
                        arrayList3.add(qVar.f262088a);
                        com.tencent.mm.plugin.lite.api.h hVar2 = z0Var.f135456c;
                        if (hVar2 != null) {
                            ((v1) hVar2).fail(qVar.f262088a, 2);
                        }
                    }
                }
            } else {
                arrayList.add(qVar.f262088a);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "start to download liteapp:%s fileSize:%d url:%s", qVar.f262088a, Integer.valueOf(qVar.f262095h), qVar.f262091d);
                boolean zEquals = qVar.f262088a.equals(LiteAppCenter.LITE_APP_BASE_LIB);
                Map map = this.f135284a;
                if (zEquals) {
                    c2 c2Var = (c2) map.get(LiteAppCenter.LITE_APP_BASE_LIB);
                    if (c2Var != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c2Var.f135301f = jCurrentTimeMillis;
                        c2Var.f135300e = jCurrentTimeMillis;
                    }
                    y0.INSTANCE.c(qVar, "release", c2Var, null, this.f135285b);
                } else {
                    c2 c2Var2 = (c2) map.get(qVar.f262088a);
                    if (c2Var2 != null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        c2Var2.f135301f = jCurrentTimeMillis2;
                        c2Var2.f135300e = jCurrentTimeMillis2;
                    }
                    y0.INSTANCE.b(qVar, "release", c2Var2, null, z0Var.f135456c);
                }
            }
        }
        z0.b(this.f135288e, this.f135286c, arrayList, arrayList2, arrayList3, "Tinker", this.f135287d);
    }
}
