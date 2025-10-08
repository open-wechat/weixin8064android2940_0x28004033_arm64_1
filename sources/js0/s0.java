package js0;

import com.google.protobuf.j9;
import com.tencent.maas.MJMaasCore;
import com.tencent.maas.analytics.MJAnalyticsEvent;
import com.tencent.mm.autogen.mmdata.rpt.MJPublisherEventStruct;
import com.tencent.mm.autogen.mmdata.rpt.MJPublisherMCTaskStruct;
import com.tencent.mm.autogen.mmdata.rpt.MJPublisherSCTaskStruct;
import com.tencent.mm.autogen.mmdata.rpt.MJPublisherSessionStruct;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class s0 implements MJMaasCore.AnalyticsListener {

    /* renamed from: a */
    public static final s0 f283711a = new s0();

    @Override // com.tencent.maas.MJMaasCore.AnalyticsListener
    public final void onEvent(MJAnalyticsEvent mJAnalyticsEvent) throws JSONException {
        String str;
        String str2;
        String str3;
        boolean z16;
        pf.w0 from;
        String str4;
        String str5;
        String str6;
        boolean z17;
        pf.s0 from2;
        String str7;
        String str8;
        String str9;
        boolean z18;
        pf.n0 from3;
        String str10;
        boolean z19;
        pf.j0 from4;
        ByteBuffer pBData;
        pf.j0 from5;
        if (mJAnalyticsEvent != null) {
            pf.a aVar = mJAnalyticsEvent.f29309a;
            int i16 = aVar == null ? -1 : r0.f283699a[aVar.ordinal()];
            if (i16 == 1) {
                ByteBuffer pBData2 = mJAnalyticsEvent.getPBData();
                if (pBData2 != null) {
                    try {
                        from = pf.w0.parseFrom(pBData2);
                        str = "PostId";
                        str2 = "getValuesList(...)";
                        str3 = "toString(...)";
                        z16 = false;
                    } catch (com.google.protobuf.y6 e16) {
                        str = "PostId";
                        str2 = "getValuesList(...)";
                        str3 = "toString(...)";
                        z16 = false;
                        com.tencent.mm.sdk.platformtools.m2.n("PublisherSessionMetricsReport", e16, "PublisherSessionMetrics pb error", new Object[0]);
                        from = null;
                    }
                    if (from != null) {
                        MJPublisherSessionStruct mJPublisherSessionStruct = new MJPublisherSessionStruct();
                        String sessionId = from.getSessionId();
                        kotlin.jvm.internal.o.f(sessionId, "getSessionId(...)");
                        mJPublisherSessionStruct.f55913d = mJPublisherSessionStruct.b("PublisherSessionID", wk5.i0.r(sessionId, ",", ";", z16), true);
                        String entryType = from.getEntryType();
                        kotlin.jvm.internal.o.f(entryType, "getEntryType(...)");
                        mJPublisherSessionStruct.f55914e = mJPublisherSessionStruct.b("EntryType", wk5.i0.r(entryType, ",", ";", z16), true);
                        String maasVersion = from.getMaasVersion();
                        kotlin.jvm.internal.o.f(maasVersion, "getMaasVersion(...)");
                        mJPublisherSessionStruct.f55915f = mJPublisherSessionStruct.b("MaasSDKVersion", wk5.i0.r(maasVersion, ",", ";", z16), true);
                        mJPublisherSessionStruct.f55916g = from.getBeginTimeStamp();
                        mJPublisherSessionStruct.f55917h = (int) from.getTotalDurationMs();
                        String endReason = from.getEndReason();
                        kotlin.jvm.internal.o.f(endReason, "getEndReason(...)");
                        mJPublisherSessionStruct.f55918i = mJPublisherSessionStruct.b("EndReason", wk5.i0.r(endReason, ",", ";", z16), true);
                        mJPublisherSessionStruct.f55919j = (int) from.getValidationCode();
                        String lastViewId = from.getLastViewId();
                        kotlin.jvm.internal.o.f(lastViewId, "getLastViewId(...)");
                        mJPublisherSessionStruct.f55920k = mJPublisherSessionStruct.b("LastViewID", wk5.i0.r(lastViewId, ",", ";", z16), true);
                        String lastStateId = from.getLastStateId();
                        kotlin.jvm.internal.o.f(lastStateId, "getLastStateId(...)");
                        mJPublisherSessionStruct.f55921l = mJPublisherSessionStruct.b("LastStateID", wk5.i0.r(lastStateId, ",", ";", z16), true);
                        mJPublisherSessionStruct.f55922m = from.getVisitedViews();
                        mJPublisherSessionStruct.f55923n = from.getVisitedStates();
                        mJPublisherSessionStruct.f55924o = (int) from.getMetricsVersion();
                        mJPublisherSessionStruct.f55925p = (int) from.getFirstImpressionTimeCostMs();
                        mJPublisherSessionStruct.f55926q = (int) from.getTotalDownloadBytes();
                        JSONObject jSONObject = new JSONObject();
                        j9 keysList = from.getScMetrics().getKeysList();
                        kotlin.jvm.internal.o.f(keysList, "getKeysList(...)");
                        j9 valuesList = from.getScMetrics().getValuesList();
                        String str11 = str2;
                        kotlin.jvm.internal.o.f(valuesList, str11);
                        Iterator it = ((ArrayList) ph5.n0.X0(keysList, valuesList)).iterator();
                        while (it.hasNext()) {
                            oh5.l lVar = (oh5.l) it.next();
                            jSONObject.put((String) lVar.f319907d, lVar.f319908e);
                        }
                        String string = jSONObject.toString();
                        String str12 = str3;
                        kotlin.jvm.internal.o.f(string, str12);
                        mJPublisherSessionStruct.f55927r = mJPublisherSessionStruct.b("SCMetrics", wk5.i0.r(string, ",", ";", false), true);
                        String resultOriginType = from.getResultOriginType();
                        kotlin.jvm.internal.o.f(resultOriginType, "getResultOriginType(...)");
                        mJPublisherSessionStruct.f55928s = mJPublisherSessionStruct.b("ResultOriginType", wk5.i0.r(resultOriginType, ",", ";", false), true);
                        JSONObject jSONObject2 = new JSONObject();
                        j9 keysList2 = from.getResultInfoMedia().getKeysList();
                        kotlin.jvm.internal.o.f(keysList2, "getKeysList(...)");
                        j9 valuesList2 = from.getResultInfoMedia().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList2, str11);
                        Iterator it5 = ((ArrayList) ph5.n0.X0(keysList2, valuesList2)).iterator();
                        while (it5.hasNext()) {
                            oh5.l lVar2 = (oh5.l) it5.next();
                            jSONObject2.put((String) lVar2.f319907d, lVar2.f319908e);
                        }
                        String string2 = jSONObject2.toString();
                        kotlin.jvm.internal.o.f(string2, str12);
                        mJPublisherSessionStruct.f55929t = mJPublisherSessionStruct.b("ResultInfoMedia", wk5.i0.r(string2, ",", ";", false), true);
                        JSONObject jSONObject3 = new JSONObject();
                        j9 keysList3 = from.getResultInfoSc().getKeysList();
                        kotlin.jvm.internal.o.f(keysList3, "getKeysList(...)");
                        j9 valuesList3 = from.getResultInfoSc().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList3, str11);
                        Iterator it6 = ((ArrayList) ph5.n0.X0(keysList3, valuesList3)).iterator();
                        while (it6.hasNext()) {
                            oh5.l lVar3 = (oh5.l) it6.next();
                            jSONObject3.put((String) lVar3.f319907d, lVar3.f319908e);
                        }
                        String string3 = jSONObject3.toString();
                        kotlin.jvm.internal.o.f(string3, str12);
                        mJPublisherSessionStruct.f55930u = mJPublisherSessionStruct.b("ResultInfoSC", wk5.i0.r(string3, ",", ";", false), true);
                        mJPublisherSessionStruct.f55931v = from.getEnterScene();
                        mJPublisherSessionStruct.f55932w = from.getParentEnterScene();
                        JSONObject jSONObject4 = new JSONObject();
                        j9 keysList4 = from.getResultInfoMc().getKeysList();
                        kotlin.jvm.internal.o.f(keysList4, "getKeysList(...)");
                        j9 valuesList4 = from.getResultInfoMc().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList4, str11);
                        Iterator it7 = ((ArrayList) ph5.n0.X0(keysList4, valuesList4)).iterator();
                        while (it7.hasNext()) {
                            oh5.l lVar4 = (oh5.l) it7.next();
                            jSONObject4.put((String) lVar4.f319907d, lVar4.f319908e);
                        }
                        String string4 = jSONObject4.toString();
                        kotlin.jvm.internal.o.f(string4, str12);
                        mJPublisherSessionStruct.f55933x = mJPublisherSessionStruct.b("ResultInfoMC", wk5.i0.r(string4, ",", ";", false), true);
                        JSONObject jSONObject5 = new JSONObject();
                        j9 keysList5 = from.getMcMetrics().getKeysList();
                        kotlin.jvm.internal.o.f(keysList5, "getKeysList(...)");
                        j9 valuesList5 = from.getMcMetrics().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList5, str11);
                        Iterator it8 = ((ArrayList) ph5.n0.X0(keysList5, valuesList5)).iterator();
                        while (it8.hasNext()) {
                            oh5.l lVar5 = (oh5.l) it8.next();
                            jSONObject5.put((String) lVar5.f319907d, lVar5.f319908e);
                        }
                        String string5 = jSONObject5.toString();
                        kotlin.jvm.internal.o.f(string5, str12);
                        mJPublisherSessionStruct.f55934y = mJPublisherSessionStruct.b("MCMetrics", wk5.i0.r(string5, ",", ";", false), true);
                        JSONObject jSONObject6 = new JSONObject();
                        j9 keysList6 = from.getResultInfoMcMaterial().getKeysList();
                        kotlin.jvm.internal.o.f(keysList6, "getKeysList(...)");
                        j9 valuesList6 = from.getResultInfoMcMaterial().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList6, str11);
                        Iterator it9 = ((ArrayList) ph5.n0.X0(keysList6, valuesList6)).iterator();
                        while (it9.hasNext()) {
                            oh5.l lVar6 = (oh5.l) it9.next();
                            jSONObject6.put((String) lVar6.f319907d, lVar6.f319908e);
                        }
                        String string6 = jSONObject6.toString();
                        kotlin.jvm.internal.o.f(string6, str12);
                        mJPublisherSessionStruct.f55935z = mJPublisherSessionStruct.b("ResultInfoMCMaterial", wk5.i0.r(string6, ",", ";", false), true);
                        JSONObject jSONObject7 = new JSONObject();
                        j9 keysList7 = from.getStartupOptions().getKeysList();
                        kotlin.jvm.internal.o.f(keysList7, "getKeysList(...)");
                        j9 valuesList7 = from.getStartupOptions().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList7, str11);
                        Iterator it10 = ((ArrayList) ph5.n0.X0(keysList7, valuesList7)).iterator();
                        while (it10.hasNext()) {
                            oh5.l lVar7 = (oh5.l) it10.next();
                            jSONObject7.put((String) lVar7.f319907d, lVar7.f319908e);
                        }
                        String string7 = jSONObject7.toString();
                        kotlin.jvm.internal.o.f(string7, str12);
                        mJPublisherSessionStruct.A = mJPublisherSessionStruct.b("StartupOptions", wk5.i0.r(string7, ",", ";", false), true);
                        mJPublisherSessionStruct.B = mJPublisherSessionStruct.b(str, from.getPostId(), true);
                        com.tencent.mm.sdk.platformtools.m2.j("PublisherSessionMetricsReport", "29692 MJPublisherSessionStruct values:\npublisherSessionID = " + mJPublisherSessionStruct.f55913d + "\nentryType = " + mJPublisherSessionStruct.f55914e + "\nmaasSDKVersion = " + mJPublisherSessionStruct.f55915f + "\nbeginTime = " + mJPublisherSessionStruct.f55916g + "\ntotalDurationMillis = " + mJPublisherSessionStruct.f55917h + "\nendReason = " + mJPublisherSessionStruct.f55918i + "\nvalidationCode = " + mJPublisherSessionStruct.f55919j + "\nlastViewID = " + mJPublisherSessionStruct.f55920k + "\nlastStateID = " + mJPublisherSessionStruct.f55921l + "\nvisitedViews = " + mJPublisherSessionStruct.f55922m + "\nvisitedStates = " + mJPublisherSessionStruct.f55923n + "\nmetricsVersion = " + mJPublisherSessionStruct.f55924o + "\nfirstImpressionTimeCostMillis = " + mJPublisherSessionStruct.f55925p + "\ntotalDownloadBytes = " + mJPublisherSessionStruct.f55926q + "\nscMetrics = " + mJPublisherSessionStruct.f55927r + "\nresultOriginType = " + mJPublisherSessionStruct.f55928s + "\nresultInfoMedia = " + mJPublisherSessionStruct.f55929t + "\nresultInfoSC = " + mJPublisherSessionStruct.f55930u + "\nenterScene = " + mJPublisherSessionStruct.f55931v + "\nparentEnterScene = " + mJPublisherSessionStruct.f55932w + "\nresultInfoMC = " + mJPublisherSessionStruct.f55933x + "\nmcMetrics = " + mJPublisherSessionStruct.f55934y + "\nresultInfoMCMaterial = " + mJPublisherSessionStruct.f55935z + "\nstartupOptions = " + mJPublisherSessionStruct.A + "\npostId = " + mJPublisherSessionStruct.B, null);
                        mJPublisherSessionStruct.k();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 == 2) {
                ByteBuffer pBData3 = mJAnalyticsEvent.getPBData();
                if (pBData3 != null) {
                    try {
                        from2 = pf.s0.parseFrom(pBData3);
                        str5 = "TaskName";
                        str4 = "EndReason";
                        str6 = "getEndReason(...)";
                        z17 = false;
                    } catch (com.google.protobuf.y6 e17) {
                        str4 = "EndReason";
                        str5 = "TaskName";
                        str6 = "getEndReason(...)";
                        z17 = false;
                        com.tencent.mm.sdk.platformtools.m2.n("PublisherSessionMetricsReport", e17, "PublisherSCTaskMetrics pb error", new Object[0]);
                        from2 = null;
                    }
                    if (from2 != null) {
                        MJPublisherSCTaskStruct mJPublisherSCTaskStruct = new MJPublisherSCTaskStruct();
                        String sessionId2 = from2.getSessionId();
                        kotlin.jvm.internal.o.f(sessionId2, "getSessionId(...)");
                        mJPublisherSCTaskStruct.f55898d = mJPublisherSCTaskStruct.b("PublisherSessionID", wk5.i0.r(sessionId2, ",", ";", z17), true);
                        String entryType2 = from2.getEntryType();
                        kotlin.jvm.internal.o.f(entryType2, "getEntryType(...)");
                        mJPublisherSCTaskStruct.f55899e = mJPublisherSCTaskStruct.b("EntryType", wk5.i0.r(entryType2, ",", ";", z17), true);
                        String maasVersion2 = from2.getMaasVersion();
                        kotlin.jvm.internal.o.f(maasVersion2, "getMaasVersion(...)");
                        mJPublisherSCTaskStruct.f55900f = mJPublisherSCTaskStruct.b("MaasSDKVersion", wk5.i0.r(maasVersion2, ",", ";", z17), true);
                        String taskId = from2.getTaskId();
                        kotlin.jvm.internal.o.f(taskId, "getTaskId(...)");
                        mJPublisherSCTaskStruct.f55901g = mJPublisherSCTaskStruct.b("TaskID", wk5.i0.r(taskId, ",", ";", z17), true);
                        String taskName = from2.getTaskName();
                        kotlin.jvm.internal.o.f(taskName, "getTaskName(...)");
                        mJPublisherSCTaskStruct.f55902h = mJPublisherSCTaskStruct.b(str5, wk5.i0.r(taskName, ",", ";", z17), true);
                        mJPublisherSCTaskStruct.f55903i = from2.getBeginTimeStamp();
                        mJPublisherSCTaskStruct.f55904j = (int) from2.getTotalDurationMs();
                        String endReason2 = from2.getEndReason();
                        kotlin.jvm.internal.o.f(endReason2, str6);
                        mJPublisherSCTaskStruct.f55905k = mJPublisherSCTaskStruct.b(str4, wk5.i0.r(endReason2, ",", ";", z17), true);
                        String templateId = from2.getTemplateId();
                        kotlin.jvm.internal.o.f(templateId, "getTemplateId(...)");
                        mJPublisherSCTaskStruct.f55906l = mJPublisherSCTaskStruct.b("TemplateID", wk5.i0.r(templateId, ",", ";", z17), true);
                        mJPublisherSCTaskStruct.f55907m = (int) from2.getTemplateIndex();
                        String templateSelectReason = from2.getTemplateSelectReason();
                        kotlin.jvm.internal.o.f(templateSelectReason, "getTemplateSelectReason(...)");
                        mJPublisherSCTaskStruct.f55908n = mJPublisherSCTaskStruct.b("TemplateSelectionReason", wk5.i0.r(templateSelectReason, ",", ";", z17), true);
                        String camSource = from2.getCamSource();
                        kotlin.jvm.internal.o.f(camSource, "getCamSource(...)");
                        mJPublisherSCTaskStruct.f55909o = mJPublisherSCTaskStruct.b("CameraInUse", wk5.i0.r(camSource, ",", ";", z17), true);
                        JSONObject jSONObject8 = new JSONObject();
                        j9 keysList8 = from2.getDetails().getKeysList();
                        kotlin.jvm.internal.o.f(keysList8, "getKeysList(...)");
                        j9 valuesList8 = from2.getDetails().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList8, "getValuesList(...)");
                        Iterator it11 = ((ArrayList) ph5.n0.X0(keysList8, valuesList8)).iterator();
                        while (it11.hasNext()) {
                            oh5.l lVar8 = (oh5.l) it11.next();
                            jSONObject8.put((String) lVar8.f319907d, lVar8.f319908e);
                        }
                        String string8 = jSONObject8.toString();
                        kotlin.jvm.internal.o.f(string8, "toString(...)");
                        mJPublisherSCTaskStruct.f55910p = mJPublisherSCTaskStruct.b("Details", wk5.i0.r(string8, ",", ";", false), true);
                        mJPublisherSCTaskStruct.f55911q = from2.getEnterScene();
                        mJPublisherSCTaskStruct.f55912r = mJPublisherSCTaskStruct.b("PostId", from2.getPostId(), true);
                        com.tencent.mm.sdk.platformtools.m2.j("PublisherSessionMetricsReport", "29693 MJPublisherSCTaskStruct values:\npublisherSessionID = " + mJPublisherSCTaskStruct.f55898d + "\nentryType = " + mJPublisherSCTaskStruct.f55899e + "\nmaasSDKVersion = " + mJPublisherSCTaskStruct.f55900f + "\ntaskID = " + mJPublisherSCTaskStruct.f55901g + "\ntaskName = " + mJPublisherSCTaskStruct.f55902h + "\nbeginTime = " + mJPublisherSCTaskStruct.f55903i + "\ndurationMillis = " + mJPublisherSCTaskStruct.f55904j + "\nendReason = " + mJPublisherSCTaskStruct.f55905k + "\ntemplateID = " + mJPublisherSCTaskStruct.f55906l + "\ntemplateIndex = " + mJPublisherSCTaskStruct.f55907m + "\ntemplateSelectionReason = " + mJPublisherSCTaskStruct.f55908n + "\ncameraInUse = " + mJPublisherSCTaskStruct.f55909o + "\ndetails = " + mJPublisherSCTaskStruct.f55910p + "\nenterScene = " + mJPublisherSCTaskStruct.f55911q + "\npostId = " + mJPublisherSCTaskStruct.f55912r, null);
                        mJPublisherSCTaskStruct.k();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 != 3) {
                if (i16 != 4) {
                    if (i16 == 5 && (pBData = mJAnalyticsEvent.getPBData()) != null) {
                        try {
                            from5 = pf.j0.parseFrom(pBData);
                        } catch (com.google.protobuf.y6 e18) {
                            com.tencent.mm.sdk.platformtools.m2.n("PublisherSessionMetricsReport", e18, "PublisherEventMetrics pb error", new Object[0]);
                            from5 = null;
                        }
                        if (from5 != null) {
                            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                            Map mapK = ph5.c1.k(new oh5.l("view_id", from5.getEventName()), new oh5.l("mj_publisher_session_id", from5.getSessionId()), new oh5.l("entry_type", from5.getEntryType()), new oh5.l("maas_version", from5.getMaasVersion()));
                            j9 keysList9 = from5.getDetails().getKeysList();
                            kotlin.jvm.internal.o.f(keysList9, "getKeysList(...)");
                            j9 valuesList9 = from5.getDetails().getValuesList();
                            kotlin.jvm.internal.o.f(valuesList9, "getValuesList(...)");
                            mapK.putAll(ph5.c1.o(ph5.n0.X0(keysList9, valuesList9)));
                            ((kq1.a) vVar).Qb(from5.getEventName(), null, ph5.c1.q(mapK), 6, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ByteBuffer pBData4 = mJAnalyticsEvent.getPBData();
                if (pBData4 != null) {
                    try {
                        from4 = pf.j0.parseFrom(pBData4);
                        str10 = "Details";
                        z19 = false;
                    } catch (com.google.protobuf.y6 e19) {
                        str10 = "Details";
                        z19 = false;
                        com.tencent.mm.sdk.platformtools.m2.n("PublisherSessionMetricsReport", e19, "PublisherEventMetrics pb error", new Object[0]);
                        from4 = null;
                    }
                    if (from4 != null) {
                        MJPublisherEventStruct mJPublisherEventStruct = new MJPublisherEventStruct();
                        String sessionId3 = from4.getSessionId();
                        kotlin.jvm.internal.o.f(sessionId3, "getSessionId(...)");
                        mJPublisherEventStruct.f55878d = mJPublisherEventStruct.b("PublisherSessionID", wk5.i0.r(sessionId3, ",", ";", z19), true);
                        String entryType3 = from4.getEntryType();
                        kotlin.jvm.internal.o.f(entryType3, "getEntryType(...)");
                        mJPublisherEventStruct.f55879e = mJPublisherEventStruct.b("EntryType", wk5.i0.r(entryType3, ",", ";", z19), true);
                        String maasVersion3 = from4.getMaasVersion();
                        kotlin.jvm.internal.o.f(maasVersion3, "getMaasVersion(...)");
                        mJPublisherEventStruct.f55880f = mJPublisherEventStruct.b("MaasSDKVersion", wk5.i0.r(maasVersion3, ",", ";", z19), true);
                        String eventName = from4.getEventName();
                        kotlin.jvm.internal.o.f(eventName, "getEventName(...)");
                        mJPublisherEventStruct.f55881g = mJPublisherEventStruct.b("EventName", wk5.i0.r(eventName, ",", ";", z19), true);
                        JSONObject jSONObject9 = new JSONObject();
                        j9 keysList10 = from4.getDetails().getKeysList();
                        kotlin.jvm.internal.o.f(keysList10, "getKeysList(...)");
                        j9 valuesList10 = from4.getDetails().getValuesList();
                        kotlin.jvm.internal.o.f(valuesList10, "getValuesList(...)");
                        Iterator it12 = ((ArrayList) ph5.n0.X0(keysList10, valuesList10)).iterator();
                        while (it12.hasNext()) {
                            oh5.l lVar9 = (oh5.l) it12.next();
                            jSONObject9.put((String) lVar9.f319907d, lVar9.f319908e);
                        }
                        String string9 = jSONObject9.toString();
                        kotlin.jvm.internal.o.f(string9, "toString(...)");
                        mJPublisherEventStruct.f55882h = mJPublisherEventStruct.b(str10, wk5.i0.r(string9, ",", ";", false), true);
                        mJPublisherEventStruct.f55883i = from4.getEnterScene();
                        mJPublisherEventStruct.f55884j = mJPublisherEventStruct.b("PostId", from4.getPostId(), true);
                        com.tencent.mm.sdk.platformtools.m2.j("PublisherSessionMetricsReport", "29694 MJPublisherEventStruct values:\npublisherSessionID = " + mJPublisherEventStruct.f55878d + "\nentryType = " + mJPublisherEventStruct.f55879e + "\nmaasSDKVersion = " + mJPublisherEventStruct.f55880f + "\neventName = " + mJPublisherEventStruct.f55881g + "\ndetails = " + mJPublisherEventStruct.f55882h + "\nenterScene = " + mJPublisherEventStruct.f55883i + "\npostId = " + mJPublisherEventStruct.f55884j, null);
                        mJPublisherEventStruct.k();
                        return;
                    }
                    return;
                }
                return;
            }
            ByteBuffer pBData5 = mJAnalyticsEvent.getPBData();
            if (pBData5 != null) {
                try {
                    from3 = pf.n0.parseFrom(pBData5);
                    str7 = "\nentryType = ";
                    str8 = "Details";
                    str9 = "PostId";
                    z18 = false;
                } catch (com.google.protobuf.y6 e26) {
                    str7 = "\nentryType = ";
                    str8 = "Details";
                    str9 = "PostId";
                    z18 = false;
                    com.tencent.mm.sdk.platformtools.m2.n("PublisherSessionMetricsReport", e26, "PublisherMCTaskMetrics pb error", new Object[0]);
                    from3 = null;
                }
                if (from3 != null) {
                    MJPublisherMCTaskStruct mJPublisherMCTaskStruct = new MJPublisherMCTaskStruct();
                    String sessionId4 = from3.getSessionId();
                    kotlin.jvm.internal.o.f(sessionId4, "getSessionId(...)");
                    mJPublisherMCTaskStruct.f55885d = mJPublisherMCTaskStruct.b("PublisherSessionID", wk5.i0.r(sessionId4, ",", ";", z18), true);
                    String entryType4 = from3.getEntryType();
                    kotlin.jvm.internal.o.f(entryType4, "getEntryType(...)");
                    mJPublisherMCTaskStruct.f55886e = mJPublisherMCTaskStruct.b("EntryType", wk5.i0.r(entryType4, ",", ";", z18), true);
                    String maasVersion4 = from3.getMaasVersion();
                    kotlin.jvm.internal.o.f(maasVersion4, "getMaasVersion(...)");
                    mJPublisherMCTaskStruct.f55887f = mJPublisherMCTaskStruct.b("MaasSDKVersion", wk5.i0.r(maasVersion4, ",", ";", z18), true);
                    String taskId2 = from3.getTaskId();
                    kotlin.jvm.internal.o.f(taskId2, "getTaskId(...)");
                    mJPublisherMCTaskStruct.f55888g = mJPublisherMCTaskStruct.b("TaskID", wk5.i0.r(taskId2, ",", ";", z18), true);
                    String taskName2 = from3.getTaskName();
                    kotlin.jvm.internal.o.f(taskName2, "getTaskName(...)");
                    mJPublisherMCTaskStruct.f55889h = mJPublisherMCTaskStruct.b("TaskName", wk5.i0.r(taskName2, ",", ";", z18), true);
                    mJPublisherMCTaskStruct.f55890i = from3.getBeginTimeStamp();
                    mJPublisherMCTaskStruct.f55891j = (int) from3.getTotalDurationMs();
                    String endReason3 = from3.getEndReason();
                    kotlin.jvm.internal.o.f(endReason3, "getEndReason(...)");
                    mJPublisherMCTaskStruct.f55892k = mJPublisherMCTaskStruct.b("EndReason", wk5.i0.r(endReason3, ",", ";", z18), true);
                    String assetOriginType = from3.getAssetOriginType();
                    kotlin.jvm.internal.o.f(assetOriginType, "getAssetOriginType(...)");
                    mJPublisherMCTaskStruct.f55893l = mJPublisherMCTaskStruct.b("AssetOriginType", wk5.i0.r(assetOriginType, ",", ";", z18), true);
                    JSONObject jSONObject10 = new JSONObject();
                    j9 keysList11 = from3.getDetails().getKeysList();
                    kotlin.jvm.internal.o.f(keysList11, "getKeysList(...)");
                    j9 valuesList11 = from3.getDetails().getValuesList();
                    kotlin.jvm.internal.o.f(valuesList11, "getValuesList(...)");
                    Iterator it13 = ((ArrayList) ph5.n0.X0(keysList11, valuesList11)).iterator();
                    while (it13.hasNext()) {
                        oh5.l lVar10 = (oh5.l) it13.next();
                        jSONObject10.put((String) lVar10.f319907d, lVar10.f319908e);
                    }
                    String string10 = jSONObject10.toString();
                    kotlin.jvm.internal.o.f(string10, "toString(...)");
                    mJPublisherMCTaskStruct.f55894m = mJPublisherMCTaskStruct.b(str8, wk5.i0.r(string10, ",", ";", false), true);
                    JSONObject jSONObject11 = new JSONObject();
                    j9 keysList12 = from3.getExtDetails0().getKeysList();
                    kotlin.jvm.internal.o.f(keysList12, "getKeysList(...)");
                    j9 valuesList12 = from3.getExtDetails0().getValuesList();
                    kotlin.jvm.internal.o.f(valuesList12, "getValuesList(...)");
                    Iterator it14 = ((ArrayList) ph5.n0.X0(keysList12, valuesList12)).iterator();
                    while (it14.hasNext()) {
                        oh5.l lVar11 = (oh5.l) it14.next();
                        jSONObject11.put((String) lVar11.f319907d, lVar11.f319908e);
                    }
                    String string11 = jSONObject11.toString();
                    kotlin.jvm.internal.o.f(string11, "toString(...)");
                    mJPublisherMCTaskStruct.f55895n = mJPublisherMCTaskStruct.b("ExtDetails0", wk5.i0.r(string11, ",", ";", false), true);
                    mJPublisherMCTaskStruct.f55896o = from3.getEnterScene();
                    mJPublisherMCTaskStruct.f55897p = mJPublisherMCTaskStruct.b(str9, from3.getPostId(), true);
                    com.tencent.mm.sdk.platformtools.m2.j("PublisherSessionMetricsReport", "29913 MJPublisherMCTaskStruct values:\npublisherSessionID = " + mJPublisherMCTaskStruct.f55885d + str7 + mJPublisherMCTaskStruct.f55886e + "\nmaasSDKVersion = " + mJPublisherMCTaskStruct.f55887f + "\ntaskID = " + mJPublisherMCTaskStruct.f55888g + "\ntaskName = " + mJPublisherMCTaskStruct.f55889h + "\nbeginTime = " + mJPublisherMCTaskStruct.f55890i + "\ndurationMillis = " + mJPublisherMCTaskStruct.f55891j + "\nendReason = " + mJPublisherMCTaskStruct.f55892k + "\nassetOriginType = " + mJPublisherMCTaskStruct.f55893l + "\ndetails = " + mJPublisherMCTaskStruct.f55894m + "\nextDetails0 = " + mJPublisherMCTaskStruct.f55895n + "\nenterScene = " + mJPublisherMCTaskStruct.f55896o + "\npostId = " + mJPublisherMCTaskStruct.f55897p, null);
                    mJPublisherMCTaskStruct.k();
                }
            }
        }
    }
}
