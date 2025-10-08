package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.OtherAction;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public class s1 implements y20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f135396a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135397b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.f f135398c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaselibInfo f135399d;

    public s1(z0 z0Var, c2 c2Var, LiteAppReporter liteAppReporter, com.tencent.mm.plugin.lite.api.f fVar, WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo) {
        this.f135396a = c2Var;
        this.f135397b = liteAppReporter;
        this.f135398c = fVar;
        this.f135399d = wxaLiteAppBaselibInfo;
    }

    @Override // y20.j
    public void a(List list, Map map, Map map2, List list2, Map map3, y20.k kVar, int i16, long j16) {
    }

    @Override // y20.j
    public Map b() {
        return null;
    }

    @Override // y20.j
    public void c(String str, List list, int i16, y20.k kVar, int i17, long j16) {
        c2 c2Var = this.f135396a;
        if (c2Var != null) {
            c2Var.f135300e = System.currentTimeMillis();
            c2Var.f135301f = c2Var.f135300e;
        }
        y20.k kVar2 = y20.k.f428762d;
        com.tencent.mm.plugin.lite.api.f fVar = this.f135398c;
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = this.f135399d;
        LiteAppReporter liteAppReporter = this.f135397b;
        if (kVar != kVar2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib ilink error, url is null, errorType:%s, errorCode:%d, info: %s, callback: %s", kVar.toString(), Integer.valueOf(i17), wxaLiteAppBaselibInfo, fVar);
            if (liteAppReporter != null) {
                if (kVar == y20.k.f428763e) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib ilink success, url is null, no need update", null);
                    liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_NO_NEED, "Ilink");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib ilink error, url is null, errorType:%s, errorCode:%d", kVar.toString(), Integer.valueOf(i17));
                    liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_FAILED, "Ilink", i17);
                }
            }
            if (fVar != null) {
                if (wxaLiteAppBaselibInfo != null) {
                    fVar.b(wxaLiteAppBaselibInfo, 1);
                    return;
                } else {
                    fVar.a(2);
                    return;
                }
            }
            return;
        }
        if (liteAppReporter != null) {
            liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_SUCCESS, "Ilink");
        }
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib ilink success, resourceInfo list is null", null);
            if (fVar != null) {
                if (wxaLiteAppBaselibInfo != null) {
                    fVar.b(wxaLiteAppBaselibInfo, 1);
                    return;
                } else {
                    fVar.a(2);
                    return;
                }
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib ilink success, resourceInfo list size: %d", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oy2.b bVar = (oy2.b) ((y20.l) it.next());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "start to download ilink liteapp baselib resourceName:%s fileSize:%d url:%s", bVar.V0(), Integer.valueOf(bVar.field_resourceSize), bVar.d1());
            hj1.q qVar = new hj1.q();
            qVar.f262088a = LiteAppCenter.LITE_APP_BASE_LIB;
            qVar.f262091d = bVar.d1();
            qVar.f262092e = bVar.getMd5();
            qVar.f262095h = bVar.field_resourceSize;
            qVar.f262101n = bVar.V0();
            qVar.f262102o = bVar.field_resourceVersion;
            qVar.f262093f = "";
            qVar.f262094g = "";
            y0.INSTANCE.c(qVar, "release", this.f135396a, this.f135397b, this.f135398c);
        }
    }

    @Override // y20.j
    public void d(String str, List list, int i16, y20.k kVar, int i17, long j16, String str2) {
    }

    @Override // y20.j
    public void e(List list, Map map, List list2, Map map2, y20.k kVar, int i16, long j16, int i17, int i18, com.tencent.mm.protobuf.g gVar) {
    }
}
