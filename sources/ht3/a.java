package ht3;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ft3.a0;
import ft3.b0;
import ft3.c;
import ft3.c0;
import ft3.d;
import ft3.d0;
import ft3.e;
import ft3.e0;
import ft3.f;
import ft3.f0;
import ft3.g;
import ft3.g0;
import ft3.h;
import ft3.h0;
import ft3.i;
import ft3.i0;
import ft3.j;
import ft3.j0;
import ft3.k;
import ft3.k0;
import ft3.l;
import ft3.l0;
import ft3.m;
import ft3.m0;
import ft3.n;
import ft3.n0;
import ft3.o;
import ft3.o0;
import ft3.p;
import ft3.p0;
import ft3.q;
import ft3.q0;
import ft3.r0;
import ft3.s;
import ft3.s0;
import ft3.t;
import ft3.t0;
import ft3.u;
import ft3.u0;
import ft3.v;
import ft3.v0;
import ft3.w;
import ft3.w0;
import ft3.x;
import ft3.x0;
import ft3.y;
import ft3.y0;
import ft3.z;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f264810a = new a();

    /* renamed from: b */
    public static final AtomicInteger f264811b = new AtomicInteger(0);

    /* renamed from: c */
    public static final Map f264812c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("adAddDownloadTask", d.class);
        linkedHashMap.put("adLaunchApplicationByAppId", e.class);
        linkedHashMap.put("adDowngrade", f.class);
        linkedHashMap.put("adGetCoupon", g.class);
        linkedHashMap.put("adFollowBrandUser", h.class);
        linkedHashMap.put("adFollowFinderUser", i.class);
        linkedHashMap.put("adGetAdChannelAppInfo", j.class);
        linkedHashMap.put("adGetDynamicCanvas", k.class);
        linkedHashMap.put("adGetDynamicCanvasExtra", l.class);
        linkedHashMap.put("adGetLocation", m.class);
        linkedHashMap.put("adInstallDownloadTask", n.class);
        linkedHashMap.put("adJumpWeApp", o.class);
        linkedHashMap.put("adLaunchApp", p.class);
        linkedHashMap.put("adMakeSmartPhone", q.class);
        linkedHashMap.put("adOpenAuthManagementUI", s.class);
        linkedHashMap.put("adOpenBusinessChat", t.class);
        linkedHashMap.put("adOpenBrandChatUI", u.class);
        linkedHashMap.put("adOpenCouponHomeUI", v.class);
        linkedHashMap.put("adOpenCustomerServiceChat", w.class);
        linkedHashMap.put("adOpenEmojiStore", x.class);
        linkedHashMap.put("adOpenFinderDetailUI", y.class);
        linkedHashMap.put("adOpenFinderLiveUI", z.class);
        linkedHashMap.put("adOpenFinderProfileUI", a0.class);
        linkedHashMap.put("adOpenLocationPage", b0.class);
        linkedHashMap.put("adOpenBrandProfileUI", c0.class);
        linkedHashMap.put("adOpenScanner", d0.class);
        linkedHashMap.put("adOpenWebView", e0.class);
        linkedHashMap.put("adOperateDownloadTask", f0.class);
        linkedHashMap.put("adQueryBrandContactState", g0.class);
        linkedHashMap.put("adQueryDownloadTask", h0.class);
        linkedHashMap.put("adQueryFinderLivingNoticeState", i0.class);
        linkedHashMap.put("adQueryFinderLiveState", j0.class);
        linkedHashMap.put("adQueryFinderUserInfo", k0.class);
        linkedHashMap.put("adQueryHbCoverState", l0.class);
        linkedHashMap.put("adRecordPageState", m0.class);
        linkedHashMap.put("adReportAdChannel", n0.class);
        linkedHashMap.put("adRequestAppointment", o0.class);
        linkedHashMap.put("adRequestPhoneNumber", p0.class);
        linkedHashMap.put("adScanQRCode", q0.class);
        linkedHashMap.put("adShareToFriend", r0.class);
        linkedHashMap.put("adShareToTimeline", s0.class);
        linkedHashMap.put("adShowPhoneNumberMenu", t0.class);
        linkedHashMap.put("adShowPhoneRequestDialog", u0.class);
        linkedHashMap.put("adStartApkWatcher", v0.class);
        linkedHashMap.put("adStartAppMarket", w0.class);
        linkedHashMap.put("adStopApkWatcher", x0.class);
        linkedHashMap.put("adSubscribeFinderLivingNotice", y0.class);
        linkedHashMap.put("adHalfScreenExpandToTop", c.class);
        f264812c = linkedHashMap;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("registerAll", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
        SnsMethodCalculate.markStartTimeMs("getJsApis", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) f264812c).entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        SnsMethodCalculate.markEndTimeMs("getJsApis", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
        LiteAppCenter.addJsApi("wxalite0c45e912005759856ea55eb382e8c509", linkedHashMap);
        SnsMethodCalculate.markEndTimeMs("registerAll", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("registerOfflineTask", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        gt3.a aVar = new gt3.a();
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        z0 z0VarR = z0.r();
        z0VarR.getClass();
        if (x8.K0("wxalite0c45e912005759856ea55eb382e8c509")) {
            m2.e("MicroMsg.LiteApp.LiteAppLogic", "appId null.", null);
        } else {
            m2.j("MicroMsg.LiteApp.LiteAppLogic", "registerOfflineResourceCallback appId:%s", "wxalite0c45e912005759856ea55eb382e8c509");
            HashMap map = z0VarR.f135469p;
            HashSet hashSet = (HashSet) map.get("wxalite0c45e912005759856ea55eb382e8c509");
            if (hashSet == null) {
                HashSet hashSet2 = new HashSet();
                hashSet2.add(aVar);
                map.put("wxalite0c45e912005759856ea55eb382e8c509", hashSet2);
            } else {
                hashSet.add(aVar);
            }
        }
        SnsMethodCalculate.markEndTimeMs("registerOfflineTask", "com.tencent.mm.plugin.sns.ad.liteapp.register.AdLiteJsApiRegister");
    }
}
