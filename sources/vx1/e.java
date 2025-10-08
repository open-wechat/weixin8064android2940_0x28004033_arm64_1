package vx1;

import android.text.TextUtils;
import ax2.k;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FinderUITimeStruct;
import com.tencent.mm.autogen.mmdata.rpt.WaterFallFlowRptStruct;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lq1.v;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import rz.m;
import wk5.i0;
import xw2.j;
import ym5.l;

/* loaded from: classes14.dex */
public final class e {
    public e(i iVar) {
    }

    public final void a(g statistics) {
        JSONObject jSONObject;
        o.g(statistics, "statistics");
        FinderUITimeStruct finderUITimeStruct = new FinderUITimeStruct();
        finderUITimeStruct.f55102d = finderUITimeStruct.b("SessionId", statistics.f387078a, true);
        String str = statistics.f387079b;
        if (!x8.K0(str)) {
            str.getClass();
            switch (str) {
                case "com.tencent.mm.plugin.finder.ui.fragment.FinderMachineTabFragment":
                case "FinderMachineTabFragment":
                    str = "2";
                    break;
                case "com.tencent.mm.plugin.finder.ui.fragment.FinderLbsTabFragment":
                case "FinderLbsTabFragment":
                    str = "3";
                    break;
                case "FinderFriendTabFragment":
                case "com.tencent.mm.plugin.finder.ui.fragment.FinderFriendTabFragment":
                    str = "1";
                    break;
                case "FinderFollowTabFragment":
                case "com.tencent.mm.plugin.finder.ui.fragment.FinderFollowTabFragment":
                    str = "0";
                    break;
                case "com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI":
                case "FinderShareFeedAffinityUI":
                    str = "FinderShareFeedRelUI";
                    break;
                case "com.tencent.mm.plugin.finder.ui.fragment.FinderLbsSameCityTabFragment":
                case "FinderLbsSameCityTabFragment":
                    str = "4";
                    break;
            }
        } else {
            str = "";
        }
        finderUITimeStruct.f55103e = finderUITimeStruct.b("PageName", str, true);
        finderUITimeStruct.f55105g = statistics.f387081d;
        finderUITimeStruct.f55106h = statistics.f387082e;
        finderUITimeStruct.f55104f = statistics.f387080c;
        finderUITimeStruct.f55107i = finderUITimeStruct.b("ClickTabContextId", statistics.f387083f, true);
        finderUITimeStruct.f55110l = finderUITimeStruct.b("FinderContextID", statistics.f387090m ? statistics.f387089l : fx1.b.c(), true);
        if (o.b(finderUITimeStruct.f55103e, "FinderTopicFeedUI")) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(finderUITimeStruct.f55103e);
            sb6.append(statistics.f387086i ? "_POI" : "");
            finderUITimeStruct.f55103e = finderUITimeStruct.b("PageName", sb6.toString(), true);
        }
        finderUITimeStruct.f55108j = finderUITimeStruct.b("Sid", statistics.f387084g, true);
        finderUITimeStruct.f55109k = statistics.f387085h;
        String string = statistics.f387087j;
        if (string == null) {
            string = m.f350841a;
        }
        boolean z16 = statistics.f387092o;
        try {
            if (string.length() > 0) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = new JSONObject();
            }
            String str2 = wx1.g.f417871i;
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("bell_info", str2);
            }
            if (z16) {
                jSONObject.put("finder_half_chatting", 1);
            }
            Object objL = j1.u().d().l(274436, null);
            if (objL != null && (objL instanceof String) && !TextUtils.isEmpty((CharSequence) objL)) {
                jSONObject.put("regcountry", objL);
            }
            string = jSONObject.toString();
        } catch (Throwable unused2) {
        }
        finderUITimeStruct.f55111m = finderUITimeStruct.b("ExtraInfo", string != null ? i0.r(string, ",", ";", false) : null, true);
        String str3 = statistics.f387088k;
        finderUITimeStruct.f55112n = finderUITimeStruct.b("enterSourceInfo", str3 != null ? i0.r(str3, ",", ";", false) : "", true);
        ((kq1.a) ((v) n0.c(v.class))).getClass();
        finderUITimeStruct.f55113o = zr1.a.d();
        finderUITimeStruct.f55114p = statistics.f387091n;
        if (o.b("FinderMultiTaskUI", statistics.f387079b) || o.b("com.tencent.mm.plugin.finder.feed.ui.FinderMultiTaskUI", statistics.f387079b)) {
            zw2.e eVar = (zw2.e) n0.c(zw2.e.class);
            int i16 = statistics.f387094q;
            ((j) eVar).getClass();
            Map map = k.f10248i;
            String str4 = (String) ((LinkedHashMap) k.f10250k).get(Integer.valueOf(i16));
            if (str4 == null) {
                str4 = k.f10249j;
            }
            Integer num = (Integer) ((LinkedHashMap) map).get(str4);
            statistics.f387093p = num != null ? num.intValue() : 0;
        }
        finderUITimeStruct.f55115q = statistics.f387093p;
        finderUITimeStruct.f55116r = finderUITimeStruct.b("sdkEnterMethod", statistics.f387095r, true);
        if (finderUITimeStruct.f55109k == 1) {
            h0 h0Var = new h0();
            String str5 = finderUITimeStruct.f55103e;
            h0Var.f292782d = str5;
            if (l.c(str5, "All")) {
                h0Var.f292782d = "FinderHomeAffinityUI";
            }
            v vVar = (v) n0.c(v.class);
            final String str6 = (String) h0Var.f292782d;
            final a aVar = new a(h0Var);
            if (((kq1.a) vVar).Ta()) {
                zr1.i.b(new Runnable() { // from class: kq1.a$$e
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.a(a.ya().f293567m != null ? r4.H("FINDER_LATEST_ENTER_METHOD").getString(str6, "") : "");
                    }
                });
            }
        }
        ((t0) t0.f344539d).p(new b(finderUITimeStruct));
    }

    public final void b(wx1.m feed) {
        o.g(feed, "feed");
        WaterFallFlowRptStruct waterFallFlowRptStruct = new WaterFallFlowRptStruct();
        waterFallFlowRptStruct.f59297d = waterFallFlowRptStruct.b("SessionId", feed.f417907a, true);
        waterFallFlowRptStruct.f59298e = waterFallFlowRptStruct.b("FeedId", feed.f417926t, true);
        waterFallFlowRptStruct.f59299f = feed.f417908b;
        waterFallFlowRptStruct.f59300g = feed.f417909c;
        waterFallFlowRptStruct.f59301h = feed.f417910d;
        float f16 = feed.f417911e;
        if (f16 <= 0.0f) {
            f16 = 100.0f;
        }
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f16 / 100.0f)}, 1));
        o.f(str, "format(...)");
        waterFallFlowRptStruct.f59302i = waterFallFlowRptStruct.b("ItemExposureAreaWeigth", str, true);
        if (waterFallFlowRptStruct.f59301h == -1) {
            waterFallFlowRptStruct.f59301h = 0;
        }
        float f17 = feed.f417912f;
        if (f17 <= 0.0f) {
            float f18 = feed.f417921o * feed.f417920n * 100.0f;
            ux1.i iVar = ux1.o.f376758a;
            f17 = f18 / ux1.o.f376781x;
        }
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f17 / 100.0f)}, 1));
        o.f(str2, "format(...)");
        waterFallFlowRptStruct.f59303j = waterFallFlowRptStruct.b("ScreenExposureAreaWeigth", str2, true);
        waterFallFlowRptStruct.f59304k = waterFallFlowRptStruct.b("ContextId", feed.f417913g, true);
        waterFallFlowRptStruct.f59305l = feed.f417914h;
        waterFallFlowRptStruct.f59306m = feed.f417915i;
        waterFallFlowRptStruct.f59307n = feed.f417916j;
        waterFallFlowRptStruct.f59308o = feed.f417924r;
        waterFallFlowRptStruct.f59310q = feed.f417923q;
        waterFallFlowRptStruct.f59309p = waterFallFlowRptStruct.b("ItemBufffer", feed.f417931y, true);
        ((t0) t0.f344539d).p(new c(waterFallFlowRptStruct, feed));
    }
}
