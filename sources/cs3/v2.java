package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class v2 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToFriend");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("shareTitle");
        String strOptString2 = data.optString("shareDesc");
        String strOptString3 = data.optString("shareThumbUrl");
        String strOptString4 = data.optString("shareWebUrl");
        if (!(strOptString == null || strOptString.length() == 0)) {
            if (!(strOptString2 == null || strOptString2.length() == 0)) {
                if (!(strOptString3 == null || strOptString3.length() == 0)) {
                    if (!(strOptString4 == null || strOptString4.length() == 0)) {
                        if (env.a() == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ToFriend", "the activity is null!!!", null);
                            b(g("the activity is null"));
                            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToFriend");
                            return;
                        }
                        String strB = pw3.x0.b(strOptString4, fs3.h.a(env.b()));
                        qs3.t tVar = qs3.t.f339587a;
                        qs3.l lVarB = env.b();
                        qs3.u uVar = new qs3.u(null, null, null, null, null, null, null, 0, 255, null);
                        kotlin.jvm.internal.o.d(strOptString);
                        SnsMethodCalculate.markStartTimeMs("setShareTitle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        uVar.f339589b = strOptString;
                        SnsMethodCalculate.markEndTimeMs("setShareTitle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        kotlin.jvm.internal.o.d(strOptString2);
                        SnsMethodCalculate.markStartTimeMs("setShareDesc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        uVar.f339590c = strOptString2;
                        SnsMethodCalculate.markEndTimeMs("setShareDesc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        kotlin.jvm.internal.o.d(strOptString3);
                        SnsMethodCalculate.markStartTimeMs("setShareThumbUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        uVar.f339588a = strOptString3;
                        SnsMethodCalculate.markEndTimeMs("setShareThumbUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        kotlin.jvm.internal.o.d(strOptString4);
                        SnsMethodCalculate.markStartTimeMs("setShareWebUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        uVar.f339591d = strOptString4;
                        SnsMethodCalculate.markEndTimeMs("setShareWebUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
                        String strA = tVar.a(lVarB, uVar);
                        String strB2 = tVar.b(env.b());
                        AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
                        Activity activityA = env.a();
                        String strA2 = fs3.h.a(env.b());
                        String strI = env.b().i();
                        if (strI == null) {
                            strI = "";
                        }
                        adLandingPagesProxy.doTransimt(activityA, strA, strOptString, strOptString3, strOptString2, strB, strB2, strA2, strI);
                        b(l());
                        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToFriend");
                        return;
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ToFriend", "the share info is invalid!!!", null);
        b(g("the share info is invalid!!!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToFriend");
    }
}
