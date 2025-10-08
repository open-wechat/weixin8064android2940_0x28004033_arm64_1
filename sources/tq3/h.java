package tq3;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import oh5.l;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.c0;
import pw3.d0;
import pw3.l0;
import pw3.m0;
import pw3.p;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class h {

    /* renamed from: a */
    public static final g f366568a = new g(null);

    /* renamed from: b */
    public static final List f366569b = c0.i(10, 12, 16, 19, 20, 21, 24, 32, 33, 35, 45);

    public static final void a(JSONObject jSONObject, int i16, long j16, boolean z16, boolean z17) {
        String str;
        long jElapsedRealtime;
        boolean zB3;
        String str2;
        boolean z18;
        SnsMethodCalculate.markStartTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager");
        SnsMethodCalculate.markStartTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        try {
            boolean z19 = x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            str = "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager";
        } catch (Throwable th6) {
            th = th6;
            str = "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager";
        }
        try {
            SnsMethodCalculate.markStartTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
            zB3 = tr3.f.B3();
            SnsMethodCalculate.markEndTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
        } catch (Throwable th7) {
            th = th7;
            p.c("SnsAdSession_fillPullSessionInfo", th);
            SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", str);
        }
        if (zB3) {
            String strT0 = x0.t0(j16);
            if (jSONObject == null) {
                SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            } else {
                m2.j("SnsAdSession.SnsAdPullSessionManager", "----fillPullSessionInfo, pullType=" + i16 + ", fp=" + z16 + ", maxId=" + strT0 + ", isPreReq=" + z17, null);
                g gVar = f366568a;
                SnsMethodCalculate.markStartTimeMs("reportPullType", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                if (z17) {
                    gVar.g(5);
                    SnsMethodCalculate.markEndTimeMs("reportPullType", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    str2 = "isFp=false, [topFeedSnsId=";
                    z18 = true;
                } else {
                    if (i16 != 0) {
                        str2 = "isFp=false, [topFeedSnsId=";
                        if (i16 == 1) {
                            gVar.g(2);
                        } else if (i16 == 2) {
                            gVar.g(3);
                        }
                        z18 = true;
                    } else {
                        str2 = "isFp=false, [topFeedSnsId=";
                        z18 = true;
                        gVar.g(1);
                        if (z16) {
                            gVar.g(4);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("reportPullType", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                }
                if (!gVar.i(i16)) {
                    m2.e("SnsAdSession.SnsAdPullSessionManager", "invalid pullType type=" + i16, null);
                    SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                } else if (z17) {
                    m2.s("SnsAdSession.SnsAdPullSessionManager", "preTimelineReq, return", null);
                    SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                } else {
                    SnsMethodCalculate.markStartTimeMs("getTimelineContext", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
                    SnsMethodCalculate.markStartTimeMs("access$getSContextRef$cp", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
                    WeakReference weakReference = tr3.f.f366745i;
                    SnsMethodCalculate.markEndTimeMs("access$getSContextRef$cp", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
                    Context context = weakReference != null ? (Context) weakReference.get() : null;
                    SnsMethodCalculate.markEndTimeMs("getTimelineContext", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
                    if (context == null) {
                        m2.e("SnsAdSession.SnsAdPullSessionManager", "fillPullSessionInfo, context==null", null);
                        gVar.g(10);
                        SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    } else {
                        if (m0.c(context)) {
                            gVar.g(33);
                            SnsMethodCalculate.markStartTimeMs("isEnableSessionWhenFinish", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                            boolean z26 = l0.l0(iw1.c0.clicfg_ad_enable_session_record_when_finish, 0) > 0 ? z18 : false;
                            SnsMethodCalculate.markEndTimeMs("isEnableSessionWhenFinish", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                            if (z26) {
                                m2.e("SnsAdSession.SnsAdPullSessionManager", "fillPullSessionInfo, activity finishing", null);
                            } else {
                                m2.e("SnsAdSession.SnsAdPullSessionManager", "fillPullSessionInfo, activity finishing, return", null);
                                SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                            }
                        }
                        String strH = l0.H();
                        jSONObject.put("timelineSessionId", strH);
                        m2.j("SnsAdSession.SnsAdPullSessionManager", "[sessionId]=" + strH, null);
                        List listF = gVar.f(context);
                        if (((ArrayList) listF).isEmpty()) {
                            gVar.g(32);
                            if (!z16) {
                                gVar.g(35);
                            }
                        }
                        gVar.k(listF);
                        if (z16) {
                            jSONObject.put("topFeedSnsId", 0);
                            jSONObject.put("topFeedPos", -1);
                            m2.j("SnsAdSession.SnsAdPullSessionManager", "isFp=true, [topFeedSnsId=0, topFeedPos=-1], maxId=" + strT0, null);
                        } else {
                            l lVarE = gVar.e(listF, j16);
                            String str3 = (String) lVarE.f319907d;
                            int iIntValue = ((Number) lVarE.f319908e).intValue();
                            jSONObject.put("topFeedSnsId", str3);
                            jSONObject.put("topFeedPos", iIntValue);
                            m2.j("SnsAdSession.SnsAdPullSessionManager", str2 + str3 + ", topFeedPos=" + iIntValue + "], maxId=" + strT0, null);
                        }
                        JSONArray jSONArrayD = gVar.d(listF, gVar.j());
                        if (jSONArrayD != null) {
                            jSONObject.putOpt("sessionRecords", jSONArrayD);
                        }
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (System.currentTimeMillis() % 1000 == 0) {
                            d0.a("ad_pull_session", "fillSessionTimeCost", (int) jElapsedRealtime2, 0, "");
                        }
                        StringBuilder sb6 = new StringBuilder("--fillPullSessionInfo, sessionRecords.count=");
                        sb6.append(jSONArrayD != null ? Integer.valueOf(jSONArrayD.length()) : null);
                        sb6.append(", timeCost=");
                        sb6.append(jElapsedRealtime2);
                        m2.j("SnsAdSession.SnsAdPullSessionManager", sb6.toString(), null);
                        SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    }
                }
            }
        } else {
            m2.s("SnsAdSession.SnsAdPullSessionManager", "fillPullSessionInfo, isEnableSession=false", null);
            SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("fillPullSessionInfo", str);
    }
}
