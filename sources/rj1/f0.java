package rj1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.autogen.mmdata.rpt.NewBizPreloadReportStruct;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.l1;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.s2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.x2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.y2;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.storage.i1;
import com.tencent.mm.ui.conversation.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import nt0.w1;
import org.json.JSONObject;
import rg0.j1;
import wq4.jp1;

/* loaded from: classes6.dex */
public final class f0 implements sj1.u {

    /* renamed from: g */
    public static final d3 f346480g = new d3();

    /* renamed from: h */
    public static final d3 f346481h = new d3();

    /* renamed from: i */
    public static final y3 f346482i = new y3(y2.a(), 60);

    /* renamed from: d */
    public final oh5.g f346483d = oh5.h.a(new a0(this));

    /* renamed from: e */
    public final ConcurrentHashMap f346484e = new ConcurrentHashMap();

    /* renamed from: f */
    public final long f346485f = 15000;

    public f0() {
        oh5.h.a(z.f346537d);
    }

    public void A(int i16, int i17, int i18) {
        NewBizPreloadReportStruct newBizPreloadReportStruct = new NewBizPreloadReportStruct();
        newBizPreloadReportStruct.f56746d = i16;
        newBizPreloadReportStruct.f56747e = newBizPreloadReportStruct.b("NetType", w4.y(a3.f181960a) ? "wifi" : w4.r(a3.f181960a) ? "5g" : w4.q(a3.f181960a) ? "4g" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : LiteAppCenter.FRAMEWORK_TYPE_NONE, true);
        newBizPreloadReportStruct.f56748f = i17;
        newBizPreloadReportStruct.f56749g = i18;
        newBizPreloadReportStruct.k();
    }

    public void C(int i16, int i17, int i18, float f16, int i19, int i26) {
        NewBizPreloadReportStruct newBizPreloadReportStruct = new NewBizPreloadReportStruct();
        newBizPreloadReportStruct.f56746d = i16;
        newBizPreloadReportStruct.f56747e = newBizPreloadReportStruct.b("NetType", w4.y(a3.f181960a) ? "wifi" : w4.r(a3.f181960a) ? "5g" : w4.q(a3.f181960a) ? "4g" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : LiteAppCenter.FRAMEWORK_TYPE_NONE, true);
        newBizPreloadReportStruct.f56753k = i17;
        newBizPreloadReportStruct.f56754l = i18;
        newBizPreloadReportStruct.f56755m = (long) (f16 * 100);
        newBizPreloadReportStruct.f56756n = i19;
        newBizPreloadReportStruct.f56757o = i26;
        newBizPreloadReportStruct.k();
    }

    public void G(int i16, int i17, int i18, int i19) {
        NewBizPreloadReportStruct newBizPreloadReportStruct = new NewBizPreloadReportStruct();
        newBizPreloadReportStruct.f56746d = i16;
        newBizPreloadReportStruct.f56747e = newBizPreloadReportStruct.b("NetType", w4.y(a3.f181960a) ? "wifi" : w4.r(a3.f181960a) ? "5g" : w4.q(a3.f181960a) ? "4g" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : LiteAppCenter.FRAMEWORK_TYPE_NONE, true);
        newBizPreloadReportStruct.f56750h = i17;
        newBizPreloadReportStruct.f56752j = i19;
        newBizPreloadReportStruct.f56751i = i18;
        newBizPreloadReportStruct.k();
    }

    public void H(String str, jp1 jp1Var) {
        if (jp1Var == null || x8.K0(str)) {
            StringBuilder sb6 = new StringBuilder("liveInfo == null? ");
            sb6.append(jp1Var == null);
            sb6.append(", exportId empty? ");
            sb6.append(x8.K0(str));
            m2.j("MicroMsg.BrandServiceImpl", sb6.toString(), null);
            return;
        }
        j().D(("Biz_" + j1.b().j() + "_LivesInfo") + '_' + str, jp1Var.toByteArray());
    }

    public void K(String chatName) {
        kotlin.jvm.internal.o.g(chatName, "chatName");
        this.f346484e.put(chatName, Long.valueOf(System.currentTimeMillis()));
    }

    public void L(Context context, di5.l lVar) {
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        e0 e0Var = new e0(this, lVar);
        ((h90.z0) u0Var).getClass();
        yp3.k0.b(context, 256L, true, e0Var);
    }

    public boolean M(Context context, String url, int i16, boolean z16, int i17, int i18, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(intent, "intent");
        return p1.q(context, url, i16, z16, i17, i18, intent, 0, null, false, y61.h.CTRL_INDEX, null);
    }

