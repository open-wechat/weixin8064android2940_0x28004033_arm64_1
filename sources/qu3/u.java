package qu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import mh4.l2;

/* loaded from: classes.dex */
public abstract class u {
    public static boolean a(AdClickActionInfo adClickActionInfo, ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("doJumpAdBrandRegion", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
        if (adClickActionInfo == null || aDInfo == null) {
            m2.e("AdJumpBrandRegion", "doJumpAdBrandRegion, adClickActionInfo or adInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdBrandRegion", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return false;
        }
        String str = adClickActionInfo.f152846n0;
        if (x8.K0(str)) {
            m2.e("AdJumpBrandRegion", "doJumpAdBrandRegion, searchQuery is null or nil", null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdBrandRegion", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return false;
        }
        try {
            String str2 = aDInfo.uxInfo;
            lf0.g gVar = new lf0.g();
            gVar.h("uxInfo", str2);
            HashMap map = new HashMap();
            map.put("query", str);
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 105);
            map.put("thirdExtParam", gVar.toString());
            boolean zD = d(map);
            SnsMethodCalculate.markEndTimeMs("doJumpAdBrandRegion", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return zD;
        } catch (Throwable th6) {
            m2.e("AdJumpBrandRegion", "doJumpAdBrandRegion, exp is " + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdBrandRegion", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return false;
        }
    }

    public static int b(Map map, String str, int i16) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("getSaveInt", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
        String strC = c(map, str);
        if (x8.K0(strC)) {
            SnsMethodCalculate.markEndTimeMs("getSaveInt", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return i16;
        }
        try {
            int i17 = Integer.parseInt(strC);
            SnsMethodCalculate.markEndTimeMs("getSaveInt", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return i17;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getSaveInt", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return i16;
        }
    }

    public static String c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("getSaveString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("getSaveString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return "";
        }
        Object obj = map.get(str);
        String string = obj != null ? obj.toString() : "";
        SnsMethodCalculate.markEndTimeMs("getSaveString", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
        return string;
    }

    public static boolean d(Map map) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("openSosHomeWebView", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
        if (((tb0.u0) bv4.n0.c(tb0.u0.class)) == null) {
            m2.e("AdJumpBrandRegion", "IWebSearchApiLogicService is null", null);
            SnsMethodCalculate.markEndTimeMs("openSosHomeWebView", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
            return false;
        }
        String strC = c(map, "query");
        int iB = b(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        int iB2 = b(map, "type", 0);
        String string = map.get("thirdExtParam") == null ? "" : map.get("thirdExtParam").toString();
        String strF = l2.f(iB);
        Map mapB = l2.b(iB, true, 0);
        HashMap map2 = (HashMap) mapB;
        map2.put("query", strC);
        map2.put("sessionId", strF);
        map2.put("thirdExtParam", eo.r0.a(string));
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).ga(a3.f181960a, iB, strC, strF, true, mapB, iB2, true, "");
        SnsMethodCalculate.markEndTimeMs("openSosHomeWebView", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpBrandRegionHelper");
        return true;
    }
}
