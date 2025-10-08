package mt3;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nr3.c5;
import nr3.o3;
import nr3.s3;
import nr3.t3;
import nr3.x4;
import nr3.z4;
import wq4.c3;

/* loaded from: classes4.dex */
public class a1 implements j0 {

    /* renamed from: z */
    public static final Set f306584z;

    /* renamed from: j */
    public final int f306594j;

    /* renamed from: n */
    public Activity f306598n;

    /* renamed from: r */
    public final boolean f306602r;

    /* renamed from: s */
    public final boolean f306603s;

    /* renamed from: t */
    public final String f306604t;

    /* renamed from: u */
    public final u f306605u;

    /* renamed from: v */
    public final boolean f306606v;

    /* renamed from: w */
    public final boolean f306607w;

    /* renamed from: a */
    public final HashMap f306585a = new HashMap();

    /* renamed from: b */
    public final HashSet f306586b = new HashSet();

    /* renamed from: c */
    public final Map f306587c = new HashMap();

    /* renamed from: d */
    public final Map f306588d = new HashMap();

    /* renamed from: e */
    public final Map f306589e = new HashMap();

    /* renamed from: f */
    public final HashSet f306590f = new HashSet();

    /* renamed from: g */
    public final Map f306591g = new HashMap();

    /* renamed from: h */
    public final Map f306592h = new HashMap();

    /* renamed from: i */
    public final Map f306593i = new HashMap();

    /* renamed from: k */
    public final Map f306595k = new HashMap();

    /* renamed from: l */
    public int f306596l = 0;

    /* renamed from: m */
    public View f306597m = null;

    /* renamed from: o */
    public final Map f306599o = new HashMap();

    /* renamed from: p */
    public final HashMap f306600p = new HashMap();

    /* renamed from: q */
    public final HashSet f306601q = new HashSet();

    /* renamed from: x */
    public int f306608x = -1;

    /* renamed from: y */
    public boolean f306609y = false;

    static {
        new HashMap();
        f306584z = Collections.synchronizedSet(new HashSet());
    }