    public boolean N(Context context, String url, int i16, boolean z16, int i17, int i18, Intent intent, int i19, sj1.t result) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(result, "result");
        return p1.q(context, url, i16, z16, i17, i18, intent, i19, result, false, 512, null);
    }

    public String a(String str, int i16, int i17, int i18) {
        return rn0.f0.a(str, i16, i17, i18);
    }

    public void b(String str, int i16, int i17, int i18, Object... vals) {
        kotlin.jvm.internal.o.g(vals, "vals");
        ArrayList arrayList = new ArrayList();
        sj1.b0 b0Var = new sj1.b0();
        b0Var.f356750a = str;
        b0Var.f356752c = i18;
        arrayList.add(b0Var);
        m2.j("MicroMsg.BrandServiceImpl", "addToGeneralPreload preloadType:" + i16, null);
        if (i16 == 1) {
            ((c1) ((sj1.f0) j1.s(sj1.f0.class))).i(arrayList);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        sj1.f0 f0Var = (sj1.f0) j1.s(sj1.f0.class);
        u uVar = new u(jCurrentTimeMillis, this);
        ((c1) f0Var).getClass();
        x2 x2Var = x2.f89097a;
        ((rd5.t0) rd5.t0.f344539d).h(new s2(jCurrentTimeMillis, uVar), "MicroMsg.WebPrefetcherCallbackManager");
        ((c1) ((sj1.f0) j1.s(sj1.f0.class))).g(jCurrentTimeMillis, arrayList);
    }

    public void c(String url, int i16, int i17, String str, Object... vals) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(vals, "vals");
        String strH = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.h(url);
        d3 d3Var = f346480g;
        if (d3Var.n(strH)) {
            return;
        }
        d3Var.m(strH);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        m2.j("MicroMsg.BrandServiceImpl", "preloadData: addToPreload:" + strH + ", " + url + ", openScene=" + i17 + ", userName=" + str2, null);
        ((rd5.t0) rd5.t0.f344539d).h(new v(url, i16, i17, str2, vals, this), "tmplPreload");
    }

    public void d(String url, int i16, int i17, Object... vals) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(vals, "vals");
        c(url, i16, i17, null, vals);
    }

    public void e(String str, String str2, String event, String str3) {
        kotlin.jvm.internal.o.g(event, "event");
        w wVar = new w(str, str2, event, str3);
        long jCurrentTimeMillis = System.currentTimeMillis() - com.tencent.mm.plugin.biz.q.f88451d;
        if (jCurrentTimeMillis >= this.f346485f) {
            wVar.invoke();
            return;
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        ((rd5.t0) rd5.t0.f344539d).j(new d0(wVar), Math.max(this.f346485f - jCurrentTimeMillis, 5000L));
    }

    public jp1 f(String str) {
        byte[] bArrJ = j().j(("Biz_" + j1.b().j() + "_LivesInfo") + '_' + str);
        if (bArrJ == null || bArrJ.length == 0) {
            return null;
        }
        try {
            jp1 jp1Var = new jp1();
            jp1Var.parseFrom(bArrJ);
            return jp1Var;
        } catch (IOException e16) {
            m2.e("MicroMsg.BrandServiceImpl", "parse finderLive fail, parseFrom:%s", e16.getMessage());
            return null;
        }
    }

    public long g(String chatName) {
        kotlin.jvm.internal.o.g(chatName, "chatName");
        Long l16 = (Long) this.f346484e.get(chatName);
        if (l16 == null) {
            return -1L;
        }
        return l16.longValue();
    }

    public String h(String str) {
        return com.tencent.mm.pluginsdk.model.z.f179182a.e(str);
    }

    public int i(String str) {
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        if (str == null) {
            return 0;
        }
        return com.tencent.mm.pluginsdk.model.z.f179184c.o("live_scene-".concat(str), 0);
    }

    public final r4 j() {
        return (r4) ((oh5.n) this.f346483d).getValue();
    }

    public int k() {
        Integer num;
        if (((sj1.r) bv4.n0.c(sj1.r.class)) == null || (num = (Integer) r3.f195168p1.get("officialaccounts")) == null) {
            return -1;
        }
        return num.intValue();
    }

    public String l(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.n(url);
    }

    public boolean m() {
        return wk5.i0.n("CN", j1.u().d().u(274436, "CN"), true);
    }

    public boolean n(String str) {
        if (str != null) {
            return vk4.i.l(str);
        }
        return false;
    }

    public boolean o(String str) {
        if (str != null) {
            return vk4.i.o(str);
        }
        return false;
    }

    public boolean p() {
        if (j1.a()) {
            return m() || (w1.j() & 256) != 0;
        }
        return false;
    }

    public void q(Context context, String str, String str2, int i16, int i17, String str3, jp1 jp1Var) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.pluginsdk.model.z.f179182a.n(context, str, str2, null, i16, i17, null, str3, jp1Var, null, null, null, null, null);
    }

    public void r(Context context, String str, String str2, int i16, int i17, jp1 jp1Var) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.pluginsdk.model.z.f179182a.o(context, str, str2, null, i16, i17, (7936 & 64) != 0 ? null : null, (7936 & 128) != 0 ? null : jp1Var, (7936 & 256) != 0 ? null : null, (7936 & 512) != 0 ? null : null, (7936 & 1024) != 0 ? null : null, (7936 & 2048) != 0 ? null : null, (7936 & 4096) != 0 ? null : null);
    }

    public void s(Context context, JSONObject jSONObject, HashMap ret) {
        String message;
        kotlin.jvm.internal.o.g(ret, "ret");
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("item_show_type");
        Bundle bundle = new Bundle();
        if (iOptInt == 5) {
            sk4.b bVar = sk4.b.f357052a;
            if (bVar.a()) {
                m2.j("MicroMsg.MPVideoPreviewDataMgr", "saveVideo openwebviewusefastload", null);
                String strOptString = jSONObject.optString(TPReportKeys.Common.COMMON_VID);
                if (x8.K0(strOptString)) {
                    m2.j("MicroMsg.MPVideoPreviewDataMgr", "saveVideo openwebviewusefastload vid null", null);
                } else {
                    int iK = (int) x8.K(jSONObject.optString("videoInitialTime"), 0.0f);
                    String strOptString2 = jSONObject.optString("videoInitialSnapshot");
                    if (x8.K0(strOptString2)) {
                        m2.j("MicroMsg.MPVideoPreviewDataMgr", "saveVideo openwebviewusefastload bitmap null", null);
                    } else {
                        r4 r4Var = (r4) sk4.b.f357054c.i();
                        r4Var.x("MicroMsg.MPVideoPreviewDataMgr_" + strOptString + "_playTime", iK);
                        r4Var.y("MicroMsg.MPVideoPreviewDataMgr_" + strOptString + "_expire", (System.currentTimeMillis() / 1000) + 600);
                        r4Var.A("MicroMsg.MPVideoPreviewDataMgr_" + strOptString + "_bitmap", strOptString2);
                        bVar.d(strOptString);
                    }
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1061L, 21L, 1L, false);
        }
        bundle.putString("url", jSONObject.optString("url"));
        bundle.putInt("item_show_type", jSONObject.optInt("item_show_type"));
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
        bundle.putInt("subscene", jSONObject.optInt("subscene"));
        bundle.putInt("openType", jSONObject.optInt("openType"));
        bundle.putString("biz_video_channel_session_id", jSONObject.optString("channelSessionId"));
        sj1.t tVar = new sj1.t();
        Intent intent = new Intent();
        intent.putExtra("immersiveUIStyle", jSONObject.optBoolean("immersiveUIStyle", false) ? 1 : 0);
        ((f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
        intent.putExtra("kBizSessionId", i1.f183472b);
        int i16 = bundle.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        int i17 = bundle.getInt("subscene", 10000);
        String string = bundle.getString("url");
        if (((f0) ((sj1.u) j1.s(sj1.u.class))).o(string)) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            ((f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            string = rn0.f0.a(string, i16, i17, iCurrentTimeMillis);
        }
        ret.put(oa.b.SUCCESS, Boolean.valueOf(((f0) ((sj1.u) j1.s(sj1.u.class))).N(context, string, bundle.getInt("item_show_type"), bundle.getBoolean("isNativePage"), i16, i17, intent, bundle.getInt("openType"), tVar)));
        if (tVar.f356793a || (message = tVar.f356794b) == null) {
            return;
        }
        kotlin.jvm.internal.o.f(message, "message");
        ret.put("desc", message);
    }

    public void v(int i16) {
        AtomicBoolean atomicBoolean = p1.f89026b;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        if (i16 != 10000) {
            Looper.myQueue().addIdleHandler(new l1(i16));
            return;
        }
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        p1.f89025a.o(i16);
        atomicBoolean.set(false);
    }

    public void w(List items, int i16) {
        kotlin.jvm.internal.o.g(items, "items");
        ArrayList arrayList = new ArrayList();
        Iterator it = items.iterator();
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strH = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.h((String) ((List) next).get(0));
            d3 d3Var = f346480g;
            if (d3Var.n(strH)) {
                z16 = false;
            } else {
                d3Var.m(strH);
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            if (m2.g() == 0) {
                StringBuilder sb6 = new StringBuilder("preloadData: preloadByIdAndUrls:");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.h((String) ((List) it5.next()).get(0)));
                }
                sb6.append(arrayList2);
                m2.j("MicroMsg.BrandServiceImpl", sb6.toString(), null);
            }
            ((rd5.t0) rd5.t0.f344539d).h(new b0(arrayList, i16), "tmplPreload");
        }
    }

    public void x(int i16, List list) {
        if (!p1.e(i16)) {
            m2.s("MicroMsg.BrandServiceImpl", "preloadWebView can not preload scene: %d", Integer.valueOf(i16));
            return;
        }
        m2.j("MicroMsg.BrandServiceImpl", "preloadWebView openScene: " + i16 + ", itemShowTypeList: " + list, null);
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        p1.f89025a.g(i16, com.tencent.mm.pluginsdk.model.c.f178957a.a());
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p1.k(p1.f89025a.j(((Number) it.next()).intValue()));
            }
        }
    }
}
