package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import com.tencent.wcdb.support.CancellationSignal;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class v0 {
    public static final void a() throws JSONException, NoSuchAlgorithmException {
        int i16 = 1;
        r4 r4VarE = r4.E("clean_status_report", rg0.j1.b().h(), 1);
        if (r4VarE.o("last_scan_time") <= 0 || !r4VarE.f("scan_result")) {
            m2.j("MicroMsg.ReportCleanStatus", "Not scanned before, skip report", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - r4VarE.o("last_report_time") < 86400000 && !r4VarE.h("report_cheat")) {
            m2.j("MicroMsg.ReportCleanStatus", "Interval not match, skip", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(r4VarE.s("scan_result"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                kotlin.jvm.internal.o.d(next);
                Object obj = jSONObject.get(next);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                map.put(next, obj);
            }
            long[] jArrD = ho1.l0.d();
            map.put("device_stroage_size", Long.valueOf(jArrD[1]));
            map.put("remain_size", Long.valueOf(jArrD[0]));
            map.put("storage_status_ts", Long.valueOf(r4VarE.o("last_scan_time")));
            map.put(TPDownloadProxyEnum.USER_DEVICE_ID, vn.w0.k());
            long jO = r4VarE.o("last_enter_clean");
            long j16 = Downloads.MAX_RETYR_AFTER;
            if (jO / j16 != jCurrentTimeMillis / j16) {
                i16 = 0;
            }
            map.put("has_storage_management", Integer.valueOf(i16));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("user_storage_polling", map, 34574);
            r4VarE.y("last_report_time", jCurrentTimeMillis);
        } catch (Exception e16) {
            m2.n("MicroMsg.ReportCleanStatus", e16, "Cannot load report.", new Object[0]);
        }
    }

    public static final void b(CancellationSignal cancellationSignal) throws NoSuchAlgorithmException {
        r4 r4VarE = r4.E("clean_status_report", rg0.j1.b().h(), 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!vs4.c.a()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (jCurrentTimeMillis - r4VarE.o("last_scan_time") < 86400000 && !r4VarE.h("scan_cheat")) {
                m2.j("MicroMsg.ReportCleanStatus", "Interval not match, skip", null);
                return;
            }
        }
        ho1.k0 k0Var = new ho1.k0();
        jo1.f fVar = new jo1.f();
        v.d(k0Var, new u0(fVar), cancellationSignal, false);
        if (((Boolean) fVar.get()).booleanValue()) {
            try {
                r4VarE.y("latest_chat_log_size", k0Var.f263678e);
                r4VarE.y("latest_wechat_total_size", k0Var.f263676c);
                r4VarE.A("scan_result", new JSONObject().put("wechat_size", k0Var.f263676c).put("cache_size", k0Var.f263677d + k0Var.f263683j + k0Var.f263684k).put("chat_history_size", k0Var.f263678e).put("resource_file_size", k0Var.f263681h).put("other_account_size", k0Var.f263679f).put("essential_file_size", (((k0Var.f263676c - k0Var.f263678e) - k0Var.f263677d) - k0Var.f263681h) - k0Var.f263679f).put("cache_size_without_origin", k0Var.f263677d).put("origin_visual_size", k0Var.f263683j + k0Var.f263684k).toString());
                r4VarE.y("last_scan_time", jCurrentTimeMillis);
            } catch (Exception e16) {
                m2.n("MicroMsg.ReportCleanStatus", e16, "Cannot save report.", new Object[0]);
            }
        }
    }
}
