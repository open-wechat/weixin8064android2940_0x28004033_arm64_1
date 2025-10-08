package com.tencent.mm.feature.lite;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.tencent.cso.CsoLoader;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.liteapp.ui.WxaLiteAppUI;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.app.a4;
import com.tencent.mm.app.c5;
import com.tencent.mm.autogen.events.LiteAppPackageUpdateEvent;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.LiteAppTaskPreloadReceiver;
import com.tencent.mm.plugin.lite.api.LiteAppHalfScreenConfig;
import com.tencent.mm.plugin.lite.logic.LiteAppUDRCheckService;
import com.tencent.mm.plugin.lite.test.LiteAppTestBroadcastReceiver;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppView;
import com.tencent.mm.plugin.lite.ui.x1;
import com.tencent.mm.plugin.lite.utils.LiteAppReporterDependencyImpl;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dl.ui;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import nt0.b2;
import nt0.w1;
import org.chromium.net.impl.CronetLibraryLoader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xb0.h4;
import yb0.m3;

@cv4.b(dependencies = {gw1.i.class})
/* loaded from: classes12.dex */
public class i extends bv4.w implements i40.g0 {

    /* renamed from: q */
    public static final HashMap f63236q = new HashMap();

    /* renamed from: r */
    public static final String[] f63237r = {"wxalite5a62b2376a074f2284dd9b4224043936", "wxalitea95723728764364c6f996b4bdab3af52", "wxalitefb18d43d7467f7b81eeb8ab3ac3718ca", "wxalite842f9e8076010458697522e7db33761b", "wxaliteffd0d77bb439c46980fd2877978576d6", "wxaliteb984a6d0a709290f7f2cd6cab0db8fbe"};

    /* renamed from: d */
    public IListener f63238d;

    /* renamed from: e */
    public boolean f63239e = false;

    /* renamed from: f */
    public final Map f63240f = new ConcurrentHashMap();

    /* renamed from: g */
    public final Map f63241g = new ConcurrentHashMap();

    /* renamed from: h */
    public final Map f63242h = new ConcurrentHashMap();

    /* renamed from: i */
    public final List f63243i = new ArrayList();

    /* renamed from: m */
    public i1 f63244m = null;

    /* renamed from: n */
    public final Map f63245n = new ConcurrentHashMap();

    /* renamed from: o */
    public final Map f63246o = new ConcurrentHashMap();

    /* renamed from: p */
    public final HashMap f63247p = new HashMap();

