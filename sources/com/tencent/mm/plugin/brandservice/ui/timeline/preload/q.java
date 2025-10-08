package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f89041a;

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f89042b;

    /* renamed from: c, reason: collision with root package name */
    public static final bu0.h2 f89043c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedList f89044d;

    /* renamed from: e, reason: collision with root package name */
    public static int f89045e;

    /* renamed from: f, reason: collision with root package name */
    public static String f89046f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f89047g;

    /* renamed from: h, reason: collision with root package name */
    public static final rj.l f89048h;

    static {
        q qVar = new q();
        f89041a = qVar;
        f89042b = oh5.h.a(h.f88925d);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f89043c = new bu0.h2(600000);
        f89044d = new LinkedList();
        f89045e = 1;
        f89046f = "";
        c71.v1 v1VarN = c71.v1.n();
        qVar.d();
        v1VarN.getClass();
        String str2 = t3.b() ? z9.f182649a : z9.f182651c;
        kotlin.jvm.internal.o.d(str2);
        Bundle bundle = new Bundle();
        bundle.putBoolean("abTest", qVar.d());
        com.tencent.mm.ipcinvoker.f.a(str2, bundle, e.f88857d, null);
        String PROCESS_APPBRAND0 = z9.f182654f;
        kotlin.jvm.internal.o.f(PROCESS_APPBRAND0, "PROCESS_APPBRAND0");
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("abTest", qVar.d());
        com.tencent.mm.ipcinvoker.f.a(PROCESS_APPBRAND0, bundle2, f.f88911d, null);
        f89048h = new rj.l(10);
    }

    public static final void a(q qVar) {
        int iOptInt;
        synchronized (qVar) {
            LinkedList linkedList = f89044d;
            if (x8.L0(linkedList) || f89045e != 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "doFetch fetchQueue null, jsContextStatus = " + f89045e, null);
                return;
            }
            try {
                g gVar = (g) linkedList.poll();
                if (gVar != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "doFetch fetchData = " + gVar, null);
                    JSONObject jSONObject = new JSONObject();
                    int iOptInt2 = gVar.f88920b;
                    if (!x8.K0(gVar.f88921c)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(gVar.f88921c);
                            iOptInt2 = jSONObject2.optInt("itemshowType");
                            iOptInt = jSONObject2.optInt("preloadType");
                        } catch (Exception unused) {
                        }
                        jSONObject.put("itemShowType", iOptInt2);
                        jSONObject.put("preloadType", iOptInt);
                        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 90);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] doFetch url = " + gVar.f88919a + "   json:" + jSONObject, null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1379L, 50L, 1L, false);
                        j3 j3Var = j3.f88961a;
                        lh4.a aVar = gVar.f88922d;
                        String string = jSONObject.toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        j3Var.g(aVar, "fetch", ph5.c0.i(gVar.f88919a, string), k.f88968d);
                    }
                    iOptInt = 0;
                    jSONObject.put("itemShowType", iOptInt2);
                    jSONObject.put("preloadType", iOptInt);
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 90);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] doFetch url = " + gVar.f88919a + "   json:" + jSONObject, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1379L, 50L, 1L, false);
                    j3 j3Var2 = j3.f88961a;
                    lh4.a aVar2 = gVar.f88922d;
                    String string2 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    j3Var2.g(aVar2, "fetch", ph5.c0.i(gVar.f88919a, string2), k.f88968d);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizVideoPreloadLogic", e16, "", new Object[0]);
            }
        }
    }

    public final synchronized void b(String str, String str2, long j16, long j17, int i16) {
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] cacheVideo url error", null);
            return;
        }
        String strL = c71.v1.n().l(str2);
        rj.l lVar = f89048h;
        if (lVar.get(strL) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] cacheVideo lruList contains", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", str2);
        bundle.putLong("position", j16);
        bundle.putLong("length", j17);
        bundle.putBoolean("useThumbPlayer", true);
        bundle.putInt("videoType", i16);
        lVar.put(strL, bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] cacheVideo lruList.size = " + lVar.size() + ", position=" + j16 + ", length=" + j17 + ", videoType=" + i16 + ", url=" + str2, null);
        if (!f89047g) {
            c(str);
        }
    }

    public final synchronized void c(String str) {
        rj.l lVar = f89048h;
        if (lVar.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] doCacheVideo lruList is empty", null);
            f89047g = false;
            return;
        }
        f89047g = true;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Set setKeySet = lVar.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "keySet(...)");
        String str2 = (String) ph5.n0.f0(setKeySet);
        if (str2 == null) {
            return;
        }
        Bundle bundle = (Bundle) lVar.get(str2);
        if (bundle == null) {
            return;
        }
        h0Var.f292782d = bundle;
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new j(str, h0Var, null), 3, null);
    }

    public final boolean d() {
        return ((Boolean) f89042b.getValue()).booleanValue();
    }

    public final void e(String str, int i16, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "preloadVideo itemShowType:" + i16, null);
        if (d() && str != null) {
            if (vk4.i.l(str) || vk4.i.m(str)) {
                String strK = d.k(str);
                bu0.h2 h2Var = f89043c;
                if (h2Var.b(strK)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] preloadLimiter contains id = ".concat(strK), null);
                } else {
                    h2Var.a(strK);
                    kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new p(str, i16, str2, null), 2, null);
                }
            }
        }
    }
}