    public a1(Activity activity, int i16) {
        this.f306594j = 0;
        this.f306602r = false;
        this.f306603s = false;
        this.f306606v = true;
        this.f306607w = true;
        this.f306594j = i16;
        this.f306598n = activity;
        try {
            boolean z16 = activity instanceof ImproveSnsTimelineUI;
            this.f306602r = z16;
            boolean zM = m();
            this.f306603s = zM;
            m2.j("MicroMsg.SnsAdStatistic", "init, isImproveTimeLineUI=" + z16 + ", isEnableFreqLimit=" + zM + ", source=" + i16, null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsAdStatistic", "SnsAdStatistic, exp=" + th6, null);
        }
        try {
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f306605u = new u();
            m2.j("MicroMsg.SnsAdStatistic", "init devInfo, cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        } catch (Throwable th7) {
            m2.e("MicroMsg.SnsAdStatistic", "SnsAdStatistic, devInfo exp=" + th7, null);
        }
        if (i16 == 0) {
            String strH = pw3.l0.H();
            boolean z18 = x8.f182599a;
            strH = strH == null ? "" : strH;
            this.f306604t = strH;
            m2.j("MicroMsg.SnsAdStatistic", "timelineSessionId=".concat(strH), null);
        }
        boolean z19 = pw3.l0.l0(iw1.c0.clicfg_ad_enable_cache_exposure_count, 1) == 1;
        this.f306606v = z19;
        m2.j("AdExposureCountCache", "init, isExpCacheExposureCount=" + z19, null);
        if (!z19) {
            Map map = y0.f306881a;
            synchronized (y0.class) {
                SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                ((HashMap) y0.f306881a).clear();
                m2.j("AdExposureCountCache", "clear", null);
                SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
            }
        }
        boolean z26 = pw3.l0.l0(iw1.c0.clicfg_ad_exposure_report_check_video_type, 1) == 1;
        this.f306607w = z26;
        if (!z26) {
            SnsMethodCalculate.markStartTimeMs("idKey", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 44);
            SnsMethodCalculate.markEndTimeMs("idKey", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        }
        m2.j("MicroMsg.SnsAdStatistic", "init, isCheckVideoType=" + z26, null);
    }

    public static boolean m() {
        SnsMethodCalculate.markStartTimeMs("isEnableFreqLimit", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ad_enable_report_freq_limit, 0);
        m2.j("MicroMsg.SnsAdStatistic", "is expt enableFreqLimit=" + iSa, null);
        boolean z16 = iSa > 0;
        SnsMethodCalculate.markEndTimeMs("isEnableFreqLimit", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return z16;
    }

    public void A(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("updatePlayStartTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markStartTimeMs("updatePlayStartTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        x3.h(new t0(this, j16, j17, false));
        SnsMethodCalculate.markEndTimeMs("updatePlayStartTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markEndTimeMs("updatePlayStartTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void B(long j16, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateVideo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markStartTimeMs("updateVideo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        x3.h(new r0(this, j16, i16, z16, false));
        SnsMethodCalculate.markEndTimeMs("updateVideo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markEndTimeMs("updateVideo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void C(long j16, boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateVideoAutoPlayImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markStartTimeMs("updateVideoAutoPlayImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        Long lValueOf = Long.valueOf(j16);
        Map map = this.f306591g;
        b1 b1Var = map.containsKey(lValueOf) ? (b1) map.get(Long.valueOf(j16)) : new b1("timeline");
        if (z16) {
            b1Var.f306647i.f314651e = 2;
        } else {
            b1Var.f306647i.f314651e = 1;
        }
        b1Var.f306647i.f314652f = i16;
        map.put(Long.valueOf(j16), b1Var);
        SnsMethodCalculate.markEndTimeMs("updateVideoAutoPlayImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markEndTimeMs("updateVideoAutoPlayImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void D(long j16, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateVideoImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        E(j16, i16, z16, false);
        SnsMethodCalculate.markEndTimeMs("updateVideoImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void E(long j16, int i16, boolean z16, boolean z17) {
        b1 b1Var;
        SnsMethodCalculate.markStartTimeMs("updateVideoImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        Map map = this.f306591g;
        if (((HashMap) map).containsKey(Long.valueOf(j16))) {
            b1Var = (b1) ((HashMap) map).get(Long.valueOf(j16));
        } else {
            b1Var = new b1("timeline");
        }
        pw3.x0.t0(j16);
        if (i16 > 0) {
            b1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setDuration", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
            b1Var.f306647i.f314650d = i16;
            SnsMethodCalculate.markEndTimeMs("setDuration", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
        }
        b1Var.f306640b = z16 ? 1 : 0;
        ((HashMap) map).put(Long.valueOf(j16), b1Var);
        SnsMethodCalculate.markEndTimeMs("updateVideoImpl", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void a(String str, i0 i0Var) {
        Map map = this.f306592h;
        SnsMethodCalculate.markStartTimeMs("addAdRemovedListener", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        if (i0Var != null) {
            try {
            } catch (Throwable th6) {
                m2.e("MicroMsg.SnsAdStatistic", "addAdRemovedListener exp= " + th6.toString(), null);
            }
            if (!TextUtils.isEmpty(str)) {
                if (map.containsKey(str)) {
                    m2.e("MicroMsg.SnsAdStatistic", "may put a new Listener by " + str, null);
                }
                map.put(str, i0Var);
                SnsMethodCalculate.markEndTimeMs("addAdRemovedListener", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("addAdRemovedListener", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void b(long j16) {
        SnsMethodCalculate.markStartTimeMs("addIdCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markStartTimeMs("addIdCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        x3.h(new q0(this, j16, false));
        SnsMethodCalculate.markEndTimeMs("addIdCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        SnsMethodCalculate.markEndTimeMs("addIdCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void c(long j16) {
        int iIntValue;
        SnsMethodCalculate.markStartTimeMs("addLikeTimes", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        Map map = this.f306599o;
        if (((HashMap) map).containsKey(Long.valueOf(j16))) {
            iIntValue = ((Integer) ((HashMap) map).get(Long.valueOf(j16))).intValue();
        } else {
            iIntValue = 0;
        }
        ((HashMap) map).put(Long.valueOf(j16), Integer.valueOf(iIntValue + 1));
        SnsMethodCalculate.markEndTimeMs("addLikeTimes", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void d(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("addPlay3s", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        x3.h(new s0(this, j16, j17));
        SnsMethodCalculate.markEndTimeMs("addPlay3s", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("checkAd", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        f(false);
        SnsMethodCalculate.markEndTimeMs("checkAd", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void f(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkAd", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        m2.j("MicroMsg.SnsAdStatistic", "-checkAd, isScroolIdle=" + z16, null);
        Iterator it = ((HashMap) this.f306589e).entrySet().iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) ((Map.Entry) it.next()).getValue();
            if (b0Var != null) {
                int i16 = l4.Y;
                b0Var.a(z16);
                String str = b0Var.H;
                if (!x8.K0(str)) {
                    HashMap map = (HashMap) this.f306593i;
                    if (map.get(str) != null) {
                        z0 z0Var = (z0) map.get(str);
                        SnsMethodCalculate.markStartTimeMs("getIsFullExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                        boolean z17 = b0Var.G == 1;
                        SnsMethodCalculate.markEndTimeMs("getIsFullExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                        if (z17 && z0Var.f306892h == 0) {
                            z0Var.f306892h = SystemClock.elapsedRealtime();
                        } else if (!z17) {
                            long j16 = z0Var.f306892h;
                            if (j16 > 0) {
                                z0Var.f306894j += SystemClock.elapsedRealtime() - j16;
                                z0Var.f306892h = 0L;
                            }
                        }
                        SnsMethodCalculate.markStartTimeMs("isHalfExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                        boolean z18 = b0Var.I;
                        SnsMethodCalculate.markEndTimeMs("isHalfExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                        if (z18 && z0Var.f306896l == 0) {
                            z0Var.f306896l = SystemClock.elapsedRealtime();
                        } else if (!z18) {
                            long j17 = z0Var.f306896l;
                            if (j17 > 0) {
                                z0Var.f306895k += SystemClock.elapsedRealtime() - j17;
                                z0Var.f306896l = 0L;
                            }
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkAd", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        m2.j("MicroMsg.SnsAdStatistic", "--clear--", null);
        Iterator it = new HashSet(((HashMap) this.f306593i).keySet()).iterator();
        while (it.hasNext()) {
            z0 z0Var = (z0) ((HashMap) this.f306593i).get((String) it.next());
            q(z0Var.f306888d, z0Var.f306887c, z0Var.f306890f, z0Var.f306891g);
        }
        l4.xd().post(new u0(this, new HashMap(this.f306595k)));
        ((HashMap) this.f306593i).clear();
        ((HashMap) this.f306595k).clear();
        f306584z.clear();
        o3 o3Var = o3.f313784a;
        SnsMethodCalculate.markStartTimeMs("clearAllListener", "com.tencent.mm.plugin.sns.ad.helper.AdRemovedEventHelper");
        Map map = o3.f313785b;
        synchronized (map) {
            try {
                int size = map.size();
                m2.j("AdRemovedEventHelper", "clearAllListener, size=" + size, null);
                if (size > 0) {
                    m2.e("AdRemovedEventHelper", "leak listener, size=" + size, null);
                }
                ((LinkedHashMap) map).clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("clearAllListener", "com.tencent.mm.plugin.sns.ad.helper.AdRemovedEventHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("clearAllListener", "com.tencent.mm.plugin.sns.ad.helper.AdRemovedEventHelper");
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public final ADInfo h(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return null;
        }
        if (this.f306594j == 2) {
            ADInfo atAdInfo = snsInfo.getAtAdInfo();
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return atAdInfo;
        }
        ADInfo adInfo = snsInfo.getAdInfo();
        SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return adInfo;
    }

    public long i(long j16) {
        SnsMethodCalculate.markStartTimeMs("getCurPlayTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        try {
            b1 b1Var = (b1) this.f306591g.get(Long.valueOf(j16));
            if (b1Var != null) {
                long j17 = b1Var.f306651m;
                SnsMethodCalculate.markEndTimeMs("getCurPlayTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
                return j17;
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsAdStatistic", "getCurPlayTime exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getCurPlayTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return 0L;
    }

    public long j(String str, int i16) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("getExposureStartTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        b0 b0Var = (b0) ((HashMap) this.f306589e).get(str);
        if (b0Var != null) {
            SnsMethodCalculate.markStartTimeMs("getZeroStartTime", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
            j16 = b0Var.f306631s;
            SnsMethodCalculate.markEndTimeMs("getZeroStartTime", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
        } else {
            j16 = 0;
        }
        m2.j("MicroMsg.SnsAdStatistic", "getExposureStartTime, localId=" + str + ", clkPos=" + i16 + ", time=" + j16, null);
        SnsMethodCalculate.markEndTimeMs("getExposureStartTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return j16;
    }

    public final com.tencent.mm.protobuf.g k(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getRemindSelfInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getRemindSelfInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return null;
        }
        if (this.f306594j == 2) {
            com.tencent.mm.protobuf.g atFriendRemindInfoSelfInfo = snsInfo.getAdSnsInfo().getAtFriendRemindInfoSelfInfo();
            SnsMethodCalculate.markEndTimeMs("getRemindSelfInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return atFriendRemindInfoSelfInfo;
        }
        com.tencent.mm.protobuf.g timelineRemindInfoSelfInfo = snsInfo.getAdSnsInfo().getTimelineRemindInfoSelfInfo();
        SnsMethodCalculate.markEndTimeMs("getRemindSelfInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return timelineRemindInfoSelfInfo;
    }

    public final com.tencent.mm.protobuf.g l(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getRemindSourceInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getRemindSourceInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return null;
        }
        if (this.f306594j == 2) {
            com.tencent.mm.protobuf.g atFriendRemindInfoSourceInfo = snsInfo.getAdSnsInfo().getAtFriendRemindInfoSourceInfo();
            SnsMethodCalculate.markEndTimeMs("getRemindSourceInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return atFriendRemindInfoSourceInfo;
        }
        com.tencent.mm.protobuf.g timelineRemindInfoSourceInfo = snsInfo.getAdSnsInfo().getTimelineRemindInfoSourceInfo();
        SnsMethodCalculate.markEndTimeMs("getRemindSourceInfo", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return timelineRemindInfoSourceInfo;
    }

    public boolean n(long j16) {
        SnsMethodCalculate.markStartTimeMs("isOnScreen", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        boolean zContains = this.f306586b.contains(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("isOnScreen", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return zContains;
    }

    public boolean o(long j16) {
        SnsMethodCalculate.markStartTimeMs("isPlay3s", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        if (this.f306590f.contains(Long.valueOf(j16))) {
            SnsMethodCalculate.markEndTimeMs("isPlay3s", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isPlay3s", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        return false;
    }

    public void p(int i16, String str, boolean z16, View view, long j16, SnsObject snsObject, int i17, int i18) {
        int i19;
        String str2;
        ADInfo aDInfo;
        SnsInfo snsInfo;
        String str3;
        String str4;
        SnsInfo snsInfo2;
        int i26;
        int i27;
        String str5;
        String str6;
        Object obj;
        c3 c3VarB;
        int i28;
        int i29;
        int i36;
        int i37;
        int i38;
        int iA;
        int i39;
        SnsMethodCalculate.markStartTimeMs("onAdAdded", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        String strT0 = pw3.x0.t0(j16);
        this.f306586b.add(Long.valueOf(j16));
        this.f306585a.put(str, Long.valueOf(j16));
        int iQ = -1;
        if (this.f306608x == -1) {
            SnsMethodCalculate.markStartTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            Activity activity = this.f306598n;
            if (activity == null) {
                SnsMethodCalculate.markEndTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            } else {
                iQ = oj.q(activity);
                SnsMethodCalculate.markEndTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            }
            this.f306608x = iQ;
        }
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            pw3.m0.b(2023, 43);
            m2.e("MicroMsg.SnsAdStatistic", "snsinfo not found! skip onAdAdded logic!, snsId=" + strT0 + ", localId=" + str, null);
            SnsMethodCalculate.markEndTimeMs("onAdAdded", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return;
        }
        b0 b0Var = (b0) ((HashMap) this.f306589e).get(str);
        ADInfo aDInfoH = h(snsInfoJ1);
        String str7 = aDInfoH != null ? aDInfoH.viewId : "";
        if (b0Var != null || view == null) {
            i19 = 0;
            str2 = str7;
            aDInfo = aDInfoH;
            snsInfo = snsInfoJ1;
            str3 = strT0;
            str4 = str;
        } else {
            i19 = 0;
            str2 = str7;
            aDInfo = aDInfoH;
            snsInfo = snsInfoJ1;
            str3 = strT0;
            str4 = str;
            b0Var = new b0(aDInfoH, str, j16, view, this.f306596l, this.f306597m, this.f306608x, i18, snsObject, i16, snsInfoJ1.getAdXml());
            SnsMethodCalculate.markStartTimeMs("onAdd", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
            b0Var.f306631s = System.currentTimeMillis();
            l4.sd().post(new a0(b0Var));
            SnsMethodCalculate.markEndTimeMs("onAdd", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
            ((HashMap) this.f306589e).put(str4, b0Var);
            if (!((HashMap) this.f306599o).containsKey(Long.valueOf(j16))) {
                ((HashMap) this.f306599o).put(Long.valueOf(j16), Integer.valueOf(snsInfo.getLikeFlag() == 1 ? 1 : 0));
            }
        }
        b0 b0Var2 = b0Var;
        if (this.f306600p.containsKey(str4)) {
            snsInfo2 = snsInfo;
            i26 = 1;
        } else {
            snsInfo2 = snsInfo;
            this.f306600p.put(str4, snsInfo2);
            xr3.a.a(1, j16);
            SnsMethodCalculate.markStartTimeMs("onAddAppear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            SnsMethodCalculate.markStartTimeMs("doPreloadOnAdAppear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            int i46 = this.f306594j;
            qt3.h hVar = qt3.h.f340136a;
            SnsMethodCalculate.markStartTimeMs("doPreloadOnAdAppear", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
            m2.j("TimelineAdExposurePreloader", "doPreloadOnAdAppear, id=" + pw3.x0.y0(snsInfo2) + ", source=" + i46, null);
            HashSet hashSet = nr3.x3.f313917a;
            SnsMethodCalculate.markStartTimeMs("checkPreloadWeAppEnvForTimeLine", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            ((rd5.t0) rd5.t0.f344539d).g(new t3(snsInfo2));
            SnsMethodCalculate.markEndTimeMs("checkPreloadWeAppEnvForTimeLine", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            try {
                qu3.d1.c(1, pw3.x0.t0(snsInfo2.field_snsId), snsInfo2.getAdInfo(i46), s5.e(snsInfo2), snsInfo2);
            } catch (Throwable th6) {
                m2.e("TimelineAdExposurePreloader", th6.toString(), null);
            }
            gr3.a aVar = gr3.a.f255494b;
            SnsMethodCalculate.markStartTimeMs("instance", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
            SnsMethodCalculate.markEndTimeMs("instance", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
            gr3.a aVar2 = gr3.a.f255494b;
            aVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
            try {
                hr3.f fVar = aVar2.f255495a;
                fVar.getClass();
                SnsMethodCalculate.markStartTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                SnsMethodCalculate.markStartTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                hr3.e eVarA = fVar.a(new hr3.e(snsInfo2, i46));
                SnsMethodCalculate.markEndTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                fVar.b(eVarA);
                SnsMethodCalculate.markEndTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
            List list = c5.f313582a;
            SnsMethodCalculate.markStartTimeMs("reqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            ADInfo adInfo = snsInfo2.getAdInfo(i46);
            if (adInfo == null || !adInfo.preloadFinderFeed) {
                SnsMethodCalculate.markEndTimeMs("reqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            } else {
                ((rd5.t0) rd5.t0.f344539d).g(new x4(snsInfo2, i46, adInfo, snsInfo2.getAdXml()));
                SnsMethodCalculate.markEndTimeMs("reqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            }
            SnsMethodCalculate.markStartTimeMs("preloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            try {
                ((rd5.t0) rd5.t0.f344539d).g(new z4(snsInfo2, i46));
            } catch (Throwable unused2) {
            }
            SnsMethodCalculate.markEndTimeMs("preloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            i26 = 1;
            iu3.g.e().i(snsInfo2, i46, true);
            SnsMethodCalculate.markEndTimeMs("doPreloadOnAdAppear", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
            SnsMethodCalculate.markEndTimeMs("doPreloadOnAdAppear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            if (!this.f306609y) {
                w();
            }
            SnsMethodCalculate.markEndTimeMs("onAddAppear", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        }
        if (((HashMap) this.f306587c).containsKey(str4)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Long) ((HashMap) this.f306587c).get(str4)).longValue();
            if (jElapsedRealtime < 1200000) {
                int iIntValue = ((HashMap) this.f306588d).containsKey(str4) ? ((Integer) ((HashMap) this.f306588d).get(str4)).intValue() : i19;
                if (iIntValue >= 100000) {
                    StringBuilder sb6 = new StringBuilder("passed localid ");
                    sb6.append(str4);
                    sb6.append(" viewid ");
                    str5 = str2;
                    sb6.append(str5);
                    sb6.append(" passedTime: ");
                    sb6.append(jElapsedRealtime);
                    sb6.append(", isFreqLimit=");
                    sb6.append(this.f306603s);
                    m2.j("MicroMsg.SnsAdStatistic", sb6.toString(), null);
                    if (!this.f306603s) {
                        pw3.m0.b(2023, 42);
                        m2.e("MicroMsg.SnsAdStatistic", "onAddAdded, freq limit, snsId=" + str3 + ", viewType=" + i17 + ", pos=" + i16, null);
                        SnsMethodCalculate.markEndTimeMs("onAdAdded", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
                        return;
                    }
                    i27 = i16;
                    i39 = i26;
                    str6 = str3;
                    obj = null;
                    pw3.m0.b(1612, 96);
                } else {
                    i27 = i16;
                    i39 = i26;
                    str5 = str2;
                    str6 = str3;
                    obj = null;
                }
                ((HashMap) this.f306588d).put(str4, Integer.valueOf(iIntValue + i39));
            } else {
                i27 = i16;
                str5 = str2;
                str6 = str3;
                obj = null;
                ((HashMap) this.f306587c).put(str4, Long.valueOf(SystemClock.elapsedRealtime()));
                ((HashMap) this.f306588d).put(str4, Integer.valueOf(i19));
            }
        } else {
            i27 = i16;
            str5 = str2;
            str6 = str3;
            obj = null;
        }
        if (!((HashMap) this.f306593i).containsKey(str4)) {
            int i47 = i27;
            String str8 = str6;
            String str9 = str5;
            SnsInfo snsInfo3 = snsInfo2;
            ((HashMap) this.f306593i).put(str4, new z0(SystemClock.elapsedRealtime(), System.currentTimeMillis(), str, i16, str5, i17, j16, i18));
            m2.j("MicroMsg.SnsAdStatistic", "onAdAdded " + i47 + " " + str4 + "  isExposure: " + z16 + ", snsId=" + str8 + ", expoureScene=" + i18 + ", isImproveUI=" + this.f306602r + ", viewType=" + i17, null);
            if (i17 == 9 || i17 == 13 || vz3.g.b(i17) || i17 == 34 || i17 == 42 || i17 == 19 || i17 == 45) {
                b1 b1Var = ((HashMap) this.f306591g).containsKey(Long.valueOf(j16)) ? (b1) ((HashMap) this.f306591g).get(Long.valueOf(j16)) : new b1("timeline");
                b1Var.f306642d = SystemClock.elapsedRealtime();
                ((HashMap) this.f306591g).put(Long.valueOf(j16), b1Var);
            }
            if (!((HashMap) this.f306595k).containsKey(str4)) {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                ((HashMap) this.f306595k).put(str4, Integer.valueOf(iCurrentTimeMillis));
                m2.j("MicroMsg.SnsAdStatistic", "exposures item " + str4 + ", snsId=" + str8 + ", time=" + iCurrentTimeMillis, null);
            }
            ADXml adXml = snsInfo3.getAdXml();
            TimeLineObject timeLine = snsInfo3.getTimeLine();
            if (b0Var2 != null) {
                int i48 = l4.Y;
                c3VarB = b0Var2.b();
            } else {
                c3VarB = null;
            }
            AdSnsInfo adSnsInfo = snsInfo3.getAdSnsInfo();
            if (this.f306594j != 0) {
                i28 = i19;
                i29 = 1;
                i36 = i28;
            } else if (this.f306606v) {
                Map map = y0.f306881a;
                synchronized (y0.class) {
                    SnsMethodCalculate.markStartTimeMs("updateExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                    if (TextUtils.isEmpty(str8) || adSnsInfo == null) {
                        i29 = 1;
                        SnsMethodCalculate.markEndTimeMs("updateExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                        iA = i19;
                    } else {
                        i29 = 1;
                        iA = y0.a(adSnsInfo) + 1;
                        ((HashMap) y0.f306881a).put(str8, Integer.valueOf(iA));
                        SnsMethodCalculate.markEndTimeMs("updateExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                    }
                }
                m2.j("AdExposureCountCache", "update cache exposureCount, snsId=" + str8 + ", localId=" + str4 + ", exposureCount=" + iA + ", exposureCountInDb=" + adSnsInfo.field_exposureCount, null);
                i36 = iA;
                i28 = i19;
            } else {
                i29 = 1;
                int i49 = adSnsInfo.field_exposureCount + 1;
                adSnsInfo.field_exposureCount = i49;
                i28 = i19;
                l4.Ba().update(adSnsInfo, new String[i28]);
                m2.j("MicroMsg.SnsAdStatistic", "update db exposureCount, snsId=" + str8 + ", localId=" + str4 + ", exposureCount=" + i49, null);
                i36 = i49;
            }
            ADInfo aDInfo2 = aDInfo;
            String str10 = aDInfo2 == null ? "" : aDInfo2.waidPkg;
            v vVar = new v();
            vVar.f306837a = i47;
            vVar.f306838b = snsInfo3;
            if (b0Var2 != null) {
                SnsMethodCalculate.markStartTimeMs("getAdContentHeight", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                i28 = b0Var2.f306619g;
                SnsMethodCalculate.markEndTimeMs("getAdContentHeight", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
            }
            vVar.f306839c = i28;
            String str11 = aDInfo2 == null ? "" : aDInfo2.uxInfo;
            if (str11 == null) {
                str11 = "";
            }
            vVar.f306843g = str11;
            vVar.f306844h = adXml.isForbidAutoPlay() ? 1 : 0;
            vVar.f306845i = this.f306604t;
            vVar.f306846j = this.f306605u;
            if (aDInfo2 != null) {
                Set set = bv3.q0.f18331a;
                SnsMethodCalculate.markStartTimeMs("isAdChainExposed", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
                boolean zContains = bv3.q0.f18331a.contains(Long.valueOf(j16));
                SnsMethodCalculate.markEndTimeMs("isAdChainExposed", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
                if (zContains) {
                    com.tencent.mm.plugin.sns.storage.g0 g0Var = aDInfo2.adChainExtInfo;
                    g0Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("getAdChainReportDataStr", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
                    String str12 = g0Var.f156265e;
                    SnsMethodCalculate.markEndTimeMs("getAdChainReportDataStr", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
                    vVar.f306847k = str12;
                }
            }
            if (aDInfo2 != null && aDInfo2.isWeapp() && s3.b(adXml)) {
                vVar.f306842f = s3.a(aDInfo2.actionExtWeApp.f156217a) ? 1 : 0;
            }
            if (adXml.isLinkAd()) {
                i37 = 3;
            } else if (snsInfo3.isCardAd() || snsInfo3.isFullCardAd()) {
                i37 = (timeLine == null || timeLine.ContentObj.f408747e != 15 || timeLine.sightFolded == i29) ? 4 : 5;
            } else {
                if (snsInfo3.isFinderTopicCardAd()) {
                    i38 = 9;
                } else if (adXml.isSlideFullCard()) {
                    i37 = 10;
                } else if (adXml.isLookbookCardAd()) {
                    i37 = 12;
                } else if (adXml.isCombinedGridAD()) {
                    i37 = 11;
                } else if (!(adXml.isNormalAd() && adXml.isDynamicAD()) ? !(i17 == 9 || i17 == 19 || i17 == 45) : timeLine == null || timeLine.ContentObj.f408747e != 15 || timeLine.sightFolded == i29) {
                    i37 = 2;
                } else {
                    i38 = i29;
                }
                l0 l0Var = new l0(str9, i18, 1, 0, null, c3VarB, i38, "", i36, snsInfo3.getAdRecSrc(), 0, 0, 0, l(snsInfo3), k(snsInfo3), str10, vVar);
                rg0.j1.i();
                rg0.j1.n().f345592b.g(l0Var);
                f306584z.add(Long.valueOf(j16));
            }
            i38 = i37;
            l0 l0Var2 = new l0(str9, i18, 1, 0, null, c3VarB, i38, "", i36, snsInfo3.getAdRecSrc(), 0, 0, 0, l(snsInfo3), k(snsInfo3), str10, vVar);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(l0Var2);
            f306584z.add(Long.valueOf(j16));
        }
        SnsMethodCalculate.markEndTimeMs("onAdAdded", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:353|(1:355)(19:357|(2:428|(1:471)(23:434|(1:436)(1:437)|438|(4:(1:463)(11:524|445|526|446|532|447|448|534|449|450|462)|464|(1:466)(1:467)|468)(1:469)|470|473|(1:475)(1:476)|477|(1:479)(1:480)|481|(1:483)(1:484)|(1:486)|487|(2:489|(1:491))|(1:497)|498|530|499|(1:501)|505|7b1|516|517))(18:362|(1:364)(2:365|(1:367)(2:368|(1:370)(2:371|(5:373|(1:379)(1:378)|380|(1:(1:383))(3:384|(1:386)|387)|388)(3:389|(2:404|(5:412|(1:418)(1:417)|419|(2:(1:422)|423)(2:(1:425)|426)|427))(1:(0)(3:400|(1:402)|403))|411))))|473|(0)(0)|477|(0)(0)|481|(0)(0)|(0)|487|(0)|(3:493|495|497)|498|530|499|(0)|505|7b1)|472|473|(0)(0)|477|(0)(0)|481|(0)(0)|(0)|487|(0)|(0)|498|530|499|(0)|505|7b1)|356|472|473|(0)(0)|477|(0)(0)|481|(0)(0)|(0)|487|(0)|(0)|498|530|499|(0)|505|7b1) */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0769, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x076a, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdStatistic", "callSnsAdRemovedListener exp= " + r0.toString(), null);
     */
    /* JADX WARN: Removed duplicated region for block: B:466:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0765 A[Catch: all -> 0x0769, TRY_LEAVE, TryCatch #3 {all -> 0x0769, blocks: (B:499:0x075b, B:501:0x0765), top: B:530:0x075b }] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x07b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(int r39, java.lang.String r40, long r41, int r43) {
        /*
            Method dump skipped, instructions count: 2094
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mt3.a1.q(int, java.lang.String, long, int):void");
    }

    public void r() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        Map map = this.f306593i;
        for (String str : ((HashMap) map).keySet()) {
            z0 z0Var = (z0) ((HashMap) map).get(str);
            m2.j("MicroMsg.SnsAdStatistic", "onPause Key " + str, null);
            long j16 = z0Var.f306893i;
            long j17 = z0Var.f306886b;
            boolean z16 = x8.f182599a;
            z0Var.f306893i = j16 + (SystemClock.elapsedRealtime() - j17);
            z0Var.f306886b = 0L;
            b1 b1Var = (b1) ((HashMap) this.f306591g).get(Long.valueOf(z0Var.f306890f));
            if (b1Var != null) {
                b1Var.b();
            }
        }
        Iterator it = ((HashMap) this.f306589e).entrySet().iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) ((Map.Entry) it.next()).getValue();
            if (b0Var != null) {
                int i16 = l4.Y;
                b0Var.a(false);
                String str2 = b0Var.H;
                if (!x8.K0(str2) && ((HashMap) map).get(str2) != null) {
                    z0 z0Var2 = (z0) ((HashMap) map).get(str2);
                    long j18 = z0Var2.f306892h;
                    if (j18 > 0) {
                        z0Var2.f306894j += SystemClock.elapsedRealtime() - j18;
                        z0Var2.f306892h = 0L;
                    }
                    long j19 = z0Var2.f306896l;
                    if (j19 > 0) {
                        z0Var2.f306895k += SystemClock.elapsedRealtime() - j19;
                        z0Var2.f306896l = 0L;
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void s(long j16) {
        SnsMethodCalculate.markStartTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        x3.h(new w0(this, j16));
        SnsMethodCalculate.markEndTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void t() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.f306593i;
        for (String str : map.keySet()) {
            z0 z0Var = (z0) map.get(str);
            m2.j("MicroMsg.SnsAdStatistic", "onResume Key " + str, null);
            z0Var.f306886b = jElapsedRealtime;
            b1 b1Var = (b1) ((HashMap) this.f306591g).get(Long.valueOf(z0Var.f306890f));
            if (b1Var != null) {
                b1Var.c();
            }
        }
        Iterator it = ((HashMap) this.f306589e).entrySet().iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) ((Map.Entry) it.next()).getValue();
            if (b0Var != null) {
                int i16 = l4.Y;
                b0Var.a(false);
                String str2 = b0Var.H;
                if (!x8.K0(str2) && map.get(str2) != null) {
                    z0 z0Var2 = (z0) map.get(str2);
                    SnsMethodCalculate.markStartTimeMs("getIsFullExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                    boolean z17 = b0Var.G == 1;
                    SnsMethodCalculate.markEndTimeMs("getIsFullExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                    if (z17) {
                        z0Var2.f306892h = SystemClock.elapsedRealtime();
                    } else {
                        SnsMethodCalculate.markStartTimeMs("isHalfExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                        boolean z18 = b0Var.I;
                        SnsMethodCalculate.markEndTimeMs("isHalfExposed", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                        if (z18) {
                            z0Var2.f306896l = SystemClock.elapsedRealtime();
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void u(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        this.f306609y = true;
        m2.j("MicroMsg.SnsAdStatistic", "onScrollStateChanged, isIdle=" + z16 + ", isImproveUI=" + this.f306602r, null);
        if (z16) {
            w();
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void v(long j16) {
        SnsMethodCalculate.markStartTimeMs("onStartPlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        x3.h(new v0(this, j16));
        SnsMethodCalculate.markEndTimeMs("onStartPlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public final void w() {
        SnsMethodCalculate.markStartTimeMs("preloadOnScrollIdle", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        m2.j("MicroMsg.SnsAdStatistic", "preloadOnScrollIdle, size=" + this.f306600p.size(), null);
        for (SnsInfo snsInfo : this.f306600p.values()) {
            String strY0 = pw3.x0.y0(snsInfo);
            if (!TextUtils.isEmpty(strY0) && !this.f306601q.contains(strY0)) {
                Activity activity = this.f306598n;
                int i16 = this.f306594j;
                qt3.h hVar = qt3.h.f340136a;
                SnsMethodCalculate.markStartTimeMs("doPreloadOnScrollIdle", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
                if (snsInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("doPreloadOnScrollIdle", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
                } else {
                    m2.j("TimelineAdExposurePreloader", "doPreloadOnScrollIdle, id=" + strY0, null);
                    if (qt3.h.f340136a.a(activity)) {
                        SnsMethodCalculate.markEndTimeMs("doPreloadOnScrollIdle", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
                    } else {
                        SnsMethodCalculate.markStartTimeMs("checkPreload", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
                        ((rd5.t0) rd5.t0.f344539d).g(new rr3.v(snsInfo));
                        SnsMethodCalculate.markEndTimeMs("checkPreload", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
                        qt3.e eVar = qt3.e.f340130a;
                        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
                        if (activity != null && pw3.l0.l0(iw1.c0.clicfg_ad_preload_vangogh_canvas, 0) == 1) {
                            ((rd5.t0) rd5.t0.f344539d).g(new qt3.d(activity, snsInfo));
                            SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
                        } else {
                            SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.AdVangoghCanvasPreloader");
                        }
                        SnsMethodCalculate.markStartTimeMs("doClickInfoPreload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
                        if (activity == null) {
                            SnsMethodCalculate.markEndTimeMs("doClickInfoPreload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
                        } else {
                            ((rd5.t0) rd5.t0.f344539d).g(new qt3.f(activity, snsInfo, i16));
                            SnsMethodCalculate.markEndTimeMs("doClickInfoPreload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
                        }
                        SnsMethodCalculate.markEndTimeMs("doPreloadOnScrollIdle", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
                    }
                }
                this.f306601q.add(strY0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("preloadOnScrollIdle", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public i0 x(String str) {
        SnsMethodCalculate.markStartTimeMs("removeAdRemovedListener", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        try {
            if (TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markEndTimeMs("removeAdRemovedListener", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
                return null;
            }
            i0 i0Var = (i0) ((HashMap) this.f306592h).remove(str);
            SnsMethodCalculate.markEndTimeMs("removeAdRemovedListener", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return i0Var;
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsAdStatistic", "removeAdRemovedListener exp= " + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("removeAdRemovedListener", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            return null;
        }
    }

    public void y(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("setCurPlayTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        x3.h(new x0(this, j16, j17));
        SnsMethodCalculate.markEndTimeMs("setCurPlayTime", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }

    public void z(int i16, View view, Activity activity) {
        SnsMethodCalculate.markStartTimeMs("setScreen", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
        this.f306596l = i16;
        this.f306597m = view;
        if (activity != null) {
            this.f306598n = activity;
        }
        SnsMethodCalculate.markEndTimeMs("setScreen", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
    }
}