    public static void aa(final i iVar, i40.e0 e0Var, int i16, long j16, Activity activity, String str, String str2) {
        int i17;
        de5.c cVarZ;
        if (iVar.f63238d == null) {
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<LiteAppPackageUpdateEvent> iListener = new IListener<LiteAppPackageUpdateEvent>(b0Var) { // from class: com.tencent.mm.feature.lite.LiteAppFeatureService$4
                {
                    this.__eventId = -1426801938;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    ui uiVar = ((LiteAppPackageUpdateEvent) iEvent).f51817g;
                    if (!uiVar.f214252a) {
                        return false;
                    }
                    final String str3 = uiVar.f214253b;
                    HashMap map = i.f63236q;
                    final i iVar2 = this.f63189d;
                    iVar2.getClass();
                    m2.j("MicroMsg.LiteAppFeatureService", "onPackageUpdate %s", str3);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) iVar2.f63246o;
                    Map map2 = (Map) concurrentHashMap.get(str3);
                    if (map2 == null) {
                        return false;
                    }
                    map2.keySet().toArray();
                    final HashMap map3 = new HashMap();
                    map2.forEach(new BiConsumer() { // from class: com.tencent.mm.feature.lite.i$$f
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            String str4 = (String) obj;
                            h1 h1Var = (h1) obj2;
                            WeakReference weakReference = h1Var.f63228b;
                            Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
                            if (activity2 != null && Build.VERSION.SDK_INT >= 29) {
                                activity2.unregisterActivityLifecycleCallbacks(h1Var.f63229c);
                                activity2.unregisterComponentCallbacks(h1Var.f63230d);
                            }
                            de5.c cVar = h1Var.f63227a;
                            if (cVar != null) {
                                cVar.cancel(false);
                            }
                            Integer numValueOf = Integer.valueOf(h1Var.f63233g);
                            String str5 = str3;
                            m2.j("MicroMsg.LiteAppFeatureService", "releasePreloadLiteApp appId:%s, path:%s, engineId:%d", str5, str4, numValueOf);
                            LiteAppCenter.releasePreloadView(str5, str4, h1Var.f63234h, h1Var.f63235i, h1Var.f63233g != 0 || qf5.n.i().b());
                            qf5.n.i().f(h1Var.f63233g);
                            if (h1Var.f63232f) {
                                map3.put(str4, h1Var);
                            }
                        }
                    });
                    concurrentHashMap.remove(str3);
                    map3.forEach(new BiConsumer() { // from class: com.tencent.mm.feature.lite.i$$g
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            h1 h1Var = (h1) obj2;
                            i iVar3 = iVar2;
                            iVar3.getClass();
                            i40.e0 e0Var2 = new i40.e0();
                            e0Var2.f266646a = str3;
                            e0Var2.f266647b = (String) obj;
                            e0Var2.f266649d = h1Var.f63231e;
                            e0Var2.f266650e = h1Var.f63232f;
                            iVar3.jd(a3.f181960a, e0Var2);
                        }
                    });
                    return false;
                }
            };
            iVar.f63238d = iListener;
            iListener.alive();
        }
        boolean z16 = e0Var.f266650e;
        Activity activity2 = z16 ? null : activity;
        String str3 = e0Var.f266646a;
        String str4 = e0Var.f266647b;
        if (z16) {
            i17 = i16;
            cVarZ = null;
        } else {
            rd5.u0 u0Var = rd5.t0.f344539d;
            i17 = i16;
            y0 y0Var = new y0(iVar, str3, i17, str4);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            cVarZ = t0Var.z(y0Var, 900000L, false);
        }
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) iVar.f63246o).get(str3);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) iVar.f63246o).put(str3, concurrentHashMap);
        }
        h1 h1Var = (h1) concurrentHashMap.get(str4);
        if (h1Var == null) {
            h1Var = new h1(iVar, null);
            h1Var.f63228b = null;
            h1Var.f63227a = cVarZ;
            h1Var.f63229c = null;
            boolean z17 = e0Var.f266649d;
            h1Var.f63231e = z17;
            h1Var.f63232f = e0Var.f266650e;
            h1Var.f63233g = z17 ? i17 : 0;
            h1Var.f63234h = str;
            h1Var.f63235i = str2;
            concurrentHashMap.put(str4, h1Var);
        } else {
            de5.c cVar = h1Var.f63227a;
            if (cVar != null) {
                cVar.cancel(false);
            }
            h1Var.f63227a = cVarZ;
            WeakReference weakReference = h1Var.f63228b;
            Activity activity3 = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity3 != null && Build.VERSION.SDK_INT >= 29) {
                activity3.unregisterActivityLifecycleCallbacks(h1Var.f63229c);
                activity3.unregisterComponentCallbacks(h1Var.f63230d);
            }
            h1Var.f63228b = null;
            h1Var.f63229c = null;
        }
        h1 h1Var2 = h1Var;
        if (activity2 == null) {
            m2.e("MicroMsg.LiteAppFeatureService", "activity is null or has preload, appId:%s", str3);
            return;
        }
        h1Var2.f63228b = new WeakReference(activity2);
        a1 a1Var = new a1(iVar, str3, i16, j16, str4);
        h1Var2.f63229c = a1Var;
        if (Build.VERSION.SDK_INT >= 29) {
            activity2.registerActivityLifecycleCallbacks(a1Var);
        }
        b1 b1Var = new b1(iVar, str3, str4);
        h1Var2.f63230d = b1Var;
        activity2.registerComponentCallbacks(b1Var);
    }

    public static void da(i iVar, i40.f0 f0Var, boolean z16) {
        iVar.getClass();
        if (f0Var == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ((rd5.t0) rd5.t0.f344539d).B(new t(iVar, f0Var, z16));
        } else if (z16) {
            f0Var.success();
        } else {
            f0Var.fail();
        }
    }

    public static boolean lc() {
        if (a3.q()) {
            return (w1.k() & 8388608) == 8388608;
        }
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, null, e1.class);
        if (iPCBoolean == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    public static String mc(byte[] bArr) {
        byte b16 = bArr[0];
        return (b16 == -1 && bArr[1] == -40) ? "image" : (b16 == -119 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71) ? "image" : (b16 == 71 && bArr[1] == 73 && bArr[2] == 70) ? "image" : (b16 == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 32 && bArr[4] == 102 && bArr[5] == 116 && bArr[6] == 121 && bArr[7] == 112) ? "video" : (b16 == 26 && bArr[1] == 69 && bArr[2] == -33 && bArr[3] == -93) ? "video" : "image";
    }

    public void Ad(long j16, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.lite.w.initLib();
        LiteAppCenter.publishGlobalEventToTopPage(j16, str, jSONObject);
    }

    public final void Ba(Context context, Bundle bundle, String str, WxaLiteAppStartReport wxaLiteAppStartReport, boolean z16, LiteAppCenter.OpenExtraData openExtraData, long j16, boolean z17, i40.f0 f0Var) {
        wxaLiteAppStartReport.f27531n = System.currentTimeMillis();
        r3 r3VarP = z17 ? tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, false, new g0(this)) : null;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE);
        }
        Ka(str, z16, 1, j16, wxaLiteAppStartReport.I, new h0(this, r3VarP, wxaLiteAppStartReport, context, bundle, openExtraData, f0Var, str));
    }

    public final void Ca(Bundle bundle, String str, Boolean bool, WxaLiteAppStartReport wxaLiteAppStartReport, long j16, i40.s sVar, WxaLiteAppBaseView wxaLiteAppBaseView) {
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE);
        }
        Ka(str, bool.booleanValue(), 1, j16, wxaLiteAppStartReport.I, new t0(this, wxaLiteAppStartReport, bundle, wxaLiteAppBaseView, sVar));
    }

    public void Cd(String str, Class cls) {
        if (!TextUtils.isEmpty(str) && cls != null && WxaLiteAppUI.class.isAssignableFrom(cls)) {
            ((ConcurrentHashMap) this.f63240f).put(str, cls);
            return;
        }
        m2.e("MicroMsg.LiteAppFeatureService", "registerLiteAppActivity error. " + cls + " is not subclass of WxaLiteAppLiteUI", null);
    }

    public WxaLiteAppBaselibInfo Db() {
        com.tencent.mm.plugin.lite.logic.z0.r().getClass();
        return com.tencent.mm.plugin.lite.logic.z0.r().s(null);
    }

    public final void Ed() {
        Iterator it = ((ConcurrentHashMap) this.f63246o).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Map map = (Map) entry.getValue();
            WxaLiteAppInfo wxaLiteAppInfoX = com.tencent.mm.plugin.lite.logic.z0.r().x(str, null);
            if (wxaLiteAppInfoX != null) {
                Iterator it5 = map.entrySet().iterator();
                while (it5.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it5.next();
                    String str2 = (String) entry2.getKey();
                    h1 h1Var = (h1) entry2.getValue();
                    if (!h1Var.f63231e) {
                        de5.c cVar = h1Var.f63227a;
                        if (cVar != null) {
                            cVar.cancel(false);
                        }
                        WeakReference weakReference = h1Var.f63228b;
                        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                        if (activity != null && Build.VERSION.SDK_INT >= 29) {
                            activity.unregisterActivityLifecycleCallbacks(h1Var.f63229c);
                            activity.unregisterComponentCallbacks(h1Var.f63230d);
                        }
                        LiteAppCenter.releasePreloadView(str, str2, wxaLiteAppInfoX.path, wxaLiteAppInfoX.signatureKey, false);
                        it5.remove();
                    }
                }
                if (map.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    public final void Fa(String str, String str2, long j16, boolean z16, ec0.e eVar) {
        long j17 = j16 / 1000;
        m2.j("MicroMsg.LiteAppFeatureService", "checkGameLiteApp timeout: " + j17, null);
        ec0.g gVar = (ec0.g) bv4.n0.c(ec0.g.class);
        boolean z17 = z16 ^ true;
        if (eVar == null) {
            eVar = new a0(this);
        }
        dc0.v vVar = (dc0.v) gVar;
        vVar.getClass();
        cm4.d0.b(str, str2, j17, z17, new dc0.u(vVar, eVar));
    }

    public void Fd(String str, String str2) {
        h1 h1VarNa = Na(str, str2);
        if (h1VarNa == null) {
            m2.j("MicroMsg.LiteAppFeatureService", "releasePreloadLiteApp not found appId:%s path:%s", str, str2);
            return;
        }
        com.tencent.mm.plugin.lite.w.initLib();
        if (str2 == null) {
            str2 = "";
        }
        m2.j("MicroMsg.LiteAppFeatureService", "releasePreloadLiteApp appId:%s, path:%s, engineId:%d", str, str2, Integer.valueOf(h1VarNa.f63233g));
        LiteAppCenter.releasePreloadView(str, str2, h1VarNa.f63234h, h1VarNa.f63235i, h1VarNa.f63233g != 0 || qf5.n.i().b());
        qf5.n.i().f(h1VarNa.f63233g);
    }

    public Object Hb(long j16, String str) {
        HashMap map = com.tencent.mm.plugin.lite.w.f135851s;
        synchronized (map) {
            HashMap map2 = (HashMap) map.get(Long.valueOf(j16));
            if (map2 == null) {
                return null;
            }
            return map2.get(str);
        }
    }

    public void Ia(String str, com.tencent.mm.plugin.lite.api.h hVar) {
        Ka(str, false, 2, 60000L, null, hVar);
    }

    public List Jb() {
        ArrayList arrayList = new ArrayList();
        HashMap map = qf5.n.i().f336585f;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Map d16 = ((sf5.b) map.get((String) it.next())).getD();
            if (d16 != null && d16.containsKey("appId")) {
                arrayList.add(d16.get("appId").toString());
            }
        }
        return arrayList;
    }

    public boolean Jc(String str) {
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).isEmpty()) {
            return false;
        }
        return str.startsWith("weixin://resourceid/") || str.startsWith("liteappLocalId://");
    }

    public void Jd(String str) {
        Map map = this.f63245n;
        if (((Integer) ((ConcurrentHashMap) map).get(str)) == null) {
            com.tencent.mm.plugin.lite.w.initLib();
            LiteAppCenter.releaseStore(str);
        } else if (Integer.valueOf(r1.intValue() - 1).intValue() <= 0) {
            ((ConcurrentHashMap) map).remove(str);
        }
    }

    public final void Ka(String str, boolean z16, int i16, long j16, LiteAppReporter liteAppReporter, com.tencent.mm.plugin.lite.api.h hVar) {
        com.tencent.mm.plugin.lite.logic.z0.r().l(str, z16, i16, j16, liteAppReporter, hVar);
    }

    public void Kd(i40.a0 a0Var) {
        List list = com.tencent.mm.plugin.lite.w.f135846n;
        new q3(Looper.getMainLooper()).post(new com.tencent.mm.plugin.lite.d0(a0Var));
    }

    public void Ld(View view) {
        if (view instanceof WxaLiteAppBaseView) {
            WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) view;
            if (wxaLiteAppBaseView.H) {
                wxaLiteAppBaseView.H = false;
                wxaLiteAppBaseView.onResume();
            }
        }
    }

    public void Ma(String str, boolean z16, boolean z17, com.tencent.mm.plugin.lite.api.h hVar) {
        Ka(str, z16, z17 ? 2 : 1, z17 ? 60000L : 20000L, null, hVar);
    }

    public int Mb() {
        return qf5.n.i().f336585f.size();
    }

    public boolean Mc(String str) {
        com.tencent.mm.plugin.lite.logic.z0 z0VarR = com.tencent.mm.plugin.lite.logic.z0.r();
        z0VarR.getClass();
        if (!a3.q()) {
            return false;
        }
        boolean zEqualsIgnoreCase = qy1.d.g().j("clicfg_liteapp_share_android", "1", false, true).equalsIgnoreCase("1");
        m2.j("MicroMsg.LiteApp.LiteAppLogic", "isSharedLiteAppOpen appId%s enable:%b", str, Boolean.valueOf(zEqualsIgnoreCase));
        return zEqualsIgnoreCase && z0VarR.D(str, false);
    }

    public void Md(long j16, String str, Object obj) {
        HashMap map = com.tencent.mm.plugin.lite.w.f135851s;
        synchronized (map) {
            HashMap map2 = (HashMap) map.get(Long.valueOf(j16));
            if (map2 != null) {
                if (obj == null) {
                    map2.remove(str);
                } else {
                    map2.put(str, obj);
                }
            } else if (obj != null) {
                HashMap map3 = new HashMap();
                map3.put(str, obj);
                map.put(Long.valueOf(j16), map3);
            }
        }
    }

    public final h1 Na(String str, String str2) {
        h1 h1Var;
        m2.j("MicroMsg.LiteAppFeatureService", "clearPreloadInfo appId:%s path:%s", str, str2);
        Map map = this.f63246o;
        Map map2 = (Map) ((ConcurrentHashMap) map).get(str);
        if (map2 == null || (h1Var = (h1) map2.get(str2)) == null) {
            return null;
        }
        WeakReference weakReference = h1Var.f63228b;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null && Build.VERSION.SDK_INT >= 29) {
            activity.unregisterActivityLifecycleCallbacks(h1Var.f63229c);
            activity.unregisterComponentCallbacks(h1Var.f63230d);
        }
        de5.c cVar = h1Var.f63227a;
        if (cVar != null) {
            cVar.cancel(false);
        }
        map2.remove(str2);
        if (map2.isEmpty()) {
            ((ConcurrentHashMap) map).remove(str);
        }
        return h1Var;
    }

    public void Nc(String str, String str2, i40.f0 f0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString("extInfo", str2);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, g1.class, new o0(this, f0Var));
    }

    public Object Pa(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z16, boolean z17, boolean z18, String str9, fn4.e eVar) {
        m03.a aVar = new m03.a();
        aVar.userName = str;
        aVar.path = str3;
        aVar.webpageUrl = str2;
        aVar.f301660a = str6;
        aVar.query = str4;
        aVar.f301661b = z16;
        aVar.f301662c = z17;
        aVar.f301663d = z18;
        aVar.f301664e = str9;
        aVar.f301665f = eVar;
        if (str5 != null) {
            aVar.source = Integer.parseInt(str5);
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage(aVar);
        wXMediaMessage.title = str7;
        wXMediaMessage.description = str8;
        return wXMediaMessage;
    }

    public String Qb(String str, long j16, String str2) {
        String strD;
        if (str2.startsWith("liteappLocalId://")) {
            strD = LiteAppCenter.getPathByLiteAppLocalId(j16, str, str2);
        } else if (str2.startsWith("weixin://resourceid/")) {
            ((h4) ((m3) bv4.n0.c(m3.class))).getClass();
            strD = j5.d(str2);
        } else {
            strD = "";
        }
        if (!x8.K0(strD)) {
            return strD;
        }
        m2.e("MicroMsg.LiteAppFeatureService", "getFilePathByBothLocalId null", null);
        return "";
    }

    public void Qd(Boolean bool) {
        m2.j("MicroMsg.LiteAppFeatureService", "setLiteRunStatus :%b", bool);
        this.f63239e = bool.booleanValue();
    }

    public final Bundle Ra(i40.d0 d0Var, LiteAppCenter.OpenExtraData openExtraData) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", d0Var.f266620a);
        if (!x8.K0(d0Var.f266621b)) {
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, d0Var.f266621b);
        }
        if (!x8.K0(d0Var.f266622c)) {
            if (a3.q()) {
                openExtraData.query = d0Var.f266622c;
            } else {
                bundle.putString("query", d0Var.f266622c);
                long j16 = d0Var.f266633n;
                if (j16 > 0) {
                    bundle.putLong(WxaLiteAppInfo.KEY_DATA_UUID, j16);
                }
            }
        }
        com.tencent.mm.plugin.lite.s sVar = d0Var.f266642w;
        if (sVar == null && d0Var.f266643x != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = d0Var.f266643x.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, d0Var.f266643x.opt(next));
            }
            com.tencent.mm.plugin.lite.s sVar2 = new com.tencent.mm.plugin.lite.s();
            sVar2.d(map);
            sVar = sVar2;
        }
        openExtraData.store = sVar;
        long j17 = d0Var.f266641v;
        if (j17 > 0) {
            bundle.putLong("timeout", j17);
        }
        if (d0Var.f266623d.booleanValue()) {
            bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, d0Var.f266623d.booleanValue());
        }
        bundle.putBoolean("withDownloadLoading", true);
        boolean z16 = d0Var.f266624e;
        if (z16) {
            bundle.putBoolean("forbidRightGesture", z16);
        }
        Bundle bundle2 = d0Var.f266626g;
        if (bundle2 != null) {
            bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
        }
        if (d0Var.f266628i == 1) {
            bundle.putBoolean("isHalfScreen", true);
        }
        LiteAppHalfScreenConfig liteAppHalfScreenConfig = d0Var.f266632m;
        if (liteAppHalfScreenConfig != null) {
            bundle.putParcelable("halfScreenConfig", liteAppHalfScreenConfig);
        } else {
            LiteAppHalfScreenConfig liteAppHalfScreenConfig2 = new LiteAppHalfScreenConfig();
            liteAppHalfScreenConfig2.f134917d = d0Var.f266629j;
            liteAppHalfScreenConfig2.f134918e = d0Var.f266630k;
            liteAppHalfScreenConfig2.f134919f = d0Var.f266631l;
            liteAppHalfScreenConfig2.f134920g = null;
            bundle.putParcelable("halfScreenConfig", liteAppHalfScreenConfig2);
        }
        if (!x8.K0(d0Var.f266625f)) {
            bundle.putString("minVersion", d0Var.f266625f);
        }
        int i16 = d0Var.f266634o;
        if (i16 > 0) {
            bundle.putInt("nextAnimIn", i16);
        }
        int i17 = d0Var.f266635p;
        if (i17 > 0) {
            bundle.putInt("currentAnimOut", i17);
        }
        if (!x8.K0(d0Var.f266638s)) {
            bundle.putString("sourceType", d0Var.f266638s);
        }
        String[] strArr = d0Var.f266639t;
        if (strArr != null) {
            bundle.putStringArray("enableActions", strArr);
        }
        String[] strArr2 = d0Var.f266640u;
        if (strArr2 != null) {
            bundle.putStringArray("enableViews", strArr2);
        }
        if (d0Var.f266644y != null) {
            if (a3.q()) {
                try {
                    bundle.putInt("referrerScene", d0Var.f266644y.scene.ordinal());
                    openExtraData.referrerInfo = d0Var.f266644y.toJsonString();
                } catch (Exception unused) {
                    openExtraData.referrerInfo = null;
                }
            } else {
                bundle.putParcelable("liteappReferrerInfo", d0Var.f266644y);
                long j18 = d0Var.f266633n;
                if (j18 > 0) {
                    bundle.putLong(WxaLiteAppInfo.KEY_DATA_UUID, j18);
                }
            }
        }
        int i18 = d0Var.f266645z;
        if (i18 > 0) {
            bundle.putInt("keepAliveSeconds", i18);
        }
        boolean z17 = d0Var.A;
        if (z17) {
            bundle.putBoolean("ignoreAlive", z17);
        }
        int i19 = d0Var.B;
        if (i19 > 0) {
            bundle.putInt("keepAliveGroup", i19);
        }
        if (d0Var.f266627h.booleanValue()) {
            bundle.putBoolean("isolateTask", d0Var.f266627h.booleanValue());
        }
        return bundle;
    }

    public String Rb(String str) throws IOException {
        u6 u6Var;
        String strC = wm5.c.c(str);
        if (!strC.isEmpty()) {
            String strB = mt4.g.b(strC);
            boolean z16 = x8.f182599a;
            if (strB == null) {
                strB = "";
            }
            return strB.toLowerCase().contains("video") ? "video" : "image";
        }
        r6 r6Var = new r6(z7.a(str));
        byte[] bArr = new byte[8];
        try {
            u6Var = new u6(r6Var);
            try {
            } finally {
            }
        } catch (FileNotFoundException e16) {
            m2.e("MicroMsg.LiteAppFeatureService", "getFileType not found file " + e16, null);
        } catch (IOException e17) {
            m2.e("MicroMsg.LiteAppFeatureService", "getFileType error " + e17, null);
        }
        if (u6Var.read(bArr) <= 0) {
            u6Var.close();
            return "image";
        }
        String strMc = mc(bArr);
        u6Var.close();
        return strMc;
    }

    public final void Rd(Context context, i40.f0 f0Var) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("kInitLibCheckPref", 0);
        long j16 = sharedPreferences.getLong("kInitLibCheckKvKey", 0L);
        String string = context.getString(R.string.mez);
        String string2 = context.getString(R.string.mf1);
        String string3 = context.getString(R.string.mf0);
        String string4 = context.getString(R.string.mey);
        String string5 = context.getString(R.string.mex);
        if (j16 != 0 && System.currentTimeMillis() - j16 >= 300000) {
            tw4.e1.z(context, string, "", string2, string3, new n(this, f0Var, context), new p(this, f0Var));
            return;
        }
        if (j16 == 0) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong("kInitLibCheckKvKey", System.currentTimeMillis());
            editorEdit.apply();
        }
        tw4.e1.x(context, string4, "", string5, new r(this, f0Var));
    }

    public List Sa() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new x1());
        arrayList.add(new gc.b0());
        arrayList.add(new qf5.p());
        arrayList.add(new nr2.r0());
        arrayList.add(new k03.r());
        arrayList.add(new j03.b0());
        arrayList.add(new t03.h());
        arrayList.add(new h03.t());
        arrayList.add(new wq2.e());
        arrayList.add(new wq2.d());
        arrayList.add(new ar2.g());
        arrayList.add(new wq2.f());
        arrayList.add(new dd0.d());
        return arrayList;
    }

    public View Ta(Context context, boolean z16, boolean z17, i40.u uVar) {
        WxaLiteAppView wxaLiteAppView = new WxaLiteAppView(context);
        wxaLiteAppView.f27581y = z16;
        wxaLiteAppView.f27582z = z17;
        wxaLiteAppView.f135724x0 = uVar;
        return wxaLiteAppView;
    }

    /* JADX WARN: Removed duplicated region for block: B:336:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0561  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Vc(android.content.Context r25, android.os.Bundle r26, com.tencent.liteapp.report.WxaLiteAppStartReport r27, com.tencent.liteapp.storage.WxaLiteAppInfo r28, com.tencent.mm.plugin.lite.LiteAppCenter.OpenExtraData r29, i40.f0 r30) {
        /*
            Method dump skipped, instructions count: 1456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.lite.i.Vc(android.content.Context, android.os.Bundle, com.tencent.liteapp.report.WxaLiteAppStartReport, com.tencent.liteapp.storage.WxaLiteAppInfo, com.tencent.mm.plugin.lite.LiteAppCenter$OpenExtraData, i40.f0):void");
    }

    public final void Wc(Bundle bundle, WxaLiteAppStartReport wxaLiteAppStartReport, WxaLiteAppInfo wxaLiteAppInfo, WxaLiteAppBaseView wxaLiteAppBaseView, i40.s sVar) {
        new q3(Looper.getMainLooper()).post(new j0(this, wxaLiteAppBaseView, wxaLiteAppInfo, wxaLiteAppStartReport, bundle, sVar));
    }

    public void Wd(Context context, Bundle bundle, boolean z16, JSONObject jSONObject, JSONArray jSONArray, i40.f0 f0Var) throws JSONException {
        LiteAppCenter.OpenExtraData openExtraData;
        String string = bundle.getString("pkgId");
        JSONArray jSONArray2 = new JSONArray();
        com.tencent.mm.plugin.lite.s sVar = (jSONObject == null && jSONArray == null) ? null : new com.tencent.mm.plugin.lite.s();
        if (sVar != null) {
            HashMap map = new HashMap();
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.opt(next));
                }
                sVar.d(map);
            }
        }
        if (x8.K0(string)) {
            m2.j("MicroMsg.LiteAppFeatureService", "startGameLiteApp pkgId is null, syncCheckUpdate: %s", Boolean.valueOf(z16));
            Zd(context, bundle, true, z16, sVar, f0Var);
            return;
        }
        if (sVar != null) {
            LiteAppCenter.OpenExtraData openExtraData2 = new LiteAppCenter.OpenExtraData();
            openExtraData2.store = sVar;
            openExtraData = openExtraData2;
        } else {
            openExtraData = null;
        }
        Xd(context, bundle, z16, openExtraData, null, f0Var);
        if (jSONArray == null || jSONArray.length() == 0 || sVar == null) {
            return;
        }
        s sVar2 = new s(this, jSONArray, jSONArray2, sVar);
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            String strOptString = jSONArray.optString(i16);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", strOptString);
                jSONObject2.put("state", x8.K0(strOptString) ? "fail" : "downloading");
                jSONArray2.put(jSONObject2);
            } catch (JSONException unused) {
            }
            if (!x8.K0(strOptString)) {
                ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(strOptString, sVar2);
            }
        }
        HashMap map2 = new HashMap();
        map2.put("preloadImages", jSONArray2);
        sVar.d(map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.tencent.liteapp.gen.LiteAppReporter, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r15v2 */
    public final void Xd(Context context, Bundle bundle, boolean z16, LiteAppCenter.OpenExtraData openExtraData, WxaLiteAppStartReport wxaLiteAppStartReport, i40.f0 f0Var) {
        ?? r152;
        boolean z17;
        WxaLiteAppStartReport wxaLiteAppStartReport2;
        com.tencent.mm.plugin.lite.p.f135520a.b(4, new WxaLiteAppStartReport());
        String string = bundle.getString("pkgId");
        String string2 = bundle.getString("appId");
        if (x8.K0(string) || x8.K0(string2)) {
            if (f0Var != null) {
                f0Var.fail();
                return;
            }
            return;
        }
        m2.j("MicroMsg.LiteAppFeatureService", "startGameLiteApp: %s", string2);
        boolean zQ = a3.q();
        boolean z18 = zQ ? z16 : false;
        if (b2.X() && lc()) {
            m2.j("MicroMsg.LiteAppFeatureService", "intercept!", null);
            i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
            r152 = 0;
            u uVar = new u(this, context, bundle, z18, openExtraData, wxaLiteAppStartReport, f0Var);
            ((h90.z0) u0Var).getClass();
            yp3.k0.h(context, 8388608L, null, uVar, 3);
            z17 = true;
        } else {
            r152 = 0;
            z17 = false;
        }
        if (z17) {
            return;
        }
        if (wxaLiteAppStartReport == null) {
            WxaLiteAppStartReport wxaLiteAppStartReport3 = new WxaLiteAppStartReport();
            wxaLiteAppStartReport3.f27524d = string2;
            wxaLiteAppStartReport3.f27529i = System.currentTimeMillis();
            LiteAppReporter liteAppReporter = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(string2);
            wxaLiteAppStartReport3.I = liteAppReporter;
            liteAppReporter.logStart(StartAction.START, new v(this));
            if (((ConcurrentHashMap) com.tencent.mm.plugin.lite.logic.z0.r().f135458e).containsKey(string2)) {
                wxaLiteAppStartReport3.I.logStart(StartAction.START_BEFORE_LAST_CHECK_FINISHED);
            }
            wxaLiteAppStartReport2 = wxaLiteAppStartReport3;
        } else {
            wxaLiteAppStartReport2 = wxaLiteAppStartReport;
        }
        wxaLiteAppStartReport2.I.logStart(StartAction.EXTERNAL_PACKAGE_LOADING_START);
        WxaLiteAppInfo wxaLiteAppInfoX = (zQ && z16) ? r152 : com.tencent.mm.plugin.lite.logic.z0.r().x(string2, r152);
        long j16 = bundle.getLong("timeout", 20000L);
        if (wxaLiteAppInfoX != null) {
            if (f0Var != null) {
                f0Var.success();
            }
            wxaLiteAppStartReport2.f27530m = false;
            wxaLiteAppStartReport2.I.logStart(StartAction.EXTERNAL_PACKAGE_LOADING_SUCCESS);
            wxaLiteAppStartReport2.I.logStart(StartAction.START_FROM_CACHE, 1L);
            Vc(context, bundle, wxaLiteAppStartReport2, wxaLiteAppInfoX, openExtraData, f0Var);
            if (zQ) {
                Fa(string, string2, j16, true, null);
            }
            m2.j("MicroMsg.LiteAppFeatureService", "checkLiteApp fail:" + string2, r152);
            return;
        }
        if (!zQ) {
            m2.e("MicroMsg.LiteAppFeatureService", "openGameLiteApp fail:" + string2, r152);
            if (f0Var != null) {
                f0Var.fail();
                return;
            }
            return;
        }
        boolean z19 = bundle.getBoolean("withDownloadLoading", true);
        if (wxaLiteAppInfoX != null && wxaLiteAppInfoX.isDebug() && (System.currentTimeMillis() / 1000) - wxaLiteAppInfoX.updateTime < 86400) {
            z19 = false;
        }
        r3[] r3VarArr = {r152};
        ((rd5.t0) rd5.t0.f344539d).B(new y(this, r3VarArr, z19, context));
        wxaLiteAppStartReport2.f27530m = true;
        wxaLiteAppStartReport2.f27531n = System.currentTimeMillis();
        Fa(string, string2, j16, false, new z(this, r3VarArr, f0Var, wxaLiteAppStartReport2, string2, context, bundle, openExtraData));
    }

    public WxaLiteAppInfo Zb(String str) {
        return com.tencent.mm.plugin.lite.logic.z0.r().x(str, null);
    }

    public void Zd(Context context, Bundle bundle, boolean z16, boolean z17, com.tencent.mm.plugin.lite.s sVar, i40.f0 f0Var) {
        LiteAppCenter.OpenExtraData openExtraData;
        if (sVar != null) {
            openExtraData = new LiteAppCenter.OpenExtraData();
            openExtraData.store = sVar;
        } else {
            openExtraData = null;
        }
        je(context, bundle, z16, z17, openExtraData, f0Var);
    }

    public void ae(Context context, Bundle bundle, boolean z16, boolean z17, i40.f0 f0Var) {
        je(context, bundle, z16, z17, null, f0Var);
    }

    public void cb(String str, int i16, String str2) {
        m2.j("MicroMsg.LiteAppFeatureService", "createStore, appId:%s aliveSeconds:%s pkgPath:%s", str, Integer.valueOf(i16), str2);
        ob(4, null);
        com.tencent.mm.plugin.lite.p.f135520a.d();
        LiteAppCenter.createStore(str, str2, "", i16);
    }

    public final boolean dd(Bundle bundle, WxaLiteAppStartReport wxaLiteAppStartReport) {
        String[] strArr = new String[0];
        String string = bundle.getString("appId");
        String string2 = bundle.getString("checkMode");
        if (Arrays.asList("wxalitea75d7a00345004a062d5fbae679963fa@pay", "wxalite71edb1ca80c07142d0552fd50655a7b0@pay").contains(string) && string2 != "disable") {
            m2.j("MicroMsg.LiteAppFeatureService", "preCheckPayLiteAppInfo syncCheck enable." + bundle, null);
            bundle.putString("checkMode", "strict");
            bundle.putBoolean("syncCheck", true);
            m2.j("MicroMsg.LiteAppFeatureService", "preCheckPayLiteAppInfo syncCheck enable." + bundle, null);
        }
        if (Arrays.asList(strArr).contains(string)) {
            com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
            if (!com.tencent.mm.plugin.lite.p.f135524e) {
                m2.j("MicroMsg.LiteAppFeatureService", "preCheckPayLiteAppInfo no-check enable." + bundle, null);
                bundle.putBoolean("disableCheck", true);
                m2.j("MicroMsg.LiteAppFeatureService", "preCheckPayLiteAppInfo no-check enable." + bundle, null);
            }
        }
        return true;
    }

    public void de(Context context, i40.d0 d0Var, i40.f0 f0Var) {
        LiteAppCenter.OpenExtraData openExtraData = new LiteAppCenter.OpenExtraData();
        je(context, Ra(d0Var, openExtraData), d0Var.f266636q, d0Var.f266637r, openExtraData, f0Var);
    }

    public void fa(i40.a0 a0Var) {
        List list = com.tencent.mm.plugin.lite.w.f135846n;
        new q3(Looper.getMainLooper()).post(new com.tencent.mm.plugin.lite.c0(a0Var));
    }

    public void ga(String str) {
        ((CopyOnWriteArraySet) com.tencent.mm.plugin.lite.logic.z0.r().f135459f).add(str);
    }

    public String gc() {
        return LiteAppUDRCheckService.class.getName();
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ge(android.content.Context r37, android.os.Bundle r38, boolean r39, boolean r40, com.tencent.liteapp.report.WxaLiteAppStartReport r41, com.tencent.mm.plugin.lite.LiteAppCenter.OpenExtraData r42, i40.f0 r43) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.lite.i.ge(android.content.Context, android.os.Bundle, boolean, boolean, com.tencent.liteapp.report.WxaLiteAppStartReport, com.tencent.mm.plugin.lite.LiteAppCenter$OpenExtraData, i40.f0):void");
    }

    public void hb(String str, int i16, boolean z16, long j16, i40.f0 f0Var) {
        ob(4, null);
        com.tencent.mm.plugin.lite.p.f135520a.d();
        WxaLiteAppInfo wxaLiteAppInfoX = com.tencent.mm.plugin.lite.logic.z0.r().x(str, null);
        if (wxaLiteAppInfoX != null) {
            LiteAppCenter.createStore(str, wxaLiteAppInfoX.path, wxaLiteAppInfoX.signatureKey, i16);
            if (f0Var != null) {
                f0Var.success();
                return;
            }
            return;
        }
        Map map = this.f63245n;
        Integer num = (Integer) ((ConcurrentHashMap) map).get(str);
        if (num == null) {
            ((ConcurrentHashMap) map).put(str, 1);
        } else {
            num.intValue();
        }
        if (j16 <= 0) {
            j16 = 20000;
        }
        Ka(str, false, 1, j16, null, new p0(this, str, i16, f0Var));
    }

    public String hc(String str, String str2, String str3) {
        com.tencent.mm.plugin.lite.w.initLib();
        return LiteAppCenter.getLiteAppVersion(str, str2, str3);
    }

    public Set ic() {
        com.tencent.mm.plugin.lite.logic.z0 z0VarR = com.tencent.mm.plugin.lite.logic.z0.r();
        z0VarR.getClass();
        return new CopyOnWriteArraySet(z0VarR.f135459f);
    }

    public void jd(Context context, i40.e0 e0Var) {
        if (Build.VERSION.SDK_INT >= 29 && !x8.K0(e0Var.f266646a)) {
            String str = e0Var.f266647b;
            if (str == null) {
                str = "";
            }
            if (LiteAppCenter.hasKeepAlive(e0Var.f266646a + "_" + str + "_", false)) {
                m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp hit keepAlive, ignore! appId:%s page:%s", e0Var.f266646a, str);
                return;
            }
            if (!e0Var.f266648c) {
                if (((ArrayList) this.f63243i).contains(e0Var.f266646a)) {
                    m2.j("MicroMsg.LiteAppFeatureService", "already open this liteapp, ignore preload appId:%s", e0Var.f266646a);
                    return;
                }
            }
            m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp appId:%s page:%s exclusive:%b keepAlive:%b", e0Var.f266646a, str, Boolean.valueOf(e0Var.f266649d), Boolean.valueOf(e0Var.f266650e));
            if (!LiteAppCenter.fontScaleFollowSystem) {
                LiteAppCenter.fontScale = is4.a.q(context);
            }
            ((rd5.t0) rd5.t0.f344539d).B(new x0(this, e0Var, str, context instanceof Activity ? (Activity) context : null));
        }
    }

    public final void je(Context context, Bundle bundle, boolean z16, boolean z17, LiteAppCenter.OpenExtraData openExtraData, i40.f0 f0Var) {
        int i16;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ((rd5.t0) rd5.t0.f344539d).B(new k(this, context, bundle, z16, z17, openExtraData, f0Var));
            return;
        }
        com.tencent.mm.plugin.lite.p.f135520a.b(4, new WxaLiteAppStartReport());
        if (!bundle.containsKey("appId")) {
            m2.e("MicroMsg.LiteAppFeatureService", "appId is required", null);
            f0Var.fail();
            return;
        }
        String string = bundle.getString("appId");
        if (!ya(context)) {
            Rd(context, f0Var);
            m2.e("MicroMsg.LiteAppFeatureService", "checkAndInitLib failed\u3002", null);
            return;
        }
        LiteAppReporter liteAppReporter = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(string);
        liteAppReporter.logStart(StartAction.START, new l(this));
        if (((ConcurrentHashMap) com.tencent.mm.plugin.lite.logic.z0.r().f135458e).containsKey(string)) {
            liteAppReporter.logStart(StartAction.START_BEFORE_LAST_CHECK_FINISHED);
        }
        boolean z18 = false;
        if (bundle.containsKey("keepAliveSeconds")) {
            i16 = bundle.getInt("keepAliveSeconds");
            m2.j("MicroMsg.LiteAppFeatureService", "keepAliveSeconds %d", Integer.valueOf(i16));
        } else {
            i16 = 0;
        }
        boolean z19 = bundle.containsKey("ignoreAlive") ? bundle.getBoolean("ignoreAlive") : false;
        if (i16 > 0) {
            StartAction startAction = StartAction.START_NEED_KEEP_ALIVE;
            liteAppReporter.logStart(startAction);
            if (z19) {
                liteAppReporter.logStart(startAction);
            }
        }
        if (z19) {
            liteAppReporter.logStart(StartAction.START_IGNORE_KEEP_ALIVE);
        }
        WxaLiteAppStartReport wxaLiteAppStartReport = new WxaLiteAppStartReport();
        wxaLiteAppStartReport.I = liteAppReporter;
        wxaLiteAppStartReport.f27524d = string;
        wxaLiteAppStartReport.f27529i = System.currentTimeMillis();
        String string2 = bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH, oa.b.INDEX);
        String string3 = bundle.getString("query", "");
        wxaLiteAppStartReport.f27526f = string2;
        wxaLiteAppStartReport.f27525e = string3;
        m2.j("MicroMsg.LiteAppFeatureService", "startLiteApp appId: " + string + ", page: " + string2, null);
        String str = string + "_" + string2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = f63236q;
        long jLongValue = map.containsKey(str) ? ((Long) map.get(str)).longValue() : 0L;
        if (jCurrentTimeMillis <= jLongValue || jCurrentTimeMillis - jLongValue > 500) {
            map.put(str, Long.valueOf(jCurrentTimeMillis));
        } else {
            m2.s("MicroMsg.LiteAppFeatureService", "reduplicate request key: %s, lasttime:%d, now:%d", str, Long.valueOf(jLongValue), Long.valueOf(jCurrentTimeMillis));
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1293L, 105L, 1L);
            g0Var.kvStat(21018, string + "," + jLongValue + "," + jCurrentTimeMillis);
            z18 = true;
        }
        if (z18) {
            liteAppReporter.logStart(StartAction.REPEATED_CLICK);
        } else {
            ge(context, bundle, z16, z17, wxaLiteAppStartReport, openExtraData, f0Var);
        }
    }

    public void ke(View view, Bundle bundle, boolean z16, boolean z17, com.tencent.mm.plugin.lite.s sVar, i40.s sVar2) {
        LiteAppCenter.OpenExtraData openExtraData;
        if (sVar != null) {
            openExtraData = new LiteAppCenter.OpenExtraData();
            openExtraData.store = sVar;
        } else {
            openExtraData = null;
        }
        pe(view, bundle, z16, z17, openExtraData, sVar2);
    }

    public int lb(String str, String str2, Object obj) {
        com.tencent.mm.plugin.lite.w.initLib();
        return LiteAppCenter.dispatchStore(str, str2, obj);
    }

    public void ld(Context context, String str, String str2, String str3) {
        if (!LiteAppCenter.fontScaleFollowSystem) {
            LiteAppCenter.fontScale = is4.a.q(context);
        }
        if (x8.K0(str3) || str3.equals("preloadLiteApp")) {
            i40.e0 e0Var = new i40.e0();
            e0Var.f266646a = str;
            e0Var.f266647b = str2;
            jd(context, e0Var);
            return;
        }
        m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp appId:%s path:%s task:%s", str, str2, str3);
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, LiteAppTaskPreloadReceiver.class);
        intent.addFlags(268435456);
        intent.putExtra("task", str3);
        intent.putExtra("appId", str);
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        a3.f181960a.sendBroadcast(intent);
    }

    public void le(View view, Bundle bundle, boolean z16, boolean z17, i40.s sVar) {
        pe(view, bundle, z16, z17, null, sVar);
    }

    public void ma(long j16, long j17, String str, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        x3.h(new v0(this, j16, str, j17, map, gVar));
    }

    public WxaLiteAppStartReport ob(int i16, WxaLiteAppStartReport wxaLiteAppStartReport) {
        if (wxaLiteAppStartReport == null) {
            wxaLiteAppStartReport = new WxaLiteAppStartReport();
        }
        return com.tencent.mm.plugin.lite.p.f135520a.b(i16, wxaLiteAppStartReport);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        m2.j("MicroMsg.LiteAppFeatureService", "LiteAppFeatureService OnCreate.", null);
        List list = com.tencent.mm.plugin.lite.w.f135846n;
        if (!LiteAppCenter.isInitialized) {
            LiteAppCenter.setWxaLiteAppCallback(new com.tencent.mm.plugin.lite.w());
            c5.b().a(new com.tencent.mm.plugin.lite.n0());
            LiteAppCenter.isInitialized = true;
        }
        if (a3.q()) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            w wVar = new w(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(wVar, 180000L, false);
        }
        a4.a(new l0(this));
        com.tencent.mm.plugin.lite.p.f135520a.e(new WxaLiteAppStartReport());
        if (a3.q() && !com.tencent.mm.sdk.platformtools.a0.c()) {
            r03.n nVar = r03.n.f341303a;
            if (!v9.f182560b && !v9.f182561c && !vs4.c.a()) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                m2.j("LiteAppTestService", "not test env", null);
            } else if (r03.n.f341306d) {
                m2.j("LiteAppTestService", "already_init", null);
            } else {
                boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_liteapp_enable_new_websocket, true);
                r03.n.f341307e = zNa;
                if (zNa) {
                    m2.j("LiteAppTestService", "use new websocket for test and load lib", null);
                    String strLibraryName = CronetLibraryLoader.libraryName();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strLibraryName);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/test/LiteAppTestService", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList.get(0));
                    ie0.a.f(obj, "com/tencent/mm/plugin/lite/test/LiteAppTestService", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("weapp_core");
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/lite/test/LiteAppTestService", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList2.get(0));
                    ie0.a.f(obj2, "com/tencent/mm/plugin/lite/test/LiteAppTestService", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                }
                r03.n.f341306d = true;
                com.tencent.mm.plugin.lite.w.initLib();
                LiteAppTestBroadcastReceiver liteAppTestBroadcastReceiver = new LiteAppTestBroadcastReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.tencent.mm.liteapp.test.INIT_CONNECTION");
                if (eo.h.a(33)) {
                    a3.f181960a.registerReceiver(liteAppTestBroadcastReceiver, intentFilter);
                } else {
                    a3.f181960a.registerReceiver(liteAppTestBroadcastReceiver, intentFilter, 2);
                }
                m2.j("LiteAppTestService", "garry test init receiver", null);
                sh5.b.a(false, false, null, null, 0, r03.k.f341301d, 31, null);
                boolean zM1 = x8.m1(com.tencent.mm.booter.s.b(a3.f181960a).a(".com.tencent.mm.debug.liteapp.testservice"), false);
                m2.j("LiteAppTestService", "assist serviceEnable " + zM1, null);
                if (zM1) {
                    LiteAppCenter.setTestServiceEnable(true);
                }
            }
        }
        if (a3.q()) {
            ja0.g0 g0Var = (ja0.g0) bv4.n0.c(ja0.g0.class);
            p03.c cVar = new p03.c();
            ((StatusThirdShareFeatureService) g0Var).getClass();
            h64.z0.f259496b.put("17", cVar);
        }
        MMCrashReportContents.U.f(new i$$a());
        MMBugReportContents.f50582k.f50786o.f(new i$$b());
    }

    public final void pe(View view, Bundle bundle, boolean z16, boolean z17, LiteAppCenter.OpenExtraData openExtraData, i40.s sVar) {
        boolean z18;
        boolean z19;
        int i16;
        boolean z26;
        long j16;
        LiteAppReporter liteAppReporter;
        com.tencent.mm.plugin.lite.p.f135520a.b(4, new WxaLiteAppStartReport());
        if (com.tencent.mm.plugin.lite.p.f135524e) {
            m2.j("MicroMsg.LiteAppFeatureService", "startLiteAppViewImpl debug syncCheck enable.", null);
            z18 = true;
            z19 = true;
        } else {
            z18 = z16;
            z19 = z17;
        }
        if (!(view instanceof WxaLiteAppBaseView)) {
            if (sVar != null) {
                sVar.fail();
                return;
            }
            return;
        }
        if (!bundle.containsKey("appId")) {
            if (sVar != null) {
                sVar.fail();
                return;
            }
            return;
        }
        String string = bundle.getString("appId");
        if (!ya(view.getContext())) {
            Rd(view.getContext(), null);
            m2.e("MicroMsg.LiteAppFeatureService", "checkAndInitLib failed\u3002", null);
            return;
        }
        LiteAppReporter liteAppReporter2 = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(string);
        liteAppReporter2.logStart(StartAction.START, new c1(this));
        if (((ConcurrentHashMap) com.tencent.mm.plugin.lite.logic.z0.r().f135458e).containsKey(string)) {
            liteAppReporter2.logStart(StartAction.START_BEFORE_LAST_CHECK_FINISHED);
        }
        WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) view;
        if (bundle.containsKey("keepAliveSeconds")) {
            i16 = bundle.getInt("keepAliveSeconds");
            wxaLiteAppBaseView.B = i16;
        } else {
            i16 = 0;
        }
        if (bundle.containsKey("ignoreAlive")) {
            z26 = bundle.getBoolean("ignoreAlive");
            wxaLiteAppBaseView.C = z26;
        } else {
            z26 = false;
        }
        if (bundle.containsKey("liteappReferrerInfo")) {
            wxaLiteAppBaseView.D = (LiteAppReferrerInfo) bundle.getParcelable("liteappReferrerInfo");
        } else {
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            liteAppReferrerInfo.scene = LiteAppOpenScene.APPVIEW;
            wxaLiteAppBaseView.D = liteAppReferrerInfo;
        }
        if (i16 > 0) {
            liteAppReporter2.logStart(StartAction.START_NEED_KEEP_ALIVE);
            if (z26) {
                liteAppReporter2.logStart(StartAction.START_KEEP_ALIVE_IGNORE_LAST);
            }
        }
        if (z26) {
            liteAppReporter2.logStart(StartAction.START_IGNORE_KEEP_ALIVE);
        }
        WxaLiteAppStartReport wxaLiteAppStartReport = new WxaLiteAppStartReport();
        wxaLiteAppStartReport.I = liteAppReporter2;
        wxaLiteAppBaseView.f27563d = liteAppReporter2;
        if (openExtraData != null) {
            String str = openExtraData.query;
            if (str != null) {
                wxaLiteAppBaseView.f27576t = str;
            }
            wxaLiteAppBaseView.setStore(openExtraData.store);
        } else {
            wxaLiteAppBaseView.setStore(null);
        }
        if (bundle.containsKey(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT)) {
            wxaLiteAppBaseView.f27580x = bundle.getBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT);
        }
        wxaLiteAppStartReport.f27524d = string;
        wxaLiteAppStartReport.f27529i = System.currentTimeMillis();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1293L, 90L, 1L);
        long j17 = bundle.getLong("timeout", 0L);
        WxaLiteAppInfo wxaLiteAppInfoX = z19 ? null : com.tencent.mm.plugin.lite.logic.z0.r().x(string, liteAppReporter2);
        if (z19 && (liteAppReporter = wxaLiteAppStartReport.I) != null) {
            liteAppReporter.logStart(StartAction.FORCE_SYNC_CHECK);
        }
        if (!com.tencent.mm.plugin.lite.logic.z0.r().G(string)) {
            if (wxaLiteAppInfoX != null) {
                wxaLiteAppStartReport.f27530m = false;
                if (z18) {
                    liteAppReporter2.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE);
                    Ka(string, z19, 2, j17 <= 0 ? 60000L : j17, liteAppReporter2, new d1(this, liteAppReporter2));
                }
                liteAppReporter2.logStart(StartAction.START_FROM_CACHE, 1L);
                Wc(bundle, wxaLiteAppStartReport, wxaLiteAppInfoX, wxaLiteAppBaseView, sVar);
                return;
            }
            m2.s("MicroMsg.LiteAppFeatureService", "get info return null, appid:" + string, null);
            g0Var.B(1293L, 92L, 1L);
            g0Var.kvStat(20979, string);
            wxaLiteAppStartReport.f27530m = true;
            wxaLiteAppStartReport.f27531n = System.currentTimeMillis();
            liteAppReporter2.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE);
            Ka(string, z19, 1, j17 > 0 ? j17 : 20000L, liteAppReporter2, new j(this, wxaLiteAppStartReport, liteAppReporter2, liteAppReporter2, bundle, wxaLiteAppBaseView, sVar));
            return;
        }
        String string2 = bundle.getString("appId");
        if (!com.tencent.mm.plugin.lite.logic.z0.r().G(string2)) {
            m2.e("MicroMsg.LiteAppFeatureService", "illegal pay liteapp appid: %s, start fail", string2);
            if (sVar != null) {
                sVar.fail();
                return;
            }
            return;
        }
        String string3 = bundle.getString("minVersion");
        if (string3 != null && wxaLiteAppInfoX != null && LiteAppCenter.versionGreater(string3, hc(wxaLiteAppInfoX.path, wxaLiteAppInfoX.appId, wxaLiteAppInfoX.signatureKey))) {
            z18 = true;
            z19 = true;
        }
        if (!z18 && z19) {
            m2.e("MicroMsg.LiteAppFeatureService", "illegal check update params, checkUpdate: %b, syncCheckUpdate: %b", Boolean.valueOf(z18), Boolean.valueOf(z19));
            if (sVar != null) {
                sVar.fail();
                return;
            }
            return;
        }
        if (z19) {
            wxaLiteAppStartReport.f27530m = true;
            wxaLiteAppStartReport.f27531n = System.currentTimeMillis();
            g0Var.B(1293L, 91L, 1L);
            Ca(bundle, string2, Boolean.valueOf(z19), wxaLiteAppStartReport, j17 > 0 ? j17 : 20000L, sVar, wxaLiteAppBaseView);
            return;
        }
        if (wxaLiteAppInfoX == null) {
            wxaLiteAppStartReport.f27530m = true;
            wxaLiteAppStartReport.f27531n = System.currentTimeMillis();
            g0Var.B(1293L, 92L, 1L);
            g0Var.kvStat(20979, string2);
            Ca(bundle, string2, Boolean.valueOf(z19), wxaLiteAppStartReport, j17 > 0 ? j17 : 20000L, sVar, wxaLiteAppBaseView);
            return;
        }
        wxaLiteAppStartReport.f27530m = false;
        if (z18) {
            wxaLiteAppStartReport.f27531n = System.currentTimeMillis();
            LiteAppReporter liteAppReporter3 = wxaLiteAppStartReport.I;
            if (liteAppReporter3 != null) {
                liteAppReporter3.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE);
            }
            j16 = 1;
            Ka(string2, z19, 2, j17 > 0 ? j17 : 60000L, wxaLiteAppStartReport.I, new s0(this, string2, wxaLiteAppStartReport));
        } else {
            j16 = 1;
        }
        LiteAppReporter liteAppReporter4 = wxaLiteAppStartReport.I;
        if (liteAppReporter4 != null) {
            liteAppReporter4.logStart(StartAction.START_FROM_CACHE, j16);
        }
        Wc(bundle, wxaLiteAppStartReport, wxaLiteAppInfoX, wxaLiteAppBaseView, sVar);
    }

    public boolean qc() {
        List list = com.tencent.mm.plugin.lite.w.f135846n;
        return LiteAppCenter.isInitialized && com.tencent.mm.plugin.lite.w.f135847o[0];
    }

    public void rd() {
        m2.j("MicroMsg.LiteAppFeatureService", "prepareLiteApp", null);
        com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
        if (com.tencent.mm.plugin.lite.p.f135521b.get()) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new q0(this));
    }

    public void sa(Context context, Uri uri) throws UnsupportedEncodingException {
        byte[] bArr = com.tencent.mm.plugin.lite.logic.i0.f135344a;
        if (uri == null) {
            m2.e("LiteAppDeepLinkProcessor", "processDeepLink: uri is null", null);
            return;
        }
        try {
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter == null) {
                m2.e("LiteAppDeepLinkProcessor", "processDeepLink: missing url query parameter", null);
            } else {
                String strDecode = URLDecoder.decode(queryParameter, ProtocolPackage.ServerEncoding);
                if (x8.K0(strDecode)) {
                    m2.e("LiteAppDeepLinkProcessor", "processDeepLink: missing url parameter", null);
                } else {
                    com.tencent.mm.plugin.lite.logic.i0.a(strDecode, true, 105, new com.tencent.mm.plugin.lite.logic.e0(strDecode, context));
                }
            }
        } catch (Exception e16) {
            m2.n("LiteAppDeepLinkProcessor", e16, "URL decode failed", new Object[0]);
        }
    }

    public List sb(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Long, LiteAppCenter.LVUICallback> entry : LiteAppCenter.mUICallback.entrySet()) {
            LiteAppCenter.LVUICallback value = entry.getValue();
            if (value.callback != null && (str2 = value.appId) != null && str2.equals(str)) {
                arrayList.add(entry.getKey());
            }
        }
        return arrayList;
    }

    public final JSONObject sd(String str) {
        final JSONObject jSONObject = new JSONObject();
        if (str != null && !str.isEmpty()) {
            try {
                return new JSONObject(str);
            } catch (Exception unused) {
                Arrays.stream(str.split("&")).filter(new i$$d()).forEach(new Consumer() { // from class: com.tencent.mm.feature.lite.i$$e
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) throws JSONException {
                        JSONObject jSONObject2 = jSONObject;
                        String[] strArrSplit = ((String) obj).split("=", 2);
                        try {
                            try {
                                jSONObject2.put(URLDecoder.decode(strArrSplit[0], rv.f32703b), URLDecoder.decode(strArrSplit[1], rv.f32703b));
                            } catch (Exception unused2) {
                            }
                        } catch (Exception unused3) {
                            jSONObject2.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                });
            }
        }
        return jSONObject;
    }

    public void se(com.tencent.mm.plugin.lite.api.p pVar, Intent intent, int i16) {
        if (i16 == 0) {
            intent.addFlags(268435456);
            intent.setClass(a3.f181960a, WxaLiteAppApiProxyUI.class);
            intent.putExtra("proxyui_action_code_key", 0);
            intent.putExtra("callback_id", vz2.j.a(pVar));
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/lite/LiteAppFeatureService", "startProxyUI", "(Lcom/tencent/mm/plugin/lite/api/LiteAppJsApi;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/lite/LiteAppFeatureService", "startProxyUI", "(Lcom/tencent/mm/plugin/lite/api/LiteAppJsApi;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    public String vb(String str) {
        String authUrl = LiteAppCenter.getAuthUrl("", str, "", false);
        if (authUrl == null || authUrl.isEmpty()) {
            WxaLiteAppInfo wxaLiteAppInfoX = com.tencent.mm.plugin.lite.logic.z0.r().x(str, null);
            if (wxaLiteAppInfoX != null) {
                authUrl = LiteAppCenter.getAuthUrl(wxaLiteAppInfoX.path, str, wxaLiteAppInfoX.signatureKey, false);
            } else {
                m2.e("MicroMsg.LiteAppFeatureService", "WxaLiteAppInfo is null", null);
            }
        }
        if (authUrl == null || authUrl.isEmpty()) {
            m2.e("MicroMsg.LiteAppFeatureService", "GetAuthUrl is null or empty", null);
        }
        return authUrl;
    }

    public boolean we(String str) {
        com.tencent.mm.plugin.lite.w.initLib();
        return LiteAppCenter.storeIsAlive(str);
    }

    public void xd(long j16, long j17, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.lite.w.initLib();
        LiteAppCenter.publishGlobalEvent(j16, j17, str, jSONObject);
    }

    public final boolean ya(Context context) {
        if (!com.tencent.mm.sdk.platformtools.a0.c()) {
            com.tencent.mm.plugin.lite.w.initLib();
            return true;
        }
        boolean zA = com.tencent.mm.plugin.lite.w.a();
        if (zA) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("kInitLibCheckPref", 0).edit();
            editorEdit.putLong("kInitLibCheckKvKey", 0L);
            editorEdit.apply();
        } else {
            m2.e("MicroMsg.LiteAppFeatureService", "checkAndInitLib failed\u3002", null);
        }
        return zA;
    }

    public boolean yc(String str) {
        if (!com.tencent.mm.plugin.lite.w.a()) {
            return false;
        }
        boolean zD = com.tencent.mm.plugin.lite.logic.z0.r().D(str, true);
        if (!zD) {
            com.tencent.mm.plugin.lite.logic.z0.r().L(str, true, false, 21, 0L);
        }
        return zD;
    }
}
