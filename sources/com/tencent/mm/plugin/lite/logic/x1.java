package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public class x1 implements y20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f135436a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135437b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppInfo f135438c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f135440e;

    public x1(z0 z0Var, c2 c2Var, LiteAppReporter liteAppReporter, WxaLiteAppInfo wxaLiteAppInfo, String str) {
        this.f135440e = z0Var;
        this.f135436a = c2Var;
        this.f135437b = liteAppReporter;
        this.f135438c = wxaLiteAppInfo;
        this.f135439d = str;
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
        c2 c2Var = this.f135436a;
        if (c2Var != null) {
            c2Var.f135300e = System.currentTimeMillis();
            c2Var.f135301f = c2Var.f135300e;
        }
        y20.k kVar2 = y20.k.f428762d;
        WxaLiteAppInfo wxaLiteAppInfo = this.f135438c;
        LiteAppReporter liteAppReporter = this.f135437b;
        z0 z0Var = this.f135440e;
        String str2 = this.f135439d;
        if (kVar != kVar2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp ilink, url is null, appId:%s errorType:%s errorCode:%d, info: %s, callback: %s", str2, kVar.toString(), Integer.valueOf(i17), wxaLiteAppInfo, z0Var.f135456c);
            if (liteAppReporter != null) {
                if (kVar == y20.k.f428763e) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp ilink success, url is null, no need update", null);
                    liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_NO_NEED, "Ilink");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp ilink error, url is null, errorType:%s, errorCode:%d", kVar.toString(), Integer.valueOf(i17));
                    liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_FAILED, "Ilink", i17);
                }
            }
            com.tencent.mm.plugin.lite.api.h hVar = z0Var.f135456c;
            if (hVar != null) {
                if (wxaLiteAppInfo != null) {
                    ((v1) hVar).success(wxaLiteAppInfo, 1);
                    return;
                } else {
                    ((v1) hVar).fail(str2, 2);
                    return;
                }
            }
            return;
        }
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_SUCCESS, "Ilink");
        }
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp: %s ilink success, resourceInfo list is null", str);
            com.tencent.mm.plugin.lite.api.h hVar2 = z0Var.f135456c;
            if (hVar2 != null) {
                if (wxaLiteAppInfo != null) {
                    ((v1) hVar2).success(wxaLiteAppInfo, 1);
                    return;
                } else {
                    ((v1) hVar2).fail(str2, 2);
                    return;
                }
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp ilink success, resourceInfo list size: %d", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oy2.b bVar = (oy2.b) ((y20.l) it.next());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "start to download ilink liteapp:%s resourceName:%s fileSize:%d url:%s", str2, bVar.V0(), Integer.valueOf(bVar.field_resourceSize), bVar.d1());
            hj1.q qVar = new hj1.q();
            qVar.f262088a = str2;
            qVar.f262091d = bVar.d1();
            qVar.f262092e = bVar.getMd5();
            qVar.f262095h = bVar.field_resourceSize;
            qVar.f262101n = bVar.V0();
            qVar.f262102o = bVar.field_resourceVersion;
            qVar.f262093f = "";
            qVar.f262094g = "";
            y0.INSTANCE.b(qVar, "release", this.f135436a, this.f135437b, z0Var.f135456c);
        }
    }

    @Override // y20.j
    public void d(String str, List list, int i16, y20.k kVar, int i17, long j16, String str2) {
    }

    @Override // y20.j
    public void e(List list, Map map, List list2, Map map2, y20.k kVar, int i16, long j16, int i17, int i18, com.tencent.mm.protobuf.g gVar) {
    }
}
