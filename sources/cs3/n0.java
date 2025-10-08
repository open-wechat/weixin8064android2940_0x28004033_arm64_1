package cs3;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class n0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        qs3.l lVarB = env.b();
        long jE1 = x8.E1(lVarB != null ? lVarB.c() : null);
        qs3.l lVarB2 = env.b();
        String strM = lVarB2 != null ? lVarB2.m() : null;
        String str = strM == null ? "" : strM;
        qs3.l lVarB3 = env.b();
        String strA = lVarB3 != null ? fs3.h.a(lVarB3) : "";
        qs3.l lVarB4 = env.b();
        String strI = lVarB4 != null ? lVarB4.i() : null;
        String str2 = strI == null ? "" : strI;
        int iOptInt = data.optInt("compid");
        int iOptInt2 = data.optInt(TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID);
        Activity activityA = env.a();
        if (activityA == null) {
            b(g("activity is null!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone");
            return;
        }
        if (f()) {
            p(jE1, iOptInt, str, strA, iOptInt2, str2, new k0(this, activityA));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("aid", jE1);
            bundle.putString("traceId", str);
            bundle.putString("uxInfo", strA);
            bundle.putString("pageId", str2);
            bundle.putInt("compId", iOptInt);
            bundle.putInt("sId", iOptInt2);
            i(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    @Override // bs3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.os.Bundle r11) {
        /*
            r10 = this;
            java.lang.String r0 = "onClientRun"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "error"
            r3 = -1
            int r2 = com.tencent.mm.sdk.platformtools.c2.f(r11, r2, r3)
            java.lang.String r3 = "phone"
            java.lang.String r11 = com.tencent.mm.sdk.platformtools.c2.k(r11, r3)
            if (r11 != 0) goto L1a
            java.lang.String r11 = ""
        L1a:
            bs3.b r3 = r10.d()
            android.app.Activity r3 = r3.a()
            if (r2 != 0) goto L3e
            int r2 = r11.length()
            if (r2 <= 0) goto L2c
            r2 = 1
            goto L2d
        L2c:
            r2 = 0
        L2d:
            if (r2 == 0) goto L3e
            org.json.JSONObject r2 = r10.l()
            r10.b(r2)
            com.tencent.mm.plugin.sns.model.AdLandingPagesProxy r2 = com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.getInstance()
            r2.confirmDialPhoneNum(r3, r11)
            goto L4e
        L3e:
            r5 = 600008(0x927c8, float:8.4079E-40)
            java.lang.String r6 = "fail:obtain smart phone number failed!"
            r7 = 0
            r8 = 4
            r9 = 0
            r4 = r10
            org.json.JSONObject r11 = bs3.d.k(r4, r5, r6, r7, r8, r9)
            r10.b(r11)
        L4e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cs3.n0.n(android.os.Bundle):void");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone");
        long jH = com.tencent.mm.sdk.platformtools.c2.h(bundle, "aid", 0L);
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "traceId");
        String str = strK == null ? "" : strK;
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "uxInfo");
        String str2 = strK2 == null ? "" : strK2;
        String strK3 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "pageId");
        p(jH, com.tencent.mm.sdk.platformtools.c2.f(bundle, "compId", 0), str, str2, com.tencent.mm.sdk.platformtools.c2.f(bundle, "sId", 0), strK3 == null ? "" : strK3, new m0(bVar));
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone");
        return null;
    }

    public final void p(long j16, int i16, String str, String str2, int i17, String str3, di5.p pVar) {
        SnsMethodCalculate.markStartTimeMs("getPhoneNumber", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone");
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        s1VarD.a(2605, new l0(pVar));
        s1VarD.g(new vx3.e(j16, i16, str, str2, i17, str3));
        SnsMethodCalculate.markEndTimeMs("getPhoneNumber", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone");
    }
}
