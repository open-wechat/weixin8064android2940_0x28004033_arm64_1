package ls0;

import com.tencent.maas.MJMaasCore;
import com.tencent.maas.analytics.MJAnalyticsEvent;
import com.tencent.mm.autogen.mmdata.rpt.MaaSEventReportStruct;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z3 implements MJMaasCore.AnalyticsListener {

    /* renamed from: a, reason: collision with root package name */
    public static final z3 f300204a = new z3();

    @Override // com.tencent.maas.MJMaasCore.AnalyticsListener
    public final void onEvent(MJAnalyticsEvent mJAnalyticsEvent) throws JSONException {
        if (mJAnalyticsEvent != null) {
            pf.a aVar = mJAnalyticsEvent.f29309a;
            pf.i from = null;
            switch (aVar == null ? -1 : y3.f300179a[aVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    ByteBuffer pBData = mJAnalyticsEvent.getPBData();
                    if (pBData != null) {
                        try {
                            from = pf.i.parseFrom(pBData);
                        } catch (com.google.protobuf.y6 e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MaasReport24945", e16, "pb error", new Object[0]);
                        }
                        if (from != null) {
                            MaaSEventReportStruct maaSEventReportStruct = new MaaSEventReportStruct();
                            maaSEventReportStruct.f56081d = maaSEventReportStruct.b("sessionKey", ms0.a.f306465a, true);
                            maaSEventReportStruct.f56082e = ms0.a.f306466b;
                            maaSEventReportStruct.f56083f = aVar.f326824d + 1;
                            maaSEventReportStruct.f56084g = maaSEventReportStruct.b("maasVersionCode", "1038042", true);
                            String name = from.getName();
                            kotlin.jvm.internal.o.f(name, "getName(...)");
                            maaSEventReportStruct.f56085h = maaSEventReportStruct.b("maasEventName", wk5.i0.r(name, ",", ";", false), true);
                            String errorCode = from.getErrorCode();
                            kotlin.jvm.internal.o.f(errorCode, "getErrorCode(...)");
                            maaSEventReportStruct.f56086i = maaSEventReportStruct.b("maasEventCode", wk5.i0.r(errorCode, ",", ";", false), true);
                            String errorMessage = from.getErrorMessage();
                            kotlin.jvm.internal.o.f(errorMessage, "getErrorMessage(...)");
                            maaSEventReportStruct.f56087j = maaSEventReportStruct.b("maasEventMessage", wk5.i0.r(errorMessage, ",", ";", false), true);
                            com.google.protobuf.j9<String> expandsList = from.getExpandsList();
                            kotlin.jvm.internal.o.f(expandsList, "getExpandsList(...)");
                            ArrayList arrayList = new ArrayList(ph5.d0.q(expandsList, 10));
                            for (String str : expandsList) {
                                kotlin.jvm.internal.o.d(str);
                                arrayList.add(wk5.i0.r(str, ",", ";", false));
                            }
                            String str2 = (String) ph5.n0.Y(arrayList, 0);
                            if (str2 == null) {
                                str2 = "";
                            }
                            maaSEventReportStruct.f56088k = maaSEventReportStruct.b("maasExpand1", str2, true);
                            String str3 = (String) ph5.n0.Y(arrayList, 1);
                            if (str3 == null) {
                                str3 = "";
                            }
                            maaSEventReportStruct.f56089l = maaSEventReportStruct.b("maasExpand2", str3, true);
                            String str4 = (String) ph5.n0.Y(arrayList, 2);
                            if (str4 == null) {
                                str4 = "";
                            }
                            maaSEventReportStruct.f56090m = maaSEventReportStruct.b("maasExpand3", str4, true);
                            String str5 = (String) ph5.n0.Y(arrayList, 3);
                            if (str5 == null) {
                                str5 = "";
                            }
                            maaSEventReportStruct.f56091n = maaSEventReportStruct.b("maasExpand4", str5, true);
                            String str6 = (String) ph5.n0.Y(arrayList, 4);
                            if (str6 == null) {
                                str6 = "";
                            }
                            maaSEventReportStruct.f56092o = maaSEventReportStruct.b("maasExpand5", str6, true);
                            String str7 = (String) ph5.n0.Y(arrayList, 5);
                            if (str7 == null) {
                                str7 = "";
                            }
                            maaSEventReportStruct.f56093p = maaSEventReportStruct.b("maasExpand6", str7, true);
                            String str8 = (String) ph5.n0.Y(arrayList, 6);
                            if (str8 == null) {
                                str8 = "";
                            }
                            maaSEventReportStruct.f56094q = maaSEventReportStruct.b("maasExpand7", str8, true);
                            String str9 = (String) ph5.n0.Y(arrayList, 7);
                            if (str9 == null) {
                                str9 = "";
                            }
                            maaSEventReportStruct.f56095r = maaSEventReportStruct.b("maasExpand8", str9, true);
                            String str10 = (String) ph5.n0.Y(arrayList, 8);
                            if (str10 == null) {
                                str10 = "";
                            }
                            maaSEventReportStruct.f56096s = maaSEventReportStruct.b("maasExpand9", str10, true);
                            String str11 = (String) ph5.n0.Y(arrayList, 9);
                            maaSEventReportStruct.f56097t = maaSEventReportStruct.b("maasExpand10", str11 != null ? str11 : "", true);
                            JSONObject jSONObject = new JSONObject();
                            com.google.protobuf.j9 keysList = from.getKeysList();
                            kotlin.jvm.internal.o.f(keysList, "getKeysList(...)");
                            com.google.protobuf.j9 valuesList = from.getValuesList();
                            kotlin.jvm.internal.o.f(valuesList, "getValuesList(...)");
                            Iterator it = ((ArrayList) ph5.n0.X0(keysList, valuesList)).iterator();
                            while (it.hasNext()) {
                                oh5.l lVar = (oh5.l) it.next();
                                jSONObject.put((String) lVar.f319907d, lVar.f319908e);
                            }
                            String string = jSONObject.toString();
                            kotlin.jvm.internal.o.f(string, "toString(...)");
                            maaSEventReportStruct.f56098u = maaSEventReportStruct.b("maasNamed", wk5.i0.r(string, ",", ";", false), true);
                            maaSEventReportStruct.f56103z = from.getTimeStamp();
                            long j16 = ms0.b.f306468b;
                            ms0.b.f306468b = 1 + j16;
                            maaSEventReportStruct.f56102y = j16;
                            maaSEventReportStruct.k();
                            break;
                        }
                    }
                    break;
                case 7:
                    ByteBuffer pBData2 = mJAnalyticsEvent.getPBData();
                    if (pBData2 != null) {
                        try {
                            from = pf.i.parseFrom(pBData2);
                        } catch (com.google.protobuf.y6 e17) {
                            com.tencent.mm.sdk.platformtools.m2.n("PublisherSessionMetricsReport", e17, "MJAnalyticsEvent pb error", new Object[0]);
                        }
                        if (from != null) {
                            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                            Map mapK = ph5.c1.k(new oh5.l("view_id", from.getName()));
                            com.google.protobuf.j9 keysList2 = from.getKeysList();
                            kotlin.jvm.internal.o.f(keysList2, "getKeysList(...)");
                            com.google.protobuf.j9 valuesList2 = from.getValuesList();
                            kotlin.jvm.internal.o.f(valuesList2, "getValuesList(...)");
                            mapK.putAll(ph5.c1.o(ph5.n0.X0(keysList2, valuesList2)));
                            ((kq1.a) vVar).Qb(from.getName(), null, ph5.c1.q(mapK), 6, false);
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
