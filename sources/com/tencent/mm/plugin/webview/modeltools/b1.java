package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f173190d;

    public b1(c1 c1Var, String str) {
        this.f173190d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strOptString;
        String strOptString2;
        Exception e16;
        String strE;
        String str = this.f173190d;
        try {
            strE = ym5.k.e(str.substring(1, str.length() - 1));
            try {
                JSONObject jSONObject = new JSONObject(strE);
                strOptString = jSONObject.optString("data", "");
                try {
                    strOptString2 = jSONObject.optString("music_data", "");
                    try {
                        sk4.b bVar = sk4.b.f357052a;
                        if (bVar.a()) {
                            try {
                                String strOptString3 = jSONObject.optString("native_data", "");
                                if (x8.K0(strOptString3)) {
                                    m2.j("MicroMsg.MPVideoPreviewDataMgr", "reportOnLeaveForMP native_data null", null);
                                } else {
                                    bVar.c(strOptString3);
                                }
                            } catch (Exception e17) {
                                m2.j("MicroMsg.MPVideoPreviewDataMgr", "reportOnLeave, ex = %s", e17.getMessage());
                            }
                        }
                    } catch (Exception e18) {
                        e16 = e18;
                        m2.s("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave, ex = %s, %s", e16.getMessage(), strE);
                        f1.b(strOptString);
                        f1.c(strOptString2);
                        m2.j("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave reportData size=%d", Integer.valueOf(str.length()));
                    }
                } catch (Exception e19) {
                    e = e19;
                    strOptString2 = "";
                    e16 = e;
                    m2.s("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave, ex = %s, %s", e16.getMessage(), strE);
                    f1.b(strOptString);
                    f1.c(strOptString2);
                    m2.j("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave reportData size=%d", Integer.valueOf(str.length()));
                }
            } catch (Exception e26) {
                e = e26;
                strOptString = "";
                strOptString2 = strOptString;
            }
        } catch (Exception e27) {
            strOptString = "";
            strOptString2 = strOptString;
            e16 = e27;
            strE = strOptString2;
        }
        f1.b(strOptString);
        f1.c(strOptString2);
        m2.j("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave reportData size=%d", Integer.valueOf(str.length()));
    }
}
