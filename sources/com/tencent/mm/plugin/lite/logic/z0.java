package com.tencent.mm.plugin.lite.logic;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.gen.DownloadAction;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.OtherAction;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mars.Mars;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.autogen.events.LiteAppPackageUpdateEvent;
import com.tencent.mm.mm7zip.SevenZipUtil;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import com.tencent.mm.plugin.lite.config.LiteAppConfigModel;
import com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.udr.api.BatchCheckParameterModel;
import com.tencent.mm.udr.api.CheckParameterModel;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import dl.ui;
import gl.d4;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dn4;
import wq4.nf5;
import wq4.rg0;
import wq4.xf5;
import wq4.z14;

/* loaded from: classes12.dex */
public class z0 {

    /* renamed from: q */
    public static final String[] f135452q = {"wxalite7b438b4916cd2a37426d5538ac2d3807", "wxalite4868fef42257e6693a564693bd119376", "wxalited4df4810a40b1d9ddc0cbea44d263fd9"};

    /* renamed from: r */
    public static volatile z0 f135453r;

    /* renamed from: c */
    public com.tencent.mm.plugin.lite.api.h f135456c;

    /* renamed from: a */
    public final Object f135454a = new Object();

    /* renamed from: b */
    public final Object f135455b = new Object();

    /* renamed from: d */
    public final ArrayList f135457d = new ArrayList();

    /* renamed from: e */
    public final Map f135458e = new ConcurrentHashMap();

    /* renamed from: f */
    public final Set f135459f = new CopyOnWriteArraySet();

    /* renamed from: g */
    public final Map f135460g = new ConcurrentHashMap();

    /* renamed from: h */
    public final Map f135461h = new ConcurrentHashMap();

    /* renamed from: i */
    public final Map f135462i = new ConcurrentHashMap();

    /* renamed from: j */
    public final Map f135463j = new ConcurrentHashMap();

    /* renamed from: k */
    public final Map f135464k = new ConcurrentHashMap();

    /* renamed from: l */
    public final Map f135465l = new ConcurrentHashMap();

    /* renamed from: m */
    public final Map f135466m = new ConcurrentHashMap();

    /* renamed from: n */
    public final Object f135467n = new Object();

    /* renamed from: o */
    public final Map f135468o = new ConcurrentHashMap();

    /* renamed from: p */
    public final HashMap f135469p = new HashMap();

    public static rg0 B(LinkedList linkedList, hj1.q qVar, LiteAppReporter liteAppReporter) {
        Iterator it = linkedList.iterator();
        xf5 xf5Var = null;
        while (it.hasNext()) {
            xf5 xf5Var2 = (xf5) it.next();
            if (xf5Var2.f414275d != 0 && (xf5Var == null || xf5Var2.f414276e < xf5Var.f414276e)) {
                xf5Var = xf5Var2;
            }
        }
        if (xf5Var == null) {
            return null;
        }
        qVar.f262091d = xf5Var.f414279h;
        qVar.f262092e = xf5Var.f414278g;
        qVar.f262095h = xf5Var.f414277f;
        int i16 = xf5Var.f414275d;
        qVar.f262105r = i16;
        if (liteAppReporter != null) {
            liteAppReporter.logDownload(DownloadAction.LITE_APP_PACKAGE_USE_COMPRESS_ALGORITHM, i16);
        }
        return xf5Var.f414281m;
    }

