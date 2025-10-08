package com.tencent.kinda.framework.module.impl;

import android.util.Base64;
import com.tencent.kinda.gen.KReportService;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;

/* loaded from: classes.dex */
public class ReportServiceImpl implements KReportService {
    private static final String ACF_REPORT_KEY = "acfReport_";
    private static final String LAST_REPORT_SESSION_KEY = "lastReportSession";
    private static final String TAG = "MicroMsg.ReportServiceImpl";

    @Override // com.tencent.kinda.gen.KReportService
    public String getLastSessionInfo() {
        return r1.I().getString(LAST_REPORT_SESSION_KEY, "");
    }

    @Override // com.tencent.kinda.gen.KReportService
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }

    @Override // com.tencent.kinda.gen.KReportService
    public void kvStat(int i16, String str) {
        g0.INSTANCE.kvStat(i16, str);
    }

    @Override // com.tencent.kinda.gen.KReportService
    public void setLastSessionInfo(final String str) {
        r4 r4VarI = r1.I();
        r4VarI.getClass();
        r4VarI.putString(LAST_REPORT_SESSION_KEY, str).apply();
        ((t0) t0.f344539d).h(new Runnable() { // from class: com.tencent.kinda.framework.module.impl.ReportServiceImpl.1
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                String str2 = ReportServiceImpl.ACF_REPORT_KEY + j1.b().j();
                if (x8.K0(str)) {
                    String string = r1.I().getString(str2, "");
                    try {
                        if (x8.K0(string)) {
                            return;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(new String(Base64.decode(string, 2)));
                            String strOptString = jSONObject.optString("acf");
                            if (strOptString.length() > 7000) {
                                m2.s(ReportServiceImpl.TAG, "over length: %s", Integer.valueOf(strOptString.length()));
                                strOptString = strOptString.substring(0, 7000);
                            }
                            g0.INSTANCE.c(24087, strOptString, jSONObject.optString("sessionId"));
                        } catch (Exception e16) {
                            m2.n(ReportServiceImpl.TAG, e16, "", new Object[0]);
                        }
                        return;
                    } finally {
                        r1.I().remove(str2);
                    }
                }
                String string2 = r1.I().getString(str2, "");
                String str3 = x8.K0(string2) ? "{}" : new String(Base64.decode(string2, 2));
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    String strOptString2 = jSONObject2.optString("sessionId");
                    String strOptString3 = jSONObject2.optString("lastReportUrl");
                    String strOptString4 = jSONObject2.optString("logType");
                    String strOptString5 = jSONObject2.optString("logAction");
                    if (!strOptString3.equals("NetworkChange") && !strOptString3.equals("MemoryWarning")) {
                        JSONObject jSONObject3 = new JSONObject(str3);
                        String strOptString6 = jSONObject3.optString("sessionId");
                        String strOptString7 = jSONObject3.optString("acf");
                        String str4 = String.format("%s(%s:%s)", strOptString3, strOptString4, strOptString5);
                        String[] strArrSplit = strOptString7.split("-");
                        int length = strArrSplit.length;
                        if (length >= 2 && strArrSplit[length - 1].equals(str4) && strArrSplit[length - 2].equals(str4)) {
                            m2.s(ReportServiceImpl.TAG, "skip duplicate action node: %s", str4);
                            return;
                        }
                        if (x8.K0(strOptString6)) {
                            jSONObject3.put("sessionId", strOptString2);
                            jSONObject3.put("acf", str4);
                            jSONObject3.toString();
                            r1.I().putString(str2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                            return;
                        }
                        if (!strOptString6.equals(strOptString2)) {
                            m2.e(ReportServiceImpl.TAG, "bad case: %s", strOptString2);
                            g0.INSTANCE.c(24087, strOptString7, strOptString6);
                            jSONObject3.put("sessionId", strOptString2);
                            jSONObject3.put("acf", str4);
                            jSONObject3.toString();
                            r1.I().putString(str2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                            return;
                        }
                        jSONObject3.put("acf", strOptString7 + "-" + str4);
                        jSONObject3.toString();
                        r1.I().putString(str2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                    }
                } catch (Exception e17) {
                    m2.n(ReportServiceImpl.TAG, e17, "", new Object[0]);
                }
            }
        }, "wcpay_acf_report");
    }

    @Override // com.tencent.kinda.gen.KReportService
    public long svrTimeMs() {
        return kc.a();
    }
}
