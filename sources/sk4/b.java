package sk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f357052a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final g f357053b = h.a(a.f357051d);

    /* renamed from: c, reason: collision with root package name */
    public static final y3 f357054c;

    static {
        r4 r4VarH = r4.H("MicroMsg.MPVideoPreviewDataMgr");
        o.f(r4VarH, "getMMKV(...)");
        f357054c = new y3(r4VarH, 600L);
    }

    public final boolean a() {
        return ((Boolean) ((n) f357053b).getValue()).booleanValue();
    }

    public final Map b(String str) {
        HashMap map;
        if (x8.K0(str)) {
            m2.j("MicroMsg.MPVideoPreviewDataMgr", "getVideo vid null", null);
            return null;
        }
        y3 y3Var = f357054c;
        int iO = y3Var.o("MicroMsg.MPVideoPreviewDataMgr_" + str + "_playTime", 0);
        int iO2 = y3Var.o("MicroMsg.MPVideoPreviewDataMgr_" + str + "_expire", 0);
        boolean z16 = System.currentTimeMillis() / ((long) 1000) > ((long) iO2);
        if (iO == 0 || iO2 == 0 || z16) {
            map = null;
        } else {
            map = new HashMap();
            o.e(Integer.valueOf(iO), "null cannot be cast to non-null type java.lang.Object");
            map.put("videoInitialTime", Integer.valueOf(iO));
            String strS = y3Var.s("MicroMsg.MPVideoPreviewDataMgr_" + str + "_bitmap", "");
            o.e(strS, "null cannot be cast to non-null type java.lang.Object");
            map.put("videoInitialSnapshot", strS);
        }
        StringBuilder sb6 = new StringBuilder("getVideo vid = ");
        sb6.append(str);
        sb6.append(", map size = ");
        sb6.append(map != null ? map.size() : 0);
        m2.j("MicroMsg.MPVideoPreviewDataMgr", sb6.toString(), null);
        return map;
    }

    public final void c(String str) {
        try {
            String strOptString = new JSONObject(str).optString("video_data");
            if (x8.K0(strOptString)) {
                m2.j("MicroMsg.MPVideoPreviewDataMgr", "reportByLeaveForMPGateway video_data null", null);
                return;
            }
            JSONObject jSONObject = new JSONObject(strOptString);
            String strOptString2 = jSONObject.optString(TPReportKeys.Common.COMMON_VID);
            int iK = (int) x8.K(jSONObject.optString("lastPlayedTime"), 0.0f);
            int iK2 = (int) x8.K(jSONObject.optString("lastPlayedTimeExpiredTime"), 0.0f);
            if (a()) {
                y3 y3Var = f357054c;
                r4 r4Var = (r4) y3Var.i();
                r4Var.x("MicroMsg.MPVideoPreviewDataMgr_" + strOptString2 + "_playTime", iK);
                r4Var.x("MicroMsg.MPVideoPreviewDataMgr_" + strOptString2 + "_expire", iK2);
                ((r4) y3Var.i()).A("MicroMsg.MPVideoPreviewDataMgr_" + strOptString2 + "_bitmap", "");
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.MPVideoPreviewDataMgr", "reportByLeaveForMPGateway, ex = %s", e16.getMessage());
        }
    }

    public final void d(String str) {
        if (a()) {
            Map mapB = b(str);
            y3 y3Var = f357054c;
            if (mapB == null) {
                m2.j("MicroMsg.MPVideoPreviewDataMgr", "prepareOnReceivePageData vid not found", null);
                ((r4) y3Var.i()).A("MicroMsg.MPVideoPreviewDataMgr_prepareOnReceivePageData_vid", "");
                return;
            }
            ((r4) y3Var.i()).A("MicroMsg.MPVideoPreviewDataMgr_prepareOnReceivePageData_vid", str);
            Object obj = mapB.get("videoInitialSnapshot");
            if (obj instanceof String) {
            }
        }
    }
}
