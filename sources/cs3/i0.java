package cs3;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        String str;
        String str2;
        String str3;
        int iOptInt;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.JumpWeApp");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("weAppUserName");
        String str4 = strOptString == null ? "" : strOptString;
        String strOptString2 = data.optString("weAppPath");
        String str5 = strOptString2 == null ? "" : strOptString2;
        int iOptInt2 = data.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        data.optInt("miniProgramType");
        String strOptString3 = data.optString("componentId");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        boolean zOptBoolean = data.optBoolean("openInHalfScreen", false);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.JumpApp", "it is going to jump to weapp ".concat(str4), null);
        if (str4.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.JumpApp", "the we app user name is empty!! ", null);
            b(g("the we app user name is empty!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.JumpWeApp");
            return;
        }
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.JumpApp", "the activity is null", null);
            b(g("the activity is null"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.JumpWeApp");
            return;
        }
        if (env.b().d() == 2) {
            qs3.l lVarB = env.b();
            lVarB.getClass();
            SnsMethodCalculate.markStartTimeMs("getSessionId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            SnsMethodCalculate.markEndTimeMs("getSessionId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            str2 = lVarB.L;
            if (str2 == null) {
                str2 = "";
            }
            qs3.l lVarB2 = env.b();
            lVarB2.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdBuffer", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            SnsMethodCalculate.markEndTimeMs("getAdBuffer", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            str = lVarB2.K;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
            str2 = str;
        }
        if (data.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.MAX_VALUE);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.JumpApp", "h5 scene=" + iOptInt, null);
            if (iOptInt != Integer.MAX_VALUE) {
                str3 = "";
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2056, 4);
            } else {
                str3 = "";
            }
        } else {
            str3 = "";
            iOptInt = Integer.MAX_VALUE;
        }
        String strOptString4 = data.optString("sceneNote");
        if (strOptString4 == null) {
            strOptString4 = str3;
        }
        if (strOptString4.length() == 0) {
            Object[] objArr = new Object[8];
            z16 = false;
            objArr[0] = str2;
            objArr[1] = str;
            objArr[2] = strOptString3;
            objArr[3] = String.valueOf(System.currentTimeMillis() / 1000);
            objArr[4] = Integer.valueOf(env.b().d());
            objArr[5] = fs3.h.a(env.b());
            String strK = env.b().k();
            if (strK == null) {
                strK = str3;
            }
            objArr[6] = strK;
            objArr[7] = Integer.valueOf(env.b().l());
            strOptString4 = String.format("%s:%s:%s:%s:%d:%s:%s:%d", Arrays.copyOf(objArr, 8));
            kotlin.jvm.internal.o.f(strOptString4, "format(...)");
        } else {
            z16 = false;
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.JumpApp", "h5 sceneNote=".concat(strOptString4), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2056, 5);
        }
        String str6 = strOptString4;
        String strC = env.b().c();
        String strY = (strC == null || strC.length() == 0) ? true : z16 ? pw3.l0.y(fs3.h.a(env.b())) : env.b().c();
        String strM = env.b().m();
        if (strM == null || strM.length() == 0) {
            z16 = true;
        }
        String strI = z16 ? pw3.l0.I(fs3.h.a(env.b())) : env.b().m();
        if (zOptBoolean && env.b().s()) {
            pw3.x0.p0(env.a(), str4, str5, String.valueOf(iOptInt2), strY, strI, str6, fs3.h.a(env.b()), iOptInt == Integer.MAX_VALUE ? 1200 : iOptInt);
        } else {
            pw3.x0.q0(env.a(), str4, str5, String.valueOf(iOptInt2), strY, strI, str6, fs3.h.a(env.b()), iOptInt == Integer.MAX_VALUE ? 1084 : iOptInt);
        }
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.JumpWeApp");
    }
}
