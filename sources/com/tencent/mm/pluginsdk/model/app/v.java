package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f178866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f178867b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f178868c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f178869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f178870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f178871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t4 f178872g;

    public v(String str, Context context, Bundle bundle, String str2, Intent intent, String str3, t4 t4Var) {
        this.f178866a = str;
        this.f178867b = context;
        this.f178868c = bundle;
        this.f178869d = str2;
        this.f178870e = intent;
        this.f178871f = str3;
        this.f178872g = t4Var;
    }

    @Override // yd5.a
    public Object a(Object obj) throws JSONException {
        pw3.b bVarA;
        String str = this.f178866a;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        Context context = this.f178867b;
        String string = !zIsEmpty ? context.getString(R.string.g_7, str) : context.getString(R.string.g_6);
        String strF = w.f(this.f178868c);
        if (strF != null) {
            ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationShowDialog", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            ArrayList arrayList = nr3.z.f313933a;
            SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationShowDialog", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            try {
                com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationShowDialog: adReportParams is ".concat(strF), null);
                bVarA = nr3.z.a("reportLaunchApplicationShowDialog", strF);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportLaunchApplicationShowDialog: exp is " + th6, null);
            }
            if (bVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationShowDialog: adCommonData is null", null);
                SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationShowDialog", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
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
                            eVar.m(4001018);
                            eVar.k(1);
                            bv3.t0.a(eVar.a());
                        } else if (jSONObject2.opt(oa.b.SOURCE) != null) {
                            eVar.m(4002007);
                            eVar.h(1);
                            eVar.i(1);
                            bv3.t0.a(eVar.a());
                        }
                    } else if (jSONObject.has("xjad") && jSONObject2.opt(oa.b.SOURCE) != null) {
                        eVar.m(4002007);
                        eVar.h(3);
                        eVar.i(1);
                        bv3.t0.a(eVar.a());
                    }
                    SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationShowDialog", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                }
                com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationShowDialog: sourceParams or sourceJsonObj is null", null);
                SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationShowDialog", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            }
            SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationShowDialog", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(string);
        String string2 = this.f178869d;
        if (x8.K0(string2)) {
            string2 = context.getString(R.string.g_4);
        }
        r1Var.n(string2);
        r1Var.j(context.getString(R.string.f46319sg));
        r1Var.l(new u(this));
        r1Var.i(new t(this));
        r1Var.o();
        return Boolean.TRUE;
    }
}
