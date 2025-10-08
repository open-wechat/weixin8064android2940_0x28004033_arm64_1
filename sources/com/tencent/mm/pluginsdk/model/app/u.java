package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class u implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ v f178856a;

    public u(v vVar) {
        this.f178856a = vVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) throws JSONException {
        pw3.b bVarA;
        v vVar = this.f178856a;
        String strF = w.f(vVar.f178868c);
        boolean z17 = true;
        if (strF != null) {
            ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationConfirmDialogOk", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            ArrayList arrayList = nr3.z.f313933a;
            SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationConfirmDialogOk", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            try {
                com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationConfirmDialogOk: adReportParams is ".concat(strF), null);
                bVarA = nr3.z.a("reportLaunchApplicationConfirmDialogOk", strF);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportLaunchApplicationConfirmDialogOk: exp is " + th6, null);
            }
            if (bVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationConfirmDialogOk: adCommonData is null", null);
                SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationConfirmDialogOk", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            } else {
                JSONObject jSONObject = bVarA.f331379b;
                JSONObject jSONObject2 = bVarA.f331380c;
                if (jSONObject != null && jSONObject2 != null) {
                    pw3.e eVar = new pw3.e();
                    eVar.o(bVarA.f331378a);
                    eVar.p(bVarA.f331381d);
                    eVar.n(bVarA.f331382e);
                    eVar.q(bVarA.f331383f);
                    eVar.d(strF);
                    if (jSONObject.has("wxad")) {
                        if (jSONObject2.optInt(oa.b.SOURCE) == 4) {
                            eVar.m(4001002);
                            eVar.k(1);
                            bv3.t0.a(eVar.a());
                        } else if (jSONObject2.opt(oa.b.SOURCE) != null) {
                            eVar.m(4002009);
                            eVar.h(1);
                            eVar.i(1);
                            bv3.t0.a(eVar.a());
                        }
                    } else if (jSONObject.has("xjad") && jSONObject2.opt(oa.b.SOURCE) != null) {
                        eVar.m(4002009);
                        eVar.h(3);
                        eVar.i(1);
                        bv3.t0.a(eVar.a());
                    }
                    SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationConfirmDialogOk", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                }
                com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationConfirmDialogOk: sourceParams or sourceJsonObj is null", null);
                SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationConfirmDialogOk", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            }
            SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationConfirmDialogOk", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        }
        try {
            Context context = vVar.f178867b;
            Intent intent = vVar.f178870e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/pluginsdk/model/app/AppInfoLogic$7$2", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/pluginsdk/model/app/AppInfoLogic$7$2", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            w.x(vVar.f178868c);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", e16.getMessage(), null);
            z17 = false;
        }
        w.a(vVar.f178868c, 0, 1, "", z17 ? 1 : 0, vVar.f178871f);
        t4 t4Var = vVar.f178872g;
        if (t4Var != null) {
            t4Var.a(z17, false);
        }
    }
}