    public static void a(z0 z0Var, String str, WxaLiteAppInfo wxaLiteAppInfo, int i16) throws JSONException {
        c2 c2Var;
        z1 z1Var;
        WxaLiteAppInfo wxaLiteAppInfoX = wxaLiteAppInfo;
        z0Var.getClass();
        if (i16 != 0 || wxaLiteAppInfoX == null) {
            LiteAppPackageUpdateEvent liteAppPackageUpdateEvent = new LiteAppPackageUpdateEvent();
            ui uiVar = liteAppPackageUpdateEvent.f51817g;
            uiVar.f214252a = false;
            uiVar.f214253b = str;
            liteAppPackageUpdateEvent.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "onUpdateFinishCallback, notifyLiteAppPkgUpdate appId: %s, pkgPath: %s", str, wxaLiteAppInfoX.path);
            LiteAppCenter.notifyLiteAppPkgUpdate(str, wxaLiteAppInfoX.path);
            LiteAppPackageUpdateEvent liteAppPackageUpdateEvent2 = new LiteAppPackageUpdateEvent();
            ui uiVar2 = liteAppPackageUpdateEvent2.f51817g;
            uiVar2.f214252a = true;
            uiVar2.f214253b = str;
            uiVar2.f214254c = wxaLiteAppInfoX.path;
            uiVar2.f214255d = wxaLiteAppInfoX.version;
            liteAppPackageUpdateEvent2.e();
        }
        if (i16 == 0 || i16 == 1) {
            wxaLiteAppInfoX.updateTime = System.currentTimeMillis() / 1000;
            r().T(wxaLiteAppInfoX);
        }
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) z0Var.f135468o;
        for (ArrayList arrayList2 : concurrentHashMap.keySet()) {
            if (arrayList2.contains(str) && (z1Var = (z1) concurrentHashMap.get(arrayList2)) != null) {
                z1Var.f135471a.remove(str);
                if (z1Var.f135471a.isEmpty()) {
                    ((com.tencent.mm.plugin.lite.k0) z1Var.f135472b).a(arrayList2);
                    arrayList.add(arrayList2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            concurrentHashMap.remove((ArrayList) it.next());
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) z0Var.f135458e;
        c2 c2Var2 = (c2) concurrentHashMap2.get(str);
        concurrentHashMap2.remove(str);
        ((ConcurrentHashMap) z0Var.f135460g).remove(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "onUpdateFinishCallback, appId: %s, checkItem: %s", str, c2Var2);
        if (c2Var2 == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - c2Var2.f135297b;
        if (j16 > 10000 || j16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "Download liteapp exception fail errCode=%d start=%d now=%d", Integer.valueOf(i16), Long.valueOf(c2Var2.f135297b), Long.valueOf(jCurrentTimeMillis));
        }
        long j17 = c2Var2.f135297b;
        long j18 = jCurrentTimeMillis - j17;
        long j19 = c2Var2.f135300e;
        long j26 = j19 - j17;
        long j27 = c2Var2.f135301f;
        z0Var.M(i16, str, j18, j26, j27 - j19, jCurrentTimeMillis - j27, c2Var2.f135299d);
        if (c2Var2.f135298c == null || jCurrentTimeMillis - c2Var2.f135296a > c2Var2.f135303h) {
            return;
        }
        if (c2Var2.f135302g && i16 == 8 && wxaLiteAppInfoX == null) {
            c2Var = c2Var2;
            wxaLiteAppInfoX = z0Var.x(str, null);
        } else {
            c2Var = c2Var2;
        }
        if (wxaLiteAppInfoX == null) {
            c2Var.f135298c.fail(str, i16);
        } else {
            c2Var.f135298c.success(wxaLiteAppInfoX, i16);
        }
        c2Var.f135298c = null;
    }

    public static void b(z0 z0Var, List list, List list2, List list3, List list4, String str, LiteAppReporter liteAppReporter) {
        z0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "onBatchCheckReport start, appIds: %s, updateAppIds: %s, noUpdateAppIds: %s, errorAppIds: %s", list.toString(), list2.toString(), list3.toString(), list4.toString());
        if (liteAppReporter == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            while (true) {
                sb6.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                } else {
                    sb6.append((CharSequence) "+");
                }
            }
        }
        map.put("appIds", sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        Iterator it5 = list2.iterator();
        if (it5.hasNext()) {
            while (true) {
                sb7.append((CharSequence) it5.next());
                if (!it5.hasNext()) {
                    break;
                } else {
                    sb7.append((CharSequence) "+");
                }
            }
        }
        map.put("updateAppIds", sb7.toString());
        StringBuilder sb8 = new StringBuilder();
        Iterator it6 = list3.iterator();
        if (it6.hasNext()) {
            while (true) {
                sb8.append((CharSequence) it6.next());
                if (!it6.hasNext()) {
                    break;
                } else {
                    sb8.append((CharSequence) "+");
                }
            }
        }
        map.put("noUpdateAppIds", sb8.toString());
        StringBuilder sb9 = new StringBuilder();
        Iterator it7 = list4.iterator();
        if (it7.hasNext()) {
            while (true) {
                sb9.append((CharSequence) it7.next());
                if (!it7.hasNext()) {
                    break;
                } else {
                    sb9.append((CharSequence) "+");
                }
            }
        }
        map.put("errorAppIds", sb9.toString());
        if (list4.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp batch checkUpdate success but not all appids got updates, errorAppIds: %s", list4.toString());
            liteAppReporter.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE_FAILED, str, map);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp batch checkUpdate success and got updates, updateAppIds: %s, noUpdateAppIds: %s", list2.toString(), list3.toString());
            liteAppReporter.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE_SUCCESS, str, map);
        }
    }

    public static void c(z0 z0Var, String str, WxaLiteAppInfo wxaLiteAppInfo, nf5 nf5Var, LiteAppReporter liteAppReporter) {
        LinkedList linkedList;
        z0Var.getClass();
        if (nf5Var == null || (linkedList = nf5Var.f405631d) == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate success but got no update, appId: %s", str);
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_NO_NEED, "PayDevops");
            }
            com.tencent.mm.plugin.lite.api.h hVar = z0Var.f135456c;
            if (hVar == null || wxaLiteAppInfo == null) {
                return;
            }
            ((v1) hVar).success(wxaLiteAppInfo, 1);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate success and got update, appId: %s, resourceList size: %d", str, Integer.valueOf(linkedList.size()));
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_SUCCESS, "PayDevops");
        }
        c2 c2Var = (c2) ((ConcurrentHashMap) z0Var.f135458e).get(str);
        if (c2Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c2Var.f135300e = jCurrentTimeMillis;
            c2Var.f135301f = jCurrentTimeMillis;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            dn4 dn4Var = (dn4) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate success, got update, appId: %s, resourceName: %s, version: %d, size: %d, md5: %s, url: %s, createTime: %d", str, dn4Var.f397449e, Integer.valueOf(dn4Var.f397450f), Integer.valueOf(dn4Var.f397451g), dn4Var.f397452h, dn4Var.f397453i, Integer.valueOf(dn4Var.f397454m));
            hj1.q qVar = new hj1.q();
            qVar.f262088a = str;
            qVar.f262101n = dn4Var.f397449e;
            qVar.f262102o = dn4Var.f397450f;
            qVar.f262095h = dn4Var.f397451g;
            qVar.f262092e = dn4Var.f397452h;
            qVar.f262091d = dn4Var.f397453i;
            qVar.f262093f = "";
            qVar.f262094g = "";
            qVar.f262107t = 2;
            qVar.f262108u = false;
            qVar.f262109v = false;
            if (c2Var != null) {
                qVar.f262103p = c2Var.f135299d;
            }
            if (qy1.d.g().l("clicfg_enable_pay_lite_app_backup_download_android", false, true, true)) {
                LinkedList linkedList2 = dn4Var.f397458q;
                if (!ue.c.a(linkedList2)) {
                    Iterator it5 = linkedList2.iterator();
                    xf5 xf5Var = null;
                    while (it5.hasNext()) {
                        xf5 xf5Var2 = (xf5) it5.next();
                        if (xf5Var2.f414275d != 0 && (xf5Var == null || xf5Var2.f414276e < xf5Var.f414276e)) {
                            xf5Var = xf5Var2;
                        }
                    }
                    if (xf5Var != null) {
                        rg0 rg0Var = xf5Var.f414281m;
                        hj1.o oVar = new hj1.o(xf5Var.f414275d, xf5Var.f414276e, xf5Var.f414278g, xf5Var.f414279h, xf5Var.f414277f, new hj1.c(rg0Var.f409041d, Base64.decode(rg0Var.f409044g, 0), Base64.decode(rg0Var.f409043f, 0), Base64.decode(rg0Var.f409042e, 0), q(dn4Var).getBytes(StandardCharsets.UTF_8)));
                        if (liteAppReporter != null) {
                            liteAppReporter.logDownload(DownloadAction.LITE_APP_PACKAGE_HAS_BACKUP_ROUTE_INFO);
                        }
                        qVar.f262106s = oVar;
                        qVar.f262109v = true;
                    }
                }
                ((ConcurrentHashMap) z0Var.f135465l).put(str, qVar);
            }
            qVar.f262105r = 0;
            rg0 rg0Var2 = dn4Var.f397455n;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_pay_lite_app_open_pkg_compress_android, false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp pkg abtest is enable compress, appId: %s", str);
                LinkedList linkedList3 = dn4Var.f397457p;
                if (!ue.c.a(linkedList3)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "onPayCheckSuccess has version meta data", null);
                    rg0 rg0VarB = B(linkedList3, qVar, liteAppReporter);
                    if (rg0VarB != null) {
                        if (liteAppReporter != null) {
                            liteAppReporter.logDownload(DownloadAction.LITE_APP_PACKAGE_COMPRESS_INFO, dn4Var.f397451g - qVar.f262095h);
                        }
                        rg0Var2 = rg0VarB;
                    }
                }
            }
            if (rg0Var2 != null) {
                qVar.f262104q = new hj1.c(rg0Var2.f409041d, Base64.decode(rg0Var2.f409044g, 0), Base64.decode(rg0Var2.f409043f, 0), Base64.decode(rg0Var2.f409042e, 0), q(dn4Var).getBytes(StandardCharsets.UTF_8));
            }
            y0.INSTANCE.b(qVar, "release", c2Var, liteAppReporter, z0Var.f135456c);
        }
    }

    public static void d(z0 z0Var, String str, int i16, int i17, String str2, LiteAppReporter liteAppReporter) {
        if (liteAppReporter != null) {
            z0Var.getClass();
            liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_FAILED, "PayDevops", i17);
        }
        com.tencent.mm.plugin.lite.api.h hVar = z0Var.f135456c;
        if (hVar != null) {
            ((v1) hVar).fail(str, 2);
        }
    }

    public static void e(z0 z0Var, ArrayList arrayList, com.tencent.mm.plugin.lite.api.e eVar, String str) throws JSONException {
        WxaLiteAppInfo wxaLiteAppInfoX = z0Var.x(str, null);
        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, FlattProperty.PROC_MM);
        Map map = z0Var.f135468o;
        if (wxUdrResourceMa == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "batchCheck udr resource is null, appId: %s", str);
            if (eVar != null) {
                ((com.tencent.mm.plugin.lite.k0) eVar).a(arrayList);
            }
            ((ConcurrentHashMap) map).remove(arrayList);
            return;
        }
        if (wxaLiteAppInfoX != null && wxaLiteAppInfoX.iLinkVersion == wxUdrResourceMa.version) {
            if (eVar != null) {
                ((com.tencent.mm.plugin.lite.k0) eVar).a(arrayList);
            }
            ((ConcurrentHashMap) map).remove(arrayList);
        } else {
            Object[] objArr = new Object[3];
            objArr[0] = str;
            objArr[1] = Integer.valueOf(wxUdrResourceMa.version);
            objArr[2] = Integer.valueOf(wxaLiteAppInfoX != null ? wxaLiteAppInfoX.iLinkVersion : 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp resource not exists, need update. resource version: %d, item version: %d", objArr);
            z0Var.H(wxUdrResourceMa);
        }
    }

    public static String q(dn4 dn4Var) {
        return "project_id=" + dn4Var.f397448d + "&resource_name=" + dn4Var.f397449e + "&encrypt_algorithm=" + dn4Var.f397455n.f409041d;
    }

    public static z0 r() {
        if (f135453r == null) {
            synchronized (z0.class) {
                if (f135453r == null) {
                    f135453r = new z0();
                    f135453r.C();
                    z0 z0Var = f135453r;
                    z0Var.getClass();
                    ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new n1(z0Var));
                }
            }
        }
        return f135453r;
    }

    public void A(String str, LiteAppReporter liteAppReporter) throws Throwable {
        Bundle bundleA;
        try {
            bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLiteAppInfo", str, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "handleCheckSumFail null == bundle, appId:" + str, null);
        } else {
            bundleA.setClassLoader(WxaLiteAppInfo.class.getClassLoader());
            J((WxaLiteAppInfo) bundleA.getParcelable(WxaLiteAppInfo.KEY_LITE_APP));
        }
        if (x8.K0(str) ? false : this.f135457d.contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "bundle liteapp recopy" + str, null);
            n(str, liteAppReporter);
        }
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE);
        }
        l(str, false, 2, 0L, liteAppReporter, new j1(this, liteAppReporter));
    }

    public final void C() {
        HashMap<String, LiteAppConfigModel> allConfigModel;
        Set set = this.f135459f;
        ((CopyOnWriteArraySet) set).add(LiteAppCenter.LITE_APP_BASE_LIB);
        ((CopyOnWriteArraySet) set).add(LiteAppConfigMgr.LITE_APP_GLOBAL_CONFIG);
        ((CopyOnWriteArraySet) set).add("wxalite");
        String[] strArr = {"wxalite2ceddca8b296458a527661862c5664b2", "wxalite7b438b4916cd2a37426d5538ac2d3807", "wxalitecd3434f9a28b4db218f4730961d39d55", "wxalite1af500fa066e5b60505c414cd42cacbc", "wxalitee3496ed66c0cfe06db0edfa2dbd8f4a2", "wxaliteb6acd493f7e02b17d6b805ccf970be5b", "wxalite70a1e8c60370e23abcc1bde4e2c32f6f", "wxalite0c45e912005759856ea55eb382e8c509", "wxalite2fd372f050eecd471a4392786dfae78c", "wxalite7f2b757eb3c356d7b3d4291ded2f7743"};
        for (int i16 = 0; i16 < 10; i16++) {
            String str = strArr[i16];
            if (!G(str)) {
                ((CopyOnWriteArraySet) set).add(str);
            }
        }
        if (a3.q() && (allConfigModel = LiteAppConfigMgr.getInstance().getAllConfigModel()) != null) {
            for (String str2 : allConfigModel.keySet()) {
                LiteAppConfigModel liteAppConfigModel = allConfigModel.get(str2);
                if (liteAppConfigModel != null && liteAppConfigModel.globalUpdate) {
                    ((CopyOnWriteArraySet) set).add(str2);
                }
            }
        }
        List<WxaLiteAppInfo> listZ = r().z();
        if (listZ == null || listZ.isEmpty()) {
            return;
        }
        for (WxaLiteAppInfo wxaLiteAppInfo : listZ) {
            String str3 = wxaLiteAppInfo.appId;
            if (str3 != null && !"null".equals(str3) && !wxaLiteAppInfo.appId.isEmpty() && !"game".equals(wxaLiteAppInfo.groupId)) {
                if (!((HashMap) i40.g0.F0).containsKey(wxaLiteAppInfo.appId) && !G(wxaLiteAppInfo.appId)) {
                    ((CopyOnWriteArraySet) set).add(wxaLiteAppInfo.appId);
                }
            }
        }
    }

    public boolean D(String str, boolean z16) {
        String str2 = String.format("clicfg_liteapp_%s_enable", str);
        if (!a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "can no get 'isLiteAppOpen' value when is no mm process.", null);
            return false;
        }
        boolean zEqualsIgnoreCase = qy1.d.g().j(str2, xn.a.b(f135452q, str) ? "0" : "1", false, true).equalsIgnoreCase("1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "isLiteAppOpen appId%s enable:%b", str, Boolean.valueOf(zEqualsIgnoreCase));
        return zEqualsIgnoreCase;
    }

    public final boolean E(WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo) {
        if (wxaLiteAppBaselibInfo == null) {
            return true;
        }
        int iM = r4.H("liteapp_expire_time").m(LiteAppCenter.LITE_APP_BASE_LIB);
        if (iM == 0) {
            iM = 259200;
        }
        return !wxaLiteAppBaselibInfo.isDebug() || (System.currentTimeMillis() / 1000) - wxaLiteAppBaselibInfo.updateTime >= ((long) iM);
    }

    public final boolean F(WxaLiteAppInfo wxaLiteAppInfo) {
        if (wxaLiteAppInfo == null) {
            return true;
        }
        int iM = r4.H("liteapp_expire_time").m(wxaLiteAppInfo.appId);
        if (iM == 0) {
            iM = 86400;
        }
        return !wxaLiteAppInfo.isDebug() || (System.currentTimeMillis() / 1000) - wxaLiteAppInfo.updateTime >= ((long) iM);
    }

    public boolean G(String str) {
        return str != null && str.endsWith("@pay");
    }

    public void H(WxUdrResource wxUdrResource) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcessFromUDRCheck, resource: %s", wxUdrResource.toString());
        if (!wxUdrResource.f184879e.equals(FlattProperty.PROC_MM)) {
            if (!wxUdrResource.f184879e.equals("config")) {
                if (wxUdrResource.f184879e.equals("engineConfig")) {
                    LiteAppConfigInfo liteAppConfigInfo = new LiteAppConfigInfo();
                    liteAppConfigInfo.field_appId = "engineConfig";
                    liteAppConfigInfo.field_md5 = wxUdrResource.f184882h;
                    liteAppConfigInfo.field_iLinkVersion = wxUdrResource.getVersion();
                    liteAppConfigInfo.field_signatureKey = wxUdrResource.getSignatureKey();
                    liteAppConfigInfo.field_updateTime = System.currentTimeMillis() / 1000;
                    String strC = p2.c("engineConfig", "", wxUdrResource.f184882h);
                    if (w6.k(strC)) {
                        w6.h(strC);
                    }
                    w6.c(wxUdrResource.f184884m, strC);
                    liteAppConfigInfo.field_dynamicConfigPath = strC;
                    LiteAppConfigMgr.getInstance().insertLiteAppConfigInfo(liteAppConfigInfo);
                    return;
                }
                return;
            }
            LiteAppConfigInfo liteAppConfigInfo2 = new LiteAppConfigInfo();
            liteAppConfigInfo2.field_appId = wxUdrResource.f184878d;
            liteAppConfigInfo2.field_md5 = wxUdrResource.f184882h;
            liteAppConfigInfo2.field_iLinkVersion = wxUdrResource.getVersion();
            liteAppConfigInfo2.field_signatureKey = wxUdrResource.getSignatureKey();
            liteAppConfigInfo2.field_updateTime = System.currentTimeMillis() / 1000;
            String strC2 = p2.c(wxUdrResource.f184878d, "", wxUdrResource.f184882h);
            if (w6.k(strC2)) {
                w6.h(strC2);
            }
            w6.c(wxUdrResource.f184884m, strC2);
            liteAppConfigInfo2.field_dynamicConfigPath = strC2;
            LiteAppConfigMgr.getInstance().insertLiteAppConfigInfo(liteAppConfigInfo2);
            if (wxUdrResource.f184878d.equals(LiteAppConfigMgr.LITE_APP_GLOBAL_CONFIG)) {
                LiteAppConfigMgr.getInstance().mergeGlobalConfig();
                return;
            } else {
                LiteAppConfigMgr.getInstance().mergeConfig(wxUdrResource.f184878d);
                return;
            }
        }
        if (wxUdrResource.f184878d.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoT = t(null);
            int iM = r4.H("liteapp_expire_time").m(LiteAppCenter.LITE_APP_BASE_LIB);
            if (iM == 0) {
                iM = 259200;
            }
            if (x8.K0(wxUdrResource.getSpecifiedExtInfo()) && wxUdrResource.getType() != 1 && wxaLiteAppBaselibInfoT != null && wxaLiteAppBaselibInfoT.isDebug() && (System.currentTimeMillis() / 1000) - wxaLiteAppBaselibInfoT.updateTime < iM) {
                com.tencent.mm.plugin.lite.api.f fVar = (com.tencent.mm.plugin.lite.api.f) ((ConcurrentHashMap) this.f135462i).get(LiteAppCenter.LITE_APP_BASE_LIB);
                ((ConcurrentHashMap) this.f135462i).remove(LiteAppCenter.LITE_APP_BASE_LIB);
                if (fVar != null) {
                    fVar.b(wxaLiteAppBaselibInfoT, 1);
                    return;
                }
                return;
            }
        } else {
            WxaLiteAppInfo wxaLiteAppInfoW = w(wxUdrResource.f184878d);
            int iM2 = r4.H("liteapp_expire_time").m(wxUdrResource.f184878d);
            if (iM2 == 0) {
                iM2 = 86400;
            }
            if (x8.K0(wxUdrResource.getSpecifiedExtInfo()) && wxUdrResource.getType() != 1 && wxaLiteAppInfoW != null && wxaLiteAppInfoW.isDebug() && (System.currentTimeMillis() / 1000) - wxaLiteAppInfoW.updateTime < iM2) {
                com.tencent.mm.plugin.lite.api.h hVar = this.f135456c;
                if (hVar != null) {
                    ((v1) hVar).success(wxaLiteAppInfoW, 1);
                    return;
                }
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c2 c2Var = (c2) ((ConcurrentHashMap) this.f135458e).get(wxUdrResource.f184878d);
        if (c2Var != null) {
            c2Var.f135301f = jCurrentTimeMillis;
        }
        LiteAppReporter liteAppReporter = (LiteAppReporter) ((ConcurrentHashMap) this.f135460g).get(wxUdrResource.f184878d);
        if (liteAppReporter != null) {
            ((ConcurrentHashMap) this.f135460g).remove(wxUdrResource.f184878d);
            liteAppReporter.logDownload(wxUdrResource.f184878d.equals(LiteAppCenter.LITE_APP_BASE_LIB) ? DownloadAction.DOWNLOAD_BASE_LIBRARY_SUCCESS : DownloadAction.DOWNLOAD_PACKAGE_SUCCESS, wxUdrResource.getVersion());
        }
        if (liteAppReporter != null) {
            liteAppReporter.logDownload(wxUdrResource.f184878d.equals(LiteAppCenter.LITE_APP_BASE_LIB) ? DownloadAction.CHECK_BASE_LIBRARY_MD5 : DownloadAction.CHECK_PACKAGE_MD5);
        }
        String strE = rj.k.e(wxUdrResource.f184884m);
        if (!wxUdrResource.f184882h.equals(strE)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "postProcess check pkg MD5 failed, appId: %s, nodeMd5: %s, fileMd5: %s", wxUdrResource.f184878d, wxUdrResource.f184882h, strE);
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(wxUdrResource.f184878d.equals(LiteAppCenter.LITE_APP_BASE_LIB) ? DownloadAction.CHECK_BASE_LIBRARY_MD5_FAILED : DownloadAction.CHECK_PACKAGE_MD5_FAILED);
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.e(20752, "1", true, true);
            g0Var.B(1293L, 98L, 1L);
            if (!wxUdrResource.f184878d.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
                com.tencent.mm.plugin.lite.api.h hVar2 = this.f135456c;
                if (hVar2 != null) {
                    ((v1) hVar2).fail(wxUdrResource.f184878d, 3);
                    return;
                }
                return;
            }
            com.tencent.mm.plugin.lite.api.f fVar2 = (com.tencent.mm.plugin.lite.api.f) ((ConcurrentHashMap) this.f135462i).get(LiteAppCenter.LITE_APP_BASE_LIB);
            ((ConcurrentHashMap) this.f135462i).remove(LiteAppCenter.LITE_APP_BASE_LIB);
            if (fVar2 != null) {
                fVar2.a(3);
                return;
            }
            return;
        }
        if (liteAppReporter != null) {
            liteAppReporter.logDownload(wxUdrResource.f184878d.equals(LiteAppCenter.LITE_APP_BASE_LIB) ? DownloadAction.CHECK_BASE_LIBRARY_MD5_SUCCESS : DownloadAction.CHECK_PACKAGE_MD5_SUCCESS);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess check pkg MD5 success, checkMD5Time:%d, finishDownloadTime:%d, check md5 cost time: %d", Long.valueOf(jCurrentTimeMillis2), Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.B(1293L, 94L, 1L);
        if (wxUdrResource.f184878d.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
            com.tencent.mm.plugin.lite.api.f fVarO = (com.tencent.mm.plugin.lite.api.f) ((ConcurrentHashMap) this.f135462i).get(wxUdrResource.f184878d);
            ((ConcurrentHashMap) this.f135462i).remove(wxUdrResource.f184878d);
            if (fVarO == null) {
                fVarO = o();
            }
            com.tencent.mm.plugin.lite.api.f fVar3 = fVarO;
            String str = z2.f184813c + "/baselib/tmp";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess download appId:%s success. path: %s, tmpDir: %s, version: %d", wxUdrResource.f184878d, wxUdrResource.f184884m, str, Integer.valueOf(wxUdrResource.getVersion()));
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
            com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.UNZIP_BASE_LIBRARY);
            }
            if (w6.R(w6.i(wxUdrResource.f184884m, false), str) < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "postProcess unzip baselib failed, appId: %s, saveFilePath: %s, tmpDir: %s", wxUdrResource.f184878d, wxUdrResource.f184884m, str);
                if (liteAppReporter != null) {
                    liteAppReporter.logDownload(DownloadAction.UNZIP_BASE_LIBRARY_FAILED);
                }
                g0Var2.e(20752, "1", true, true);
                g0Var2.B(1293L, 98L, 1L);
                fVar3.a(6);
                return;
            }
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.UNZIP_BASE_LIBRARY_SUCCESS);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess unzip baselib success, appId: %s, saveFilePath: %s, dir: %s", wxUdrResource.f184878d, wxUdrResource.f184884m, str);
            String strI = w6.i(str, false);
            com.tencent.mm.plugin.lite.w.initLib();
            String baseLibVersionByPath = LiteAppCenter.getBaseLibVersionByPath(strI);
            String str3 = baseLibVersionByPath.split("\\.")[0];
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess LiteApp baselib version: %s, majorVersion: %s", baseLibVersionByPath, str3);
            if (x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "postProcess majorVersion error, appId: %s", wxUdrResource.f184878d);
                fVar3.a(6);
                return;
            }
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoV = r().v(str3);
            if (x8.K0(wxUdrResource.getSpecifiedExtInfo()) && wxUdrResource.getType() != 1 && wxaLiteAppBaselibInfoV != null && !x8.K0(wxaLiteAppBaselibInfoV.f27544md5) && wxaLiteAppBaselibInfoV.f27544md5.equals(wxUdrResource.f184882h) && wxaLiteAppBaselibInfoV.iLinkVersion == wxUdrResource.getVersion()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteApp.LiteAppLogic", "postProcess appId:%s, same md5:%s, resource version: %d, file path:%s", wxUdrResource.f184878d, wxUdrResource.f184882h, Integer.valueOf(wxUdrResource.getVersion()), wxUdrResource.f184884m);
                tc.k.a(str);
                fVar3.b(wxaLiteAppBaselibInfoV, 0);
                return;
            }
            String strB = p2.b(str3, "", wxUdrResource.f184882h);
            if (w6.k(strB)) {
                w6.g(strB, true);
            }
            w6.v(strB);
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.MOVE_BASE_LIBRARY);
            }
            boolean zW = w6.w(str, strB);
            tc.k.a(str);
            if (!zW) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "postProcess copy baselib failed, appId: %s, tmpDir: %s, dir: %s", wxUdrResource.f184878d, str, strB);
                if (liteAppReporter != null) {
                    liteAppReporter.logDownload(DownloadAction.MOVE_BASE_LIBRARY_FAILED);
                }
                g0Var2.e(20752, "1", true, true);
                g0Var2.B(1293L, 98L, 1L);
                fVar3.a(6);
                return;
            }
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.MOVE_BASE_LIBRARY_SUCCESS);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess copy baselib success, appId: %s, tmpDir: %s, dir: %s", wxUdrResource.f184878d, str, strB);
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.UPDATE_LOCAL_BASE_LIBRARY_INFO, wxUdrResource.getVersion());
            }
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = new WxaLiteAppBaselibInfo();
            wxaLiteAppBaselibInfo.majorVersion = str3;
            wxaLiteAppBaselibInfo.path = w6.i(strB, false);
            wxaLiteAppBaselibInfo.signatureKey = wxUdrResource.getSignatureKey();
            wxaLiteAppBaselibInfo.type = "release";
            if (wxUdrResource.getType() == 1) {
                wxaLiteAppBaselibInfo.type = "debug";
            } else if (wxUdrResource.getType() == 0) {
                wxaLiteAppBaselibInfo.type = "release";
            }
            wxaLiteAppBaselibInfo.updateTime = System.currentTimeMillis() / 1000;
            wxaLiteAppBaselibInfo.patchId = "";
            wxaLiteAppBaselibInfo.f27544md5 = wxUdrResource.f184882h;
            wxaLiteAppBaselibInfo.iLinkVersion = wxUdrResource.getVersion();
            wxaLiteAppBaselibInfo.version = baseLibVersionByPath;
            try {
                r().S(wxaLiteAppBaselibInfo);
                fVar3.b(wxaLiteAppBaselibInfo, 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "postProcess update local baselib info failed, appId: %s", wxUdrResource.f184878d);
                com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var3.B(1293L, 98L, 1L);
                g0Var3.e(20752, "2", true, true);
                if (liteAppReporter != null) {
                    liteAppReporter.logDownload(DownloadAction.UPDATE_LOCAL_BASE_LIBRARY_INFO_FAILED, wxUdrResource.getVersion());
                }
                fVar3.a(7);
            }
            if (liteAppReporter != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, wxaLiteAppBaselibInfo.version);
                liteAppReporter.setVersion(wxaLiteAppBaselibInfo.version);
                liteAppReporter.logDownload(DownloadAction.UPDATE_LOCAL_BASE_LIBRARY_INFO_SUCCESS, wxUdrResource.getVersion(), map);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess update local baselib info success, appId: %s, version: %s", wxUdrResource.f184878d, baseLibVersionByPath);
            if (wxUdrResource.getType() == 1) {
                ((rd5.t0) rd5.t0.f344539d).B(new z0$$a());
                return;
            }
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoW2 = r().w(wxUdrResource.f184878d);
        if (x8.K0(wxUdrResource.getSpecifiedExtInfo()) && wxUdrResource.getType() != 1 && wxaLiteAppInfoW2 != null && !x8.K0(wxaLiteAppInfoW2.f27545md5) && wxaLiteAppInfoW2.f27545md5.equals(wxUdrResource.f184882h) && wxaLiteAppInfoW2.iLinkVersion == wxUdrResource.getVersion()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteApp.LiteAppLogic", "appId:%s, same md5:%s, resource version: %d, file path:%s", wxUdrResource.f184878d, wxUdrResource.f184882h, Integer.valueOf(wxUdrResource.getVersion()), wxUdrResource.f184884m);
            if (((ConcurrentHashMap) this.f135464k).containsKey(wxUdrResource.f184878d) && !((List) ((ConcurrentHashMap) this.f135464k).get(wxUdrResource.f184878d)).isEmpty()) {
                ((ConcurrentHashMap) this.f135463j).put(wxUdrResource.f184878d, wxaLiteAppInfoW2);
                return;
            }
            com.tencent.mm.plugin.lite.api.h hVar3 = this.f135456c;
            if (hVar3 != null) {
                ((v1) hVar3).success(wxaLiteAppInfoW2, 0);
            }
            k(wxUdrResource.f184878d);
            return;
        }
        String liteAppVersion = "";
        if (wxUdrResource.getF184896y() != null && !wxUdrResource.getF184896y().isEmpty()) {
            liteAppVersion = j(wxUdrResource.f184878d, wxUdrResource.getF184896y());
        }
        synchronized (this.f135454a) {
            String strD = p2.d(wxUdrResource.f184878d, "", wxUdrResource.f184882h);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess appId:%s. path:%s, dir:%s, version:%d", wxUdrResource.f184878d, wxUdrResource.f184884m, strD, Integer.valueOf(wxUdrResource.getVersion()));
            if (w6.k(strD)) {
                w6.g(strD, true);
            }
            w6.v(strD);
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.UNZIP_PACKAGE);
            }
            int iR = w6.R(w6.i(wxUdrResource.f184884m, false), strD);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (iR < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "postProcess unzip pkg failed, appId: %s, saveFilePath: %s, dir: %s", wxUdrResource.f184878d, wxUdrResource.f184884m, strD);
                g0Var2.e(20752, "1", true, true);
                g0Var2.B(1293L, 98L, 1L);
                if (liteAppReporter != null) {
                    liteAppReporter.logDownload(DownloadAction.UNZIP_PACKAGE_FAILED);
                }
                com.tencent.mm.plugin.lite.api.h hVar4 = this.f135456c;
                if (hVar4 != null) {
                    ((v1) hVar4).fail(wxUdrResource.f184878d, 6);
                }
                return;
            }
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.UNZIP_PACKAGE_SUCCESS);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess unzip pkg success, appId: %s, saveFilePath: %s, dir: %s, unzipTime:%d, unzip pkg cost time: %d", wxUdrResource.f184878d, wxUdrResource.f184884m, strD, Long.valueOf(jCurrentTimeMillis3), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
            if (liteAppReporter != null) {
                liteAppReporter.logDownload(DownloadAction.UPDATE_LOCAL_PACKAGE_INFO, wxUdrResource.getVersion());
            }
            if (liteAppVersion.isEmpty()) {
                liteAppVersion = LiteAppCenter.getLiteAppVersion(strD, wxUdrResource.f184878d, wxUdrResource.getSignatureKey());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess LiteApp version: %s", liteAppVersion);
            WxaLiteAppInfo wxaLiteAppInfo = new WxaLiteAppInfo();
            wxaLiteAppInfo.appId = wxUdrResource.f184878d;
            wxaLiteAppInfo.path = strD;
            wxaLiteAppInfo.signatureKey = wxUdrResource.getSignatureKey();
            wxaLiteAppInfo.type = "release";
            if (wxUdrResource.getType() == 1) {
                wxaLiteAppInfo.type = "debug";
            } else if (wxUdrResource.getType() == 0) {
                wxaLiteAppInfo.type = "release";
            }
            wxaLiteAppInfo.updateTime = System.currentTimeMillis() / 1000;
            wxaLiteAppInfo.patchId = "";
            wxaLiteAppInfo.f27545md5 = wxUdrResource.f184882h;
            wxaLiteAppInfo.iLinkVersion = wxUdrResource.getVersion();
            wxaLiteAppInfo.version = liteAppVersion;
            try {
                r().T(wxaLiteAppInfo);
                if (liteAppReporter != null) {
                    HashMap<String, String> map2 = new HashMap<>();
                    map2.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, wxaLiteAppInfo.version);
                    liteAppReporter.setVersion(wxaLiteAppInfo.version);
                    liteAppReporter.logDownload(DownloadAction.UPDATE_LOCAL_PACKAGE_INFO_SUCCESS, wxUdrResource.getVersion(), map2);
                }
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "postProcess update local pkg info success, appId: %s, version: %s. updateDbTime:%d, unzipTime:%d, update db cost time: %d", wxUdrResource.f184878d, liteAppVersion, Long.valueOf(jCurrentTimeMillis4), Long.valueOf(jCurrentTimeMillis3), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3));
                if (!((ConcurrentHashMap) this.f135464k).containsKey(wxUdrResource.f184878d) || ((List) ((ConcurrentHashMap) this.f135464k).get(wxUdrResource.f184878d)).isEmpty()) {
                    com.tencent.mm.plugin.lite.api.h hVar5 = this.f135456c;
                    if (hVar5 != null) {
                        ((v1) hVar5).success(wxaLiteAppInfo, 0);
                    }
                } else {
                    ((ConcurrentHashMap) this.f135463j).put(wxUdrResource.f184878d, wxaLiteAppInfo);
                }
                k(wxUdrResource.f184878d);
                LiteAppConfigMgr.getInstance().mergeConfig(wxUdrResource.f184878d);
                if (!x8.K0(wxUdrResource.getSpecifiedExtInfo())) {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(Base64.decode(wxUdrResource.getSpecifiedExtInfo(), 0)));
                        if ("openLiteApp".equals(jSONObject.optString("action"))) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                            String strOptString = jSONObjectOptJSONObject.optString("appId");
                            String strOptString2 = jSONObjectOptJSONObject.optString(WxaLiteAppInfo.KEY_PAGE);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("query");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            Bundle bundle = new Bundle();
                            bundle.putString("appId", strOptString);
                            if (!x8.K0(strOptString2)) {
                                bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, strOptString2);
                            }
                            bundle.putString("query", jSONObjectOptJSONObject2.toString());
                            bundle.putBoolean("withDownloadLoading", false);
                            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("debugInfo");
                            if (jSONObjectOptJSONObject3 != null) {
                                bundle.putString("qr_url_query_string", "debug=" + jSONObjectOptJSONObject3.optString("debug", "") + "&debugSvr=" + jSONObjectOptJSONObject3.optString("debugSvr", ""));
                            }
                            LiteAppCenter.releaseKeepAlive(strOptString);
                            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(a3.b(), bundle, false, false, new u1(this));
                        }
                    } catch (JSONException e17) {
                        com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.LiteApp.LiteAppLogic", e17.toString());
                    }
                }
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e18, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "postProcess update local pkg info failed, appId: %s, err: %s", wxUdrResource.f184878d, e18.toString());
                if (liteAppReporter != null) {
                    liteAppReporter.logDownload(DownloadAction.UPDATE_LOCAL_PACKAGE_INFO_FAILED, wxUdrResource.getVersion());
                }
                com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var4.B(1293L, 98L, 1L);
                g0Var4.e(20752, "2", true, true);
                com.tencent.mm.plugin.lite.api.h hVar6 = this.f135456c;
                if (hVar6 != null) {
                    ((v1) hVar6).fail(wxUdrResource.f184878d, 7);
                }
            }
        }
    }

    public void I(WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo) {
        String strB = p2.b(wxaLiteAppBaselibInfo.majorVersion, wxaLiteAppBaselibInfo.patchId, wxaLiteAppBaselibInfo.f27544md5);
        z7 z7VarA = z7.a(strB);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            tc.k.a(w6.i(strB, false));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteApp.LiteAppLogic", "baselib file don't exist.", null);
        }
        try {
            com.tencent.mm.plugin.lite.storage.n.a("removeLiteAppBaselibInfo", wxaLiteAppBaselibInfo.majorVersion, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
        }
    }

    public void J(WxaLiteAppInfo wxaLiteAppInfo) {
        String strD = p2.d(wxaLiteAppInfo.appId, wxaLiteAppInfo.patchId, wxaLiteAppInfo.f27545md5);
        z7 z7VarA = z7.a(strD);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            tc.k.a(w6.i(strD, false));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteApp.LiteAppLogic", "app file don't exist.", null);
        }
        try {
            com.tencent.mm.plugin.lite.storage.n.a("removeLiteAppInfo", wxaLiteAppInfo.appId, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
        }
    }

    public final void K(List list, String str, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "reportCheckLiteApp: " + list + ", type: " + str + ", isBatch: " + z16, null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appIds", list);
            jSONObject.put("type", str);
            jSONObject.put("isBatch", z16);
            jSONObject.toString().replaceAll(",", ";");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
        }
    }

    public void L(String str, boolean z16, boolean z17, int i16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "reportOpenLiteApp %s switchClose=%b withPkg=%b type=%d", str, Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i16));
    }

    public void M(int i16, String str, long j16, long j17, long j18, long j19, int i17) throws JSONException {
        if (i16 == 1 || i16 == 8 || i16 == 2) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", str);
            jSONObject.put("errCode", i16);
            jSONObject.put("time", j16);
            jSONObject.put("checkTime", j17);
            jSONObject.put("downloadTime", j18);
            jSONObject.put("postDownloadTime", j19);
            jSONObject.put("from", i17);
            String str2 = str.equals(LiteAppCenter.LITE_APP_BASE_LIB) ? "downloadBaseLib" : "downloadLiteApp";
            String strReplaceAll = jSONObject.toString().replaceAll(",", ";");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(23449, str2 + "," + strReplaceAll + "," + str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "reportUpdateTime %s errCode=%d costTime=%d checkTime=%d downloadTime=%d postDownloadTime=%d from=%d", str, Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Integer.valueOf(i17));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
        }
    }

    public final void N(String str, MMLiteAppScheduleData mMLiteAppScheduleData) throws JSONException {
        if (!ProcessUIStartedStateOwner.INSTANCE.isForeground()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "runSchedule is not in foreground.", null);
            return;
        }
        r4 r4VarH = r4.H("liteapp_schedule_data");
        e4 e4Var = (e4) ((ConcurrentHashMap) this.f135466m).get(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", str);
            jSONObject.put("interval", mMLiteAppScheduleData.f135268d);
            jSONObject.put("repeat", mMLiteAppScheduleData.f135269e);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, mMLiteAppScheduleData.f135270f);
            jSONObject2.put("payload", mMLiteAppScheduleData.f135271g);
            jSONObject.put("action", jSONObject2);
            jSONObject.put("forceDispatch", mMLiteAppScheduleData.f135272h);
            jSONObject.put("aliveDurationSeconds", mMLiteAppScheduleData.f135273i);
            jSONObject.put("lastTriggerTime", mMLiteAppScheduleData.f135274m);
            String strReplaceAll = jSONObject.toString().replaceAll(",", ";");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(23449, "liteAppRunSchedule," + strReplaceAll + "," + str);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "runSchedule appId: %s, lastTriggerTime: %d\uff0c repeat: %d", str, Long.valueOf(mMLiteAppScheduleData.f135274m), Integer.valueOf(mMLiteAppScheduleData.f135269e));
        mMLiteAppScheduleData.f135274m = System.currentTimeMillis() / 1000;
        if (!LiteAppCenter.getInProcessAppIds().contains(str) || mMLiteAppScheduleData.f135272h) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hb(str, mMLiteAppScheduleData.f135273i, true, 0L, new q1(this, str, mMLiteAppScheduleData));
        }
        int i16 = mMLiteAppScheduleData.f135269e;
        if (i16 != 0) {
            if (i16 > 0) {
                mMLiteAppScheduleData.f135269e = i16 - 1;
            }
            r4VarH.z(str, mMLiteAppScheduleData);
            return;
        }
        synchronized (this.f135467n) {
            if (e4Var != null) {
                e4Var.d();
                r4VarH.remove(str);
                ((ConcurrentHashMap) this.f135466m).remove(str);
            } else {
                r4VarH.remove(str);
                ((ConcurrentHashMap) this.f135466m).remove(str);
            }
        }
    }

    public void O(String str, int i16, int i17, String str2, String str3, boolean z16, int i18) {
        synchronized (this.f135467n) {
            if (!LiteAppConfigMgr.getInstance().getConfigModel(str).store.scheduleWakeUp.booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "setScheduleWakeUp has no permission! appId: %s", str);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "setScheduleWakeUp appId: %s, interval: %d, repeat: %d, actionName: %s, actionPayload: %s, forceDispatch: %b, aliveDuration: %d", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, str3, Boolean.valueOf(z16), Integer.valueOf(i18));
            r4 r4VarH = r4.H("liteapp_schedule_data");
            MMLiteAppScheduleData mMLiteAppScheduleData = new MMLiteAppScheduleData();
            mMLiteAppScheduleData.f135268d = i16;
            mMLiteAppScheduleData.f135269e = i17;
            mMLiteAppScheduleData.f135270f = str2;
            mMLiteAppScheduleData.f135271g = str3;
            mMLiteAppScheduleData.f135272h = z16;
            mMLiteAppScheduleData.f135273i = i18;
            mMLiteAppScheduleData.f135275n = System.currentTimeMillis() / 1000;
            r4VarH.z(str, mMLiteAppScheduleData);
            e4 e4Var = new e4(new p1(this, str, mMLiteAppScheduleData), true);
            long j16 = i16 * 60 * 60 * 1000;
            e4Var.c(j16, j16);
            if (((ConcurrentHashMap) this.f135466m).containsKey(str)) {
                ((e4) ((ConcurrentHashMap) this.f135466m).get(str)).d();
            }
            ((ConcurrentHashMap) this.f135466m).put(str, e4Var);
        }
    }

    public void P() {
        boolean z16;
        long j16;
        long j17;
        synchronized (this.f135467n) {
            long j18 = 1000;
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            r4 r4VarH = r4.H("liteapp_schedule_data");
            String[] strArrB = r4VarH.b();
            Object[] objArr = null;
            if (strArrB == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "startSchedule appIds is null!", null);
                return;
            }
            boolean z17 = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "startSchedule timenow: %d, appIds:%s", Long.valueOf(jCurrentTimeMillis), Arrays.toString(strArrB));
            int length = strArrB.length;
            int i16 = 0;
            while (i16 < length) {
                String str = strArrB[i16];
                MMLiteAppScheduleData mMLiteAppScheduleData = (MMLiteAppScheduleData) r4VarH.q(str, MMLiteAppScheduleData.class);
                if (mMLiteAppScheduleData == null || ((ConcurrentHashMap) this.f135466m).containsKey(str)) {
                    z16 = z17;
                    j16 = j18;
                } else {
                    long j19 = mMLiteAppScheduleData.f135274m;
                    if ((j19 == 0 || (jCurrentTimeMillis - j19) / 3600 < mMLiteAppScheduleData.f135268d) && (j19 != 0 || (jCurrentTimeMillis - mMLiteAppScheduleData.f135275n) / 3600 < mMLiteAppScheduleData.f135268d)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "not exceed interval, wait for run schedule", objArr);
                        long j26 = mMLiteAppScheduleData.f135274m;
                        if (j26 != 0) {
                            j17 = (((mMLiteAppScheduleData.f135268d * 60) * 60) - (jCurrentTimeMillis - j26)) * 1000;
                            j16 = 1000;
                        } else {
                            j16 = 1000;
                            j17 = (((mMLiteAppScheduleData.f135268d * 60) * 60) - (jCurrentTimeMillis - mMLiteAppScheduleData.f135275n)) * 1000;
                        }
                        m1 m1Var = new m1(this, str, mMLiteAppScheduleData);
                        z16 = false;
                        e4 e4Var = new e4(m1Var, false);
                        e4Var.c(j17, j17);
                        ((ConcurrentHashMap) this.f135466m).put(str, e4Var);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "exceed interval, run schedule", objArr);
                        N(str, mMLiteAppScheduleData);
                        if (mMLiteAppScheduleData.f135269e >= 0) {
                            e4 e4Var2 = new e4(new k1(this, str, mMLiteAppScheduleData), true);
                            long j27 = mMLiteAppScheduleData.f135268d * 60 * 60 * 1000;
                            e4Var2.c(j27, j27);
                            ((ConcurrentHashMap) this.f135466m).put(str, e4Var2);
                        }
                        z16 = false;
                        j16 = 1000;
                    }
                }
                i16++;
                j18 = j16;
                objArr = null;
                z17 = z16;
            }
        }
    }

    public final WxaLiteAppInfo Q(String str, LiteAppReporter liteAppReporter) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaLiteAppInfo wxaLiteAppInfoN = null;
        if (x8.K0(str) ? false : this.f135457d.contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "recopy, null == bundle, appId:" + str, null);
            wxaLiteAppInfoN = n(str, liteAppReporter);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "null == bundle, appId:" + str, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "tryCopyAndGetWxaLiteAppInfo Execution time:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return wxaLiteAppInfoN;
    }

    public void R(com.tencent.mm.plugin.lite.storage.e eVar) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("host", eVar.field_host);
        bundle.putString("param", eVar.field_param);
        bundle.putString("paramMap", eVar.field_paramMap);
        bundle.putString("headerMap", eVar.field_headerMap);
        bundle.putLong(d4.COL_UPDATETIME, eVar.field_updateTime);
        try {
            com.tencent.mm.plugin.lite.storage.n.a("insertLiteAppAuthInfo", eVar.field_host, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
        }
    }

    public void S(WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo) throws Exception {
        if (wxaLiteAppBaselibInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "baselib is empty.", null);
            return;
        }
        if (x8.K0(wxaLiteAppBaselibInfo.path)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "baselib path is empty.", null);
            return;
        }
        z7 z7VarA = z7.a(wxaLiteAppBaselibInfo.path);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "baselib file isn't exist.", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.setClassLoader(WxaLiteAppBaselibInfo.class.getClassLoader());
        bundle.putParcelable(WxaLiteAppBaselibInfo.KEY_LITE_APP_BASE_LIB, wxaLiteAppBaselibInfo);
        try {
            com.tencent.mm.plugin.lite.storage.n.a("insertLiteAppBaselibInfo", wxaLiteAppBaselibInfo.majorVersion, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            throw e16;
        }
    }

    public void T(WxaLiteAppInfo wxaLiteAppInfo) {
        if (wxaLiteAppInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "app is empty.", null);
            return;
        }
        if (x8.K0(wxaLiteAppInfo.path)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "app path is empty.", null);
            return;
        }
        z7 z7VarA = z7.a(wxaLiteAppInfo.path);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "app file isn't exist.", null);
            return;
        }
        String strD = p2.d(wxaLiteAppInfo.appId, wxaLiteAppInfo.patchId, wxaLiteAppInfo.f27545md5);
        if (!strD.equalsIgnoreCase(wxaLiteAppInfo.path)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "rename app folder from %s to %s", wxaLiteAppInfo.path, strD);
            z7 z7VarA2 = z7.a(strD);
            String str2 = z7VarA2.f199965f;
            if (str2 != null) {
                String strK2 = e8.k(str2, false, false);
                if (!str2.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
            if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
                w6.f(strD);
            }
            com.tencent.mm.vfs.z2 z2VarO3 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, z2VarO2);
            if (z2VarO3.a()) {
                z2VarO3.f199952a.t(z2VarO3.f199953b);
            }
            w6.w(wxaLiteAppInfo.path, strD);
            wxaLiteAppInfo.path = strD;
        }
        Bundle bundle = new Bundle();
        bundle.setClassLoader(WxaLiteAppInfo.class.getClassLoader());
        bundle.putParcelable(WxaLiteAppInfo.KEY_LITE_APP, wxaLiteAppInfo);
        try {
            com.tencent.mm.plugin.lite.storage.n.a("insertLiteAppInfo", wxaLiteAppInfo.appId, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            throw e16;
        }
    }

    public void U(WxaLiteAppInfo wxaLiteAppInfo) {
        if (wxaLiteAppInfo == null || !wxaLiteAppInfo.appId.equalsIgnoreCase("wxalitecce81f5fba338df4dd5f74df8229c600")) {
            return;
        }
        r4.G().putString("wxa_lite_app_game_center_version", wxaLiteAppInfo.patchId);
    }

    public void f(List list, long j16, LiteAppReporter liteAppReporter) throws JSONException {
        p();
        long j17 = j16 <= 0 ? 20000L : j16;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            WxaLiteAppInfo wxaLiteAppInfoX = x(str, null);
            if (F(wxaLiteAppInfoX)) {
                map.put(str, wxaLiteAppInfoX);
                long j18 = j17;
                m(str, wxaLiteAppInfoX, false, 3, j17, liteAppReporter, null);
                LinkedList linkedList = new LinkedList();
                if (wxaLiteAppInfoX != null) {
                    z14 z14Var = new z14();
                    z14Var.f415685d = FlattProperty.PROC_MM;
                    z14Var.f415686e = wxaLiteAppInfoX.iLinkVersion;
                    linkedList.add(z14Var);
                    arrayList.add(new l40.g(str, "", linkedList));
                }
                j17 = j18;
            }
        }
        K(list, "paydevops", true);
        if (liteAppReporter != null) {
            liteAppReporter.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE, "PayDevops");
        }
        ((k40.e) ((l40.h) bv4.n0.c(l40.h.class))).aa(arrayList, new g1(this, map, list, "PayDevops", liteAppReporter));
    }

    public void g(ArrayList arrayList, com.tencent.mm.plugin.lite.api.e eVar) throws JSONException {
        if (x8.L0(arrayList) || arrayList.isEmpty()) {
            if (eVar != null) {
                ((com.tencent.mm.plugin.lite.k0) eVar).a(arrayList);
                return;
            }
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        HashMap<String, Object> mapConfigCheckParameters = LiteAppUDRCheckService.configCheckParameters();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            String str = (String) arrayList.get(i16);
            concurrentHashMap.put(str, mapConfigCheckParameters);
            Set set = this.f135459f;
            if (!((CopyOnWriteArraySet) set).contains(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "udr register appId: %s", str);
                ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).Ba(str, LiteAppUDRCheckService.class.getName());
                ((CopyOnWriteArraySet) set).add(str);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "batchCheckLiteApp appIds:" + arrayList, null);
        if (eVar != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            z1 z1Var = new z1(this);
            z1Var.f135471a = arrayList2;
            z1Var.f135472b = eVar;
            ((ConcurrentHashMap) this.f135468o).put(arrayList, z1Var);
        }
        ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).aa(new BatchCheckParameterModel(arrayList, null, 0, concurrentHashMap), new i1(this, arrayList, eVar));
        K(arrayList, Mars.CerName_Ilink, true);
    }

    public void h(LiteAppReporter liteAppReporter) throws JSONException {
        boolean z16;
        String str;
        String str2;
        r1 r1Var = new r1(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteAppBaselib", null);
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = r().s(liteAppReporter);
        if (!E(wxaLiteAppBaselibInfoS)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "no need download, local pkg is debug", null);
            r1Var.b(wxaLiteAppBaselibInfoS, 1);
            return;
        }
        String str3 = "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkBaseLibNeedUpdate, patchId:%s ilinkVersion:%d", (wxaLiteAppBaselibInfoS == null || (str2 = wxaLiteAppBaselibInfoS.patchId) == null || str2.isEmpty()) ? "" : wxaLiteAppBaselibInfoS.patchId, Integer.valueOf(wxaLiteAppBaselibInfoS != null ? wxaLiteAppBaselibInfoS.iLinkVersion : 0));
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f135458e;
        if (concurrentHashMap.containsKey(LiteAppCenter.LITE_APP_BASE_LIB)) {
            z16 = false;
        } else {
            c2 c2Var = new c2(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            c2Var.f135296a = jCurrentTimeMillis;
            c2Var.f135297b = jCurrentTimeMillis;
            c2Var.f135300e = jCurrentTimeMillis;
            c2Var.f135301f = jCurrentTimeMillis;
            concurrentHashMap.put(LiteAppCenter.LITE_APP_BASE_LIB, c2Var);
            z16 = true;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "baselib is checking. ignore.", null);
            return;
        }
        c2 c2Var2 = (c2) concurrentHashMap.get(LiteAppCenter.LITE_APP_BASE_LIB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "begin to check wxalitebaselibrary", null);
        boolean zL = qy1.d.g().l("clicfg_liteapp_update_use_ilink", false, true, true);
        List listAsList = Arrays.asList(qy1.d.g().j("clicfg_liteapp_use_raven_list", "", true, true).split(","));
        if (zL) {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f135459f;
            if (!copyOnWriteArraySet.contains(LiteAppCenter.LITE_APP_BASE_LIB)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "udr register appId: %s", LiteAppCenter.LITE_APP_BASE_LIB);
                ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).Ba(LiteAppCenter.LITE_APP_BASE_LIB, LiteAppUDRCheckService.class.getName());
                copyOnWriteArraySet.add(LiteAppCenter.LITE_APP_BASE_LIB);
            }
            CheckParameterModel checkParameterModel = new CheckParameterModel(LiteAppCenter.LITE_APP_BASE_LIB, null, 0, LiteAppUDRCheckService.configCheckParameters());
            ArrayList arrayList = new ArrayList();
            arrayList.add(LiteAppCenter.LITE_APP_BASE_LIB);
            K(arrayList, Mars.CerName_Ilink, false);
            if (liteAppReporter != null) {
                liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE, "Ilink");
            }
            if (liteAppReporter != null) {
                ((ConcurrentHashMap) this.f135460g).put(LiteAppCenter.LITE_APP_BASE_LIB, liteAppReporter);
            }
            ((ConcurrentHashMap) this.f135462i).put(LiteAppCenter.LITE_APP_BASE_LIB, r1Var);
            ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).da(checkParameterModel, null);
            return;
        }
        if (listAsList.contains(LiteAppCenter.LITE_APP_BASE_LIB) || zL) {
            ArrayList arrayList2 = new ArrayList();
            if (wxaLiteAppBaselibInfoS != null) {
                arrayList2.add(new y20.m(FlattProperty.PROC_MM, wxaLiteAppBaselibInfoS.iLinkVersion));
            }
            y20.n nVar = new y20.n(LiteAppCenter.LITE_APP_BASE_LIB, null, arrayList2);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(LiteAppCenter.LITE_APP_BASE_LIB);
            K(arrayList3, Mars.CerName_Ilink, false);
            if (liteAppReporter != null) {
                liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE, "Ilink");
            }
            ((my2.v) ((y20.r) bv4.n0.c(y20.r.class))).ga(nVar, new s1(this, c2Var2, liteAppReporter, r1Var, wxaLiteAppBaselibInfoS));
            return;
        }
        if (wxaLiteAppBaselibInfoS != null && (str = wxaLiteAppBaselibInfoS.patchId) != null && !str.isEmpty()) {
            str3 = wxaLiteAppBaselibInfoS.patchId;
        }
        hj1.r rVar = new hj1.r();
        rVar.f262110a = LiteAppCenter.LITE_APP_BASE_LIB;
        rVar.f262111b = LiteAppCenter.LITE_APP_BASE_LIB;
        rVar.f262112c = str3;
        if (wxaLiteAppBaselibInfoS == null) {
            rVar.f262113d = 1;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(LiteAppCenter.LITE_APP_BASE_LIB);
        K(arrayList4, ShareConstants.PATCH_DIRECTORY_NAME, false);
        if (liteAppReporter != null) {
            liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE, "Tinker");
        }
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).aa(rVar, new t1(this, c2Var2, liteAppReporter, r1Var, wxaLiteAppBaselibInfoS));
    }

    public final void i(String str, boolean z16, c2 c2Var, long j16, LiteAppReporter liteAppReporter, com.tencent.mm.plugin.lite.api.h hVar) {
        if (hVar == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new w1(this, c2Var, hVar, z16, str, liteAppReporter, j16), j16);
    }

    public final String j(String str, List list) throws JSONException {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        String str2 = "";
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.containsKey("dependencies")) {
                String strSubstring = (String) map.get("dependencies");
                int length = strSubstring.length() - 1;
                if (strSubstring.length() > 1) {
                    if (strSubstring.charAt(0) == '[') {
                        strSubstring = strSubstring.substring(1, length);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strSubstring);
                        if (jSONObject.has("appId")) {
                            arrayList.add(jSONObject.getString("appId"));
                        }
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
                    }
                }
            } else if (map.containsKey("liteappVersion")) {
                str2 = (String) map.get("liteappVersion");
            }
        }
        if (!arrayList.isEmpty() && !arrayList.isEmpty()) {
            ((ConcurrentHashMap) this.f135464k).put(str, arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "batchCheckGlobalPkgs, appId: %s", arrayList.toString());
            g(arrayList, null);
        }
        return str2;
    }

    public final void k(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkIsGlobalPkg, appId: %s", str);
        Map map = this.f135464k;
        for (String str2 : ((ConcurrentHashMap) map).keySet()) {
            List list = (List) ((ConcurrentHashMap) map).get(str2);
            if (!list.isEmpty() && list.contains(str)) {
                list.remove(str);
                if (list.isEmpty()) {
                    com.tencent.mm.plugin.lite.api.h hVar = this.f135456c;
                    Map map2 = this.f135463j;
                    if (hVar != null && ((ConcurrentHashMap) map2).containsKey(str2)) {
                        ((v1) this.f135456c).success((WxaLiteAppInfo) ((ConcurrentHashMap) map2).get(str2), 0);
                    }
                    ((ConcurrentHashMap) map2).remove(str2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0189 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(java.lang.String r28, boolean r29, int r30, long r31, com.tencent.liteapp.gen.LiteAppReporter r33, com.tencent.mm.plugin.lite.api.h r34) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.logic.z0.l(java.lang.String, boolean, int, long, com.tencent.liteapp.gen.LiteAppReporter, com.tencent.mm.plugin.lite.api.h):void");
    }

    public final boolean m(String str, WxaLiteAppInfo wxaLiteAppInfo, boolean z16, int i16, long j16, LiteAppReporter liteAppReporter, com.tencent.mm.plugin.lite.api.h hVar) {
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkNeedUpdate, begin to checkLiteApp:%s patchId:%s ilinkVersion:%d", str, (wxaLiteAppInfo == null || (str2 = wxaLiteAppInfo.patchId) == null || str2.isEmpty()) ? "" : wxaLiteAppInfo.patchId, Integer.valueOf(wxaLiteAppInfo != null ? wxaLiteAppInfo.iLinkVersion : 0));
        Map map = this.f135458e;
        if (!((ConcurrentHashMap) map).containsKey(str)) {
            c2 c2Var = new c2(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            c2Var.f135296a = jCurrentTimeMillis;
            c2Var.f135297b = jCurrentTimeMillis;
            c2Var.f135300e = jCurrentTimeMillis;
            c2Var.f135301f = jCurrentTimeMillis;
            c2Var.f135298c = hVar;
            c2Var.f135299d = i16;
            c2Var.f135302g = z16;
            c2Var.f135303h = j16;
            ((ConcurrentHashMap) map).put(str, c2Var);
            i(str, z16, c2Var, j16, liteAppReporter, hVar);
            return true;
        }
        if (hVar == null) {
            return false;
        }
        c2 c2Var2 = (c2) ((ConcurrentHashMap) map).get(str);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (jCurrentTimeMillis2 - c2Var2.f135296a > j16) {
            com.tencent.mm.plugin.lite.api.h hVar2 = c2Var2.f135298c;
            if (hVar2 != null) {
                hVar2.fail(str, 9);
            }
            c2Var2.f135298c = null;
            if (wxaLiteAppInfo == null) {
                hVar.fail(str, 8);
            } else {
                hVar.success(wxaLiteAppInfo, 8);
            }
        } else {
            com.tencent.mm.plugin.lite.api.h hVar3 = c2Var2.f135298c;
            if (hVar3 != null) {
                hVar3.fail(str, 9);
            }
            c2Var2.f135298c = hVar;
            c2Var2.f135296a = jCurrentTimeMillis2;
            c2Var2.f135302g = z16;
            c2Var2.f135303h = j16;
            i(str, z16, c2Var2, j16, liteAppReporter, hVar);
        }
        return false;
    }

    public WxaLiteAppInfo n(String str, LiteAppReporter liteAppReporter) throws Throwable {
        String str2;
        int iExtract;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.COPY_BUILTIN_PACKAGE);
        }
        try {
            String[] list = a3.f181960a.getAssets().list("LiteappPackage");
            int i16 = 0;
            while (true) {
                if (i16 >= list.length) {
                    str2 = null;
                    break;
                }
                String str3 = list[i16];
                if (str3.substring(0, str3.indexOf(95)).equals(str)) {
                    str2 = list[i16];
                    break;
                }
                i16++;
            }
            if (str2 == null) {
                return null;
            }
            String strD = p2.d(str, "bundle", null);
            if (w6.k(strD)) {
                w6.g(strD, true);
            }
            w6.v(strD);
            byte[] bArrO = w6.O("assets:///LiteappPackage/" + str2, 0, -1);
            r6 r6Var = new r6(a3.f181960a.getCacheDir(), "liteapp");
            w6.v(r6Var.o());
            r6 r6Var2 = new r6(r6Var, str2);
            if (r6Var2.m()) {
                r6Var2.l();
            }
            w6.S(r6Var2.o(), bArrO);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "copyBundlePackage path: %s", r6Var2.o());
            String strSubstring = str2.substring(str2.lastIndexOf(".") + 1);
            if ("zip".equals(strSubstring)) {
                iExtract = w6.R(r6Var2.o(), strD);
            } else {
                if (!"7z".equals(strSubstring)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "unzip bundle liteapp, file extension is wrong.", null);
                    if (liteAppReporter != null) {
                        liteAppReporter.logStart(StartAction.COPY_BUILTIN_PACKAGE_FAILED);
                    }
                    return null;
                }
                iExtract = SevenZipUtil.extract(w6.i(r6Var2.o(), false), w6.i(strD, true));
            }
            if (iExtract == -1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "unzip bundle liteApp %s error", str);
                if (liteAppReporter != null) {
                    liteAppReporter.logStart(StartAction.COPY_BUILTIN_PACKAGE_FAILED);
                }
                return null;
            }
            r6Var2.l();
            WxaLiteAppInfo wxaLiteAppInfo = new WxaLiteAppInfo();
            wxaLiteAppInfo.appId = str;
            wxaLiteAppInfo.patchId = "bundle";
            wxaLiteAppInfo.f27545md5 = "";
            wxaLiteAppInfo.signatureKey = "";
            wxaLiteAppInfo.path = strD;
            wxaLiteAppInfo.type = "bundle";
            wxaLiteAppInfo.updateTime = System.currentTimeMillis() / 1000;
            r().T(wxaLiteAppInfo);
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.COPY_BUILTIN_PACKAGE_SUCCESS);
            }
            return wxaLiteAppInfo;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", e16.toString(), null);
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.COPY_BUILTIN_PACKAGE_FAILED);
            }
            return null;
        }
    }

    public final com.tencent.mm.plugin.lite.api.f o() {
        return new r1(this);
    }

    public final void p() {
        if (this.f135456c == null) {
            this.f135456c = new v1(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x002c A[Catch: all -> 0x000b, TryCatch #1 {, blocks: (B:48:0x0005, B:53:0x0010, B:61:0x002c, B:64:0x0037, B:65:0x003c, B:73:0x0083, B:75:0x008c, B:78:0x009c, B:77:0x0094, B:66:0x0043, B:69:0x0069, B:70:0x0070, B:71:0x007a, B:56:0x0018, B:58:0x0023), top: B:84:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0043 A[Catch: all -> 0x000b, TryCatch #1 {, blocks: (B:48:0x0005, B:53:0x0010, B:61:0x002c, B:64:0x0037, B:65:0x003c, B:73:0x0083, B:75:0x008c, B:78:0x009c, B:77:0x0094, B:66:0x0043, B:69:0x0069, B:70:0x0070, B:71:0x007a, B:56:0x0018, B:58:0x0023), top: B:84:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0083 A[Catch: all -> 0x000b, TryCatch #1 {, blocks: (B:48:0x0005, B:53:0x0010, B:61:0x002c, B:64:0x0037, B:65:0x003c, B:73:0x0083, B:75:0x008c, B:78:0x009c, B:77:0x0094, B:66:0x0043, B:69:0x0069, B:70:0x0070, B:71:0x007a, B:56:0x0018, B:58:0x0023), top: B:84:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.liteapp.storage.WxaLiteAppBaselibInfo s(com.tencent.liteapp.gen.LiteAppReporter r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f135455b
            monitor-enter(r0)
            if (r7 == 0) goto Le
            com.tencent.liteapp.gen.StartAction r1 = com.tencent.liteapp.gen.StartAction.GET_LOCAL_BASE_LIBRARY_INFO     // Catch: java.lang.Throwable -> Lb
            r7.logStart(r1)     // Catch: java.lang.Throwable -> Lb
            goto Le
        Lb:
            r7 = move-exception
            goto L9e
        Le:
            r1 = 0
            r2 = 0
            java.lang.String r3 = "getLatestLiteAppBaselibInfo"
            android.os.Bundle r3 = com.tencent.mm.plugin.lite.storage.n.a(r3, r2, r2)     // Catch: java.lang.Throwable -> Lb java.lang.Exception -> L17
            goto L2a
        L17:
            r3 = move-exception
            java.lang.String r4 = "MicroMsg.LiteApp.LiteAppLogic"
            java.lang.String r5 = ""
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lb
            com.tencent.mm.sdk.platformtools.m2.n(r4, r3, r5, r1)     // Catch: java.lang.Throwable -> Lb
            if (r7 == 0) goto L28
            com.tencent.liteapp.gen.StartAction r1 = com.tencent.liteapp.gen.StartAction.GET_LOCAL_BASE_LIBRARY_INFO_FAILED     // Catch: java.lang.Throwable -> Lb
            r7.logStart(r1)     // Catch: java.lang.Throwable -> Lb
        L28:
            r1 = 1
            r3 = r2
        L2a:
            if (r3 != 0) goto L43
            java.lang.String r3 = "MicroMsg.LiteApp.LiteAppLogic"
            java.lang.String r4 = "null == local baselib bundle"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)     // Catch: java.lang.Throwable -> Lb
            if (r7 == 0) goto L3c
            if (r1 != 0) goto L3c
            com.tencent.liteapp.gen.StartAction r1 = com.tencent.liteapp.gen.StartAction.NO_LOCAL_BASE_LIBRARY_INFO     // Catch: java.lang.Throwable -> Lb
            r7.logStart(r1)     // Catch: java.lang.Throwable -> Lb
        L3c:
            com.tencent.mm.plugin.lite.o r1 = com.tencent.mm.plugin.lite.p.f135520a     // Catch: java.lang.Throwable -> Lb
            com.tencent.liteapp.storage.WxaLiteAppBaselibInfo r1 = r1.f(r7)     // Catch: java.lang.Throwable -> Lb
            goto L81
        L43:
            java.lang.String r1 = "MicroMsg.LiteApp.LiteAppLogic"
            java.lang.String r4 = "have local baselib bundle"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r2)     // Catch: java.lang.Throwable -> Lb
            java.lang.Class<com.tencent.liteapp.storage.WxaLiteAppBaselibInfo> r1 = com.tencent.liteapp.storage.WxaLiteAppBaselibInfo.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> Lb
            r3.setClassLoader(r1)     // Catch: java.lang.Throwable -> Lb
            java.lang.String r1 = "LiteAppBaselib"
            android.os.Parcelable r1 = r3.getParcelable(r1)     // Catch: java.lang.Throwable -> Lb
            com.tencent.liteapp.storage.WxaLiteAppBaselibInfo r1 = (com.tencent.liteapp.storage.WxaLiteAppBaselibInfo) r1     // Catch: java.lang.Throwable -> Lb
            s03.n r3 = s03.p.f351354a     // Catch: java.lang.Throwable -> Lb
            java.lang.String r4 = r1.path     // Catch: java.lang.Throwable -> Lb
            s03.o r3 = r3.a(r4)     // Catch: java.lang.Throwable -> Lb
            boolean r4 = r3.f351352a     // Catch: java.lang.Throwable -> Lb
            if (r4 != 0) goto L7a
            if (r7 == 0) goto L70
            com.tencent.liteapp.gen.StartAction r4 = com.tencent.liteapp.gen.StartAction.BASE_LIB_FILE_MISSING     // Catch: java.lang.Throwable -> Lb
            java.lang.String r3 = r3.f351353b     // Catch: java.lang.Throwable -> Lb
            r7.logStart(r4, r3)     // Catch: java.lang.Throwable -> Lb
        L70:
            r6.I(r1)     // Catch: java.lang.Throwable -> Lb
            com.tencent.mm.plugin.lite.o r1 = com.tencent.mm.plugin.lite.p.f135520a     // Catch: java.lang.Throwable -> Lb
            com.tencent.liteapp.storage.WxaLiteAppBaselibInfo r1 = r1.f(r7)     // Catch: java.lang.Throwable -> Lb
            goto L81
        L7a:
            java.lang.String r3 = "MicroMsg.LiteApp.LiteAppLogic"
            java.lang.String r4 = "getLatestLiteAppBaselibInfo all file exists."
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)     // Catch: java.lang.Throwable -> Lb
        L81:
            if (r1 != 0) goto L92
            java.lang.String r3 = "MicroMsg.LiteApp.LiteAppLogic"
            java.lang.String r4 = "final baselib result == null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r2)     // Catch: java.lang.Throwable -> Lb
            if (r7 == 0) goto L9c
            com.tencent.liteapp.gen.StartAction r2 = com.tencent.liteapp.gen.StartAction.GET_LOCAL_BASE_LIBRARY_INFO_FINAL_FAILED     // Catch: java.lang.Throwable -> Lb
            r7.logStart(r2)     // Catch: java.lang.Throwable -> Lb
            goto L9c
        L92:
            if (r7 == 0) goto L9c
            com.tencent.liteapp.gen.StartAction r2 = com.tencent.liteapp.gen.StartAction.GET_LOCAL_BASE_LIBRARY_INFO_SUCCESS     // Catch: java.lang.Throwable -> Lb
            int r3 = r1.iLinkVersion     // Catch: java.lang.Throwable -> Lb
            long r3 = (long) r3     // Catch: java.lang.Throwable -> Lb
            r7.logStart(r2, r3)     // Catch: java.lang.Throwable -> Lb
        L9c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return r1
        L9e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.logic.z0.s(com.tencent.liteapp.gen.LiteAppReporter):com.tencent.liteapp.storage.WxaLiteAppBaselibInfo");
    }

    public WxaLiteAppBaselibInfo t(LiteAppReporter liteAppReporter) {
        Bundle bundleA;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.GET_LOCAL_BASE_LIBRARY_INFO);
        }
        boolean z16 = false;
        try {
            bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLatestLiteAppBaselibInfo", null, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.GET_LOCAL_BASE_LIBRARY_INFO_FAILED);
            }
            z16 = true;
            bundleA = null;
        }
        if (bundleA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "null == local baselib bundle", null);
            if (liteAppReporter != null && !z16) {
                liteAppReporter.logStart(StartAction.NO_LOCAL_BASE_LIBRARY_INFO);
            }
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "have local baselib bundle", null);
        bundleA.setClassLoader(WxaLiteAppBaselibInfo.class.getClassLoader());
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = (WxaLiteAppBaselibInfo) bundleA.getParcelable(WxaLiteAppBaselibInfo.KEY_LITE_APP_BASE_LIB);
        s03.o oVarA = s03.p.f351354a.a(wxaLiteAppBaselibInfo.path);
        if (oVarA.f351352a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "getLatestLiteAppBaselibInfoWithoutCopyBundle all file exists.", null);
            return wxaLiteAppBaselibInfo;
        }
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.BASE_LIB_FILE_MISSING, oVarA.f351353b);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "getLatestLiteAppBaselibInfoWithoutCopyBundle not all file exists.", null);
        I(wxaLiteAppBaselibInfo);
        return null;
    }

    public com.tencent.mm.plugin.lite.storage.e u(String str) {
        Bundle bundleA;
        try {
            bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLiteAppAuthInfo", str, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            return null;
        }
        com.tencent.mm.plugin.lite.storage.e eVar = new com.tencent.mm.plugin.lite.storage.e();
        eVar.field_host = bundleA.getString("host");
        eVar.field_param = bundleA.getString("param");
        eVar.field_paramMap = bundleA.getString("paramMap");
        eVar.field_headerMap = bundleA.getString("headerMap");
        eVar.field_updateTime = bundleA.getLong(d4.COL_UPDATETIME);
        return eVar;
    }

    public WxaLiteAppBaselibInfo v(String str) {
        Bundle bundleA;
        try {
            bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLiteAppBaselibInfo", str, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA != null) {
            bundleA.setClassLoader(WxaLiteAppBaselibInfo.class.getClassLoader());
            return (WxaLiteAppBaselibInfo) bundleA.getParcelable(WxaLiteAppBaselibInfo.KEY_LITE_APP_BASE_LIB);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "null == bundle, majorVersion:" + str, null);
        return null;
    }

    public WxaLiteAppInfo w(String str) {
        return x(str, null);
    }

    public WxaLiteAppInfo x(String str, LiteAppReporter liteAppReporter) {
        Bundle bundleA;
        WxaLiteAppInfo wxaLiteAppInfoQ;
        int iIndexOf;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "getLiteAppInfo", null);
        int iIndexOf2 = str.indexOf(64);
        boolean z16 = false;
        String strSubstring = (iIndexOf2 < 0 || (iIndexOf = str.indexOf(63, iIndexOf2)) < 0 || !str.substring(iIndexOf2 + 1, iIndexOf).equals("game")) ? str : str.substring(0, iIndexOf2);
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.GET_LOCAL_PACKAGE_INFO);
        }
        try {
            bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLiteAppInfo", strSubstring, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.GET_LOCAL_PACKAGE_INFO_FAILED);
            }
            z16 = true;
            bundleA = null;
        }
        if (bundleA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "null == bundle", null);
            if (liteAppReporter != null && !z16) {
                liteAppReporter.logStart(StartAction.NO_LOCAL_PACKAGE_INFO);
            }
            wxaLiteAppInfoQ = Q(strSubstring, liteAppReporter);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "have local bundle", null);
            bundleA.setClassLoader(WxaLiteAppInfo.class.getClassLoader());
            WxaLiteAppInfo wxaLiteAppInfo = (WxaLiteAppInfo) bundleA.getParcelable(WxaLiteAppInfo.KEY_LITE_APP);
            s03.o oVarB = s03.p.f351354a.b(wxaLiteAppInfo.path);
            if (oVarB.f351352a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "getLiteAppInfo appId: " + str + ", all file exists.", null);
                wxaLiteAppInfoQ = wxaLiteAppInfo;
            } else {
                if (liteAppReporter != null) {
                    liteAppReporter.logStart(StartAction.PACKAGE_FILE_MISSING, oVarB.f351353b);
                }
                J(wxaLiteAppInfo);
                wxaLiteAppInfoQ = Q(strSubstring, liteAppReporter);
            }
        }
        if (wxaLiteAppInfoQ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "final result == null", null);
            if (liteAppReporter != null) {
                liteAppReporter.logStart(StartAction.GET_LOCAL_PACKAGE_INFO_FINAL_FAILED);
            }
        } else if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.GET_LOCAL_PACKAGE_INFO_SUCCESS, wxaLiteAppInfoQ.iLinkVersion);
        }
        return wxaLiteAppInfoQ;
    }

    public WxaLiteAppInfo y(String str) {
        try {
            Bundle bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLiteAppInfo", str, null);
            if (bundleA == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "null == bundle", null);
                return null;
            }
            bundleA.setClassLoader(WxaLiteAppInfo.class.getClassLoader());
            return (WxaLiteAppInfo) bundleA.getParcelable(WxaLiteAppInfo.KEY_LITE_APP);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            return null;
        }
    }

    public List z() {
        Bundle bundleA;
        try {
            bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLiteAppList", null, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "getLiteAppList bundle is null.", null);
            return null;
        }
        bundleA.setClassLoader(WxaLiteAppInfo.class.getClassLoader());
        if (bundleA.containsKey(WxaLiteAppInfo.KEY_LITE_APP_LIST)) {
            return bundleA.getParcelableArrayList(WxaLiteAppInfo.KEY_LITE_APP_LIST);
        }
        return null;
    }
}
