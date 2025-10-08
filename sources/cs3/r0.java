package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.w4;
import org.json.JSONObject;
import wq4.ye3;
import wq4.ze3;

/* loaded from: classes4.dex */
public final class r0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        String str;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("weAppUserName");
        String strOptString2 = data.optString("businessId");
        String strOptString3 = data.optString("weAppId");
        String strOptString4 = data.optString("sessionFrom");
        boolean zOptBoolean = data.optBoolean("showMessageCard");
        String strOptString5 = data.optString("sendMessageTitle");
        String strOptString6 = data.optString("sendMessagePath");
        String strOptString7 = data.optString("sendMessageImg");
        String strA = fs3.h.a(env.b());
        if (env.a() == null) {
            b(g("activity is null"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat");
            return;
        }
        if (strOptString2 == null || wk5.n0.K(strOptString2)) {
            u2 u2Var = u2.f205855a;
            Activity activityA = env.a();
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.d(strOptString3);
            kotlin.jvm.internal.o.d(strOptString4);
            kotlin.jvm.internal.o.d(strOptString5);
            kotlin.jvm.internal.o.d(strOptString6);
            kotlin.jvm.internal.o.d(strOptString7);
            SnsMethodCalculate.markStartTimeMs("doEnterChattingOnMainThread$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
            u2Var.a(activityA, strOptString, strOptString3, strOptString4, zOptBoolean ? 1 : 0, strOptString5, strOptString6, strOptString7, strA, "");
            SnsMethodCalculate.markEndTimeMs("doEnterChattingOnMainThread$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
            b(l());
        } else {
            if (w4.s(env.a())) {
                Activity context = env.a();
                kotlin.jvm.internal.o.d(strOptString);
                kotlin.jvm.internal.o.d(strOptString2);
                q0 q0Var = new q0(env, strOptString, strOptString3, strOptString4, zOptBoolean ? 1 : 0, strOptString5, strOptString6, strOptString7, strA, this);
                SnsMethodCalculate.markStartTimeMs("getSubBusinessInfo", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = new ye3();
                lVar.f66575b = new ze3();
                lVar.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/getsubbusinessinfo";
                lVar.f66577d = 1303;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetSubBusinessInfoRequest");
                ye3 ye3Var = (ye3) fVar;
                ye3Var.f415129d = strOptString;
                ye3Var.f415130e = strOptString2;
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new t2(q0Var));
                SnsMethodCalculate.markEndTimeMs("getSubBusinessInfo", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
                str = "doAction";
                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat");
            }
            com.tencent.mm.sdk.platformtools.m2.s("SnsAdJs.ServiceChat", "there is no network", null);
            b(bs3.d.k(this, 300001, "fail:get network failed", null, 4, null));
        }
        str = "doAction";
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenBusinessChat");
    }
}
