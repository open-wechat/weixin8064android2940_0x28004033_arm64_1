package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.OtherAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.utils.LiteAppReporterDependencyImpl;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.storage.y2;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class b0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static long f135282d;

    /* renamed from: e, reason: collision with root package name */
    public static long f135283e;

    static {
        y20.r rVar = (y20.r) bv4.n0.c(y20.r.class);
        int i16 = y20.r.f428780k1;
        ((my2.v) rVar).Fa("BIZ_TYPE_LITEAPP", new y());
    }

    public b0() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.tencent.mm.plugin.lite.api.f] */
    public static boolean b(b0 b0Var) throws JSONException {
        int i16;
        LiteAppReporter liteAppReporter;
        String str;
        String str2;
        b0Var.getClass();
        com.tencent.mm.plugin.lite.p.f135520a.b(7, new WxaLiteAppStartReport());
        if (qy1.d.g().j("clicfg_liteapp_disable_update", "0", false, true).equalsIgnoreCase("1")) {
            return false;
        }
        boolean zEqualsIgnoreCase = qy1.d.g().j("clicfg_liteapp_use_batch_update", "1", false, true).equalsIgnoreCase("1");
        LiteAppReporter liteAppReporter2 = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter("no");
        boolean zL = qy1.d.g().l("clicfg_liteapp_update_use_ilink", false, true, true);
        List listAsList = Arrays.asList(qy1.d.g().j("clicfg_liteapp_use_raven_list", "", true, true).split(","));
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        hashSet4.add("wxalite2ceddca8b296458a527661862c5664b2");
        hashSet4.add("wxalite7b438b4916cd2a37426d5538ac2d3807");
        hashSet4.add("wxalitecd3434f9a28b4db218f4730961d39d55");
        hashSet4.add("wxalite1af500fa066e5b60505c414cd42cacbc");
        hashSet4.add("wxalite0c45e912005759856ea55eb382e8c509");
        hashSet4.addAll(z0.r().f135457d);
        if (!zEqualsIgnoreCase) {
            z0.r().h(liteAppReporter2);
        } else if (listAsList.contains(LiteAppCenter.LITE_APP_BASE_LIB)) {
            hashSet2.add(LiteAppCenter.LITE_APP_BASE_LIB);
        } else {
            hashSet.add(LiteAppCenter.LITE_APP_BASE_LIB);
        }
        Iterator it = hashSet4.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (!hashSet.contains(str3) && z0.r().D(str3, false)) {
                if (!zEqualsIgnoreCase) {
                    z0.r().l(str3, false, 3, 60000L, null, null);
                } else if (listAsList.contains(str3)) {
                    hashSet2.add(str3);
                } else if (z0.r().G(str3)) {
                    hashSet3.add(str3);
                } else {
                    hashSet.add(str3);
                }
            }
        }
        List<WxaLiteAppInfo> listZ = z0.r().z();
        if (listZ != null && !listZ.isEmpty()) {
            for (WxaLiteAppInfo wxaLiteAppInfo : listZ) {
                if (!"game".equals(wxaLiteAppInfo.groupId)) {
                    if (!((HashMap) i40.g0.F0).containsKey(wxaLiteAppInfo.appId)) {
                        if (!zEqualsIgnoreCase) {
                            z0.r().l(wxaLiteAppInfo.appId, false, 3, 6000L, null, null);
                        } else if (listAsList.contains(wxaLiteAppInfo.appId)) {
                            hashSet2.add(wxaLiteAppInfo.appId);
                        } else if (z0.r().G(wxaLiteAppInfo.appId)) {
                            hashSet3.add(wxaLiteAppInfo.appId);
                        } else {
                            hashSet.add(wxaLiteAppInfo.appId);
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(hashSet3);
        ArrayList arrayList2 = new ArrayList(hashSet);
        ArrayList arrayList3 = new ArrayList(hashSet2);
        LiteAppReporter liteAppReporter3 = null;
        if (!arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "payAppIdList not empty, do batch", null);
            z0.r().f(arrayList, 60000L, liteAppReporter2);
        } else if (qy1.d.g().j("clicfg_enable_pay_lite_app_force_batch_android", "1", false, true).equals("1")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "payAppIdList empty, do force batch", null);
            z0.r().f(arrayList, 60000L, liteAppReporter2);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "payAppIdList empty, do nothing", null);
        }
        int i17 = 50;
        if (zEqualsIgnoreCase && !arrayList2.isEmpty()) {
            if (zL) {
                arrayList3.addAll(arrayList2);
            } else {
                int i18 = 0;
                for (int i19 = 1; i18 <= arrayList2.size() - i19; i19 = 1) {
                    int size = arrayList2.size() - i18;
                    if (size > i17) {
                        size = i17;
                    }
                    int i26 = i18 + size;
                    List<String> listSubList = arrayList2.subList(i18, i26);
                    z0 z0VarR = z0.r();
                    z0VarR.p();
                    ArrayList arrayList4 = new ArrayList();
                    Object obj = liteAppReporter3;
                    for (String str4 : listSubList) {
                        if (str4.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
                            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = z0.r().s(liteAppReporter3);
                            if (z0VarR.E(wxaLiteAppBaselibInfoS)) {
                                Object r1Var = new r1(z0VarR);
                                String str5 = (wxaLiteAppBaselibInfoS == null || (str2 = wxaLiteAppBaselibInfoS.patchId) == null || str2.isEmpty()) ? "" : wxaLiteAppBaselibInfoS.patchId;
                                hj1.r rVar = new hj1.r();
                                rVar.f262110a = LiteAppCenter.LITE_APP_BASE_LIB;
                                rVar.f262111b = LiteAppCenter.LITE_APP_BASE_LIB;
                                rVar.f262112c = str5;
                                arrayList4.add(rVar);
                                obj = r1Var;
                            }
                        } else {
                            WxaLiteAppInfo wxaLiteAppInfoX = z0VarR.x(str4, liteAppReporter3);
                            if (z0VarR.F(wxaLiteAppInfoX) && z0VarR.m(str4, wxaLiteAppInfoX, false, 3, 60000L, null, null)) {
                                String str6 = (wxaLiteAppInfoX == null || (str = wxaLiteAppInfoX.patchId) == null || str.isEmpty()) ? "" : wxaLiteAppInfoX.patchId;
                                hj1.r rVar2 = new hj1.r();
                                rVar2.f262110a = str4;
                                rVar2.f262111b = str4;
                                rVar2.f262112c = str6;
                                arrayList4.add(rVar2);
                            }
                        }
                    }
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(z0VarR.f135458e);
                    if (arrayList4.isEmpty()) {
                        i16 = i26;
                        liteAppReporter = liteAppReporter3;
                    } else {
                        z0VarR.K(listSubList, ShareConstants.PATCH_DIRECTORY_NAME, true);
                        if (liteAppReporter2 != null) {
                            liteAppReporter2.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE, "Tinker");
                        }
                        hj1.l lVar = (hj1.l) bv4.n0.c(hj1.l.class);
                        i16 = i26;
                        liteAppReporter = liteAppReporter3;
                        b1 b1Var = new b1(z0VarR, concurrentHashMap, obj, listSubList, liteAppReporter2);
                        ((gj1.d) lVar).getClass();
                        gj1.s sVar = (gj1.s) ((hj1.m) bv4.n0.c(hj1.m.class));
                        sVar.requireAccountInitialized();
                        sVar.f247311d.getClass();
                        rg0.j1.d().g(new iy2.d(arrayList4, b1Var));
                    }
                    liteAppReporter3 = liteAppReporter;
                    i18 = i16;
                    i17 = 50;
                }
            }
        }
        if (zEqualsIgnoreCase && !arrayList3.isEmpty()) {
            int i27 = 0;
            while (i27 <= arrayList3.size() - 1) {
                int size2 = arrayList3.size() - i27;
                if (size2 > 50) {
                    size2 = 50;
                }
                int i28 = size2 + i27;
                arrayList3.subList(i27, i28);
                i27 = i28;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ActivateEvent activateEvent = (ActivateEvent) iEvent;
        if (rg0.j1.a()) {
            try {
                n03.t.f307946r.a().h(new JSONObject(), false, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "init in checkerListenr registerProxyService", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppLite.LiteAppCheckerListener", e16, "", new Object[0]);
            }
            if (!activateEvent.f51310g.f212526a) {
                if (rg0.j1.a()) {
                    ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
                    if (f135282d == 0) {
                        f135282d = ((Long) rg0.j1.u().d().m(y2.USERINFO_LITE_APP_UPDATE_LAST_TIME_LONG, 0L)).longValue();
                    }
                    if (f135283e == 0) {
                        f135283e = ((Long) rg0.j1.u().d().m(y2.USERINFO_LITE_APP_CLEAN_LAST_TIME_LONG, 0L)).longValue();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j16 = jCurrentTimeMillis - f135282d;
                    if (j16 >= 86400000 || j16 < 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "It's time to update lite app, duration:%d", Long.valueOf(j16));
                        f135282d = jCurrentTimeMillis;
                        rg0.j1.u().d().x(y2.USERINFO_LITE_APP_UPDATE_LAST_TIME_LONG, Long.valueOf(jCurrentTimeMillis));
                        ((rd5.t0) rd5.t0.f344539d).g(new z(this));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "It's not time to update lite app. please wait %d second", Long.valueOf((86400000 - j16) / 1000));
                    }
                    if (jCurrentTimeMillis - f135283e >= 259200000) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "It's time to clean lite app.", null);
                        f135283e = jCurrentTimeMillis;
                        rg0.j1.u().d().x(y2.USERINFO_LITE_APP_CLEAN_LAST_TIME_LONG, Long.valueOf(jCurrentTimeMillis));
                        ((rd5.t0) rd5.t0.f344539d).g(new a0(this));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLite.LiteAppCheckerListener", "It's not time to clean lite app. please wait %d second", Long.valueOf((86400000 - j16) / 100));
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppLite.LiteAppCheckerListener", "callback fail. account not ready.", null);
                }
            }
        }
        return false;
    }
}
