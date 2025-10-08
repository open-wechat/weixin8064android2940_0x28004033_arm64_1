package vq1;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: b */
    public static Integer f385430b;

    /* renamed from: c */
    public static Integer f385431c;

    /* renamed from: e */
    public static List f385433e;

    /* renamed from: f */
    public static Integer f385434f;

    /* renamed from: g */
    public static Long f385435g;

    /* renamed from: h */
    public static Integer f385436h;

    /* renamed from: k */
    public static Long f385439k;

    /* renamed from: l */
    public static Boolean f385440l;

    /* renamed from: a */
    public static final a f385429a = new a();

    /* renamed from: d */
    public static final Map f385432d = new LinkedHashMap();

    /* renamed from: i */
    public static final ConcurrentHashMap f385437i = new ConcurrentHashMap();

    /* renamed from: j */
    public static final ConcurrentHashMap f385438j = new ConcurrentHashMap();

    public final int a(int i16) {
        com.tencent.mm.plugin.datareport.cgi.a aVar = (com.tencent.mm.plugin.datareport.cgi.a) f385437i.get(Integer.valueOf(i16));
        if (aVar != null) {
            return aVar.f91270d;
        }
        return 0;
    }

    public final int b() {
        if (f385436h == null) {
            f385436h = Integer.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_data_report_sdk_cgi_send_fail_retry_type, 1));
        }
        Integer num = f385436h;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void c(String str) throws JSONException, NumberFormatException {
        boolean z16;
        boolean z17;
        boolean z18;
        ConcurrentHashMap concurrentHashMap = f385437i;
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_data_report_sdk_cgi_collect_report_config, "", true);
        if (!kotlin.jvm.internal.o.b(strFa, "")) {
            kotlin.jvm.internal.o.d(strFa);
            m2.j("MicroMsg.CgiReportConfig", "initCollectReportConfig ".concat(strFa), null);
            List listB0 = wk5.n0.b0(strFa, new String[]{"|"}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(d0.q(listB0, 10));
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                List listB02 = wk5.n0.b0((String) it.next(), new String[]{"@"}, false, 0, 6, null);
                if (listB02.size() == 3) {
                    String str2 = (String) listB02.get(0);
                    String str3 = (String) listB02.get(1);
                    String str4 = (String) listB02.get(2);
                    try {
                        Integer.parseInt(str2);
                        z16 = true;
                    } catch (Exception unused) {
                        z16 = false;
                    }
                    if (z16) {
                        int i16 = Integer.parseInt(str2);
                        try {
                            Integer.parseInt(str3);
                            z17 = true;
                        } catch (Exception unused2) {
                            z17 = false;
                        }
                        int i17 = z17 ? Integer.parseInt(str3) : 10;
                        try {
                            Long.parseLong(str4);
                            z18 = true;
                        } catch (Exception unused3) {
                            z18 = false;
                        }
                        f385438j.put(Integer.valueOf(i16), new oh5.l(Integer.valueOf(i17), Long.valueOf(z18 ? Long.parseLong(str4) : 60000L)));
                    }
                }
                arrayList.add(f0.f319900a);
            }
        }
        boolean z19 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strFa2 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_data_report_sdk_cgi_config, "", true);
        if (x8.K0(strFa2)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strFa2);
            int length = jSONArray.length();
            for (int i18 = 0; i18 < length; i18++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i18);
                if (jSONObject != null) {
                    com.tencent.mm.plugin.datareport.cgi.a aVar = new com.tencent.mm.plugin.datareport.cgi.a(jSONObject.optInt("businessId"), jSONObject.optInt("cmdId"), jSONObject.optString("cgiPath"), jSONObject.optInt("tryCount"));
                    int i19 = aVar.f91267a;
                    if (i19 > 0) {
                        concurrentHashMap.put(Integer.valueOf(i19), aVar);
                    }
                    m2.j("MicroMsg.CgiReportConfig", "reset Expt config cgi Router info [" + aVar + ']', null);
                }
            }
        } catch (JSONException | Exception unused4) {
        }
        m2.j("MicroMsg.CgiReportConfig", "resetExptConfig [" + str + "] routeMap[" + concurrentHashMap.size() + "] cost[" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ']', null);
    }
}
