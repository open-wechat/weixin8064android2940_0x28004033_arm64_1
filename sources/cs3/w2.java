package cs3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class w2 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        String strConcat;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToTimeline");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ToTimeline", "the activity is null in share method", null);
            b(g("the activity is null in share method"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToTimeline");
            return;
        }
        String strOptString = data.optString("shareTitle");
        String strOptString2 = data.optString("shareDesc");
        String strOptString3 = data.optString("shareThumbUrl");
        String strOptString4 = data.optString("shareWebUrl");
        if (!(strOptString == null || strOptString.length() == 0)) {
            if (!(strOptString2 == null || strOptString2.length() == 0)) {
                if (!(strOptString3 == null || strOptString3.length() == 0)) {
                    if (!(strOptString4 == null || strOptString4.length() == 0)) {
                        String strB = pw3.x0.b(strOptString4, fs3.h.a(env.b()));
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
                        qs3.t tVar = qs3.t.f339587a;
                        String strA = tVar.a(env.b(), uVar);
                        String strB2 = tVar.b(env.b());
                        int iL = env.b().l();
                        Intent intent = new Intent();
                        intent.putExtra("Ksnsupload_link", strB);
                        intent.putExtra("Ksnsupload_title", strOptString);
                        intent.putExtra("Ksnsupload_imgurl", strOptString3);
                        intent.putExtra("Ksnsupload_canvas_info", strA);
                        intent.putExtra("Ksnsupload_contentattribute", 0);
                        intent.putExtra("Ksnsupload_source", 1);
                        intent.putExtra("Ksnsupload_type", 1);
                        intent.putExtra("key_snsad_statextstr", strB2);
                        intent.putExtra("need_result", true);
                        switch (iL) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 9:
                            case 10:
                            case 11:
                                strConcat = "sns_0";
                                break;
                            case 5:
                            case 6:
                                strConcat = "msg_" + com.tencent.mm.sdk.platformtools.c2.g(intent, "msg_id", Integer.MIN_VALUE);
                                break;
                            case 7:
                                String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "sns_landing_favid");
                                if (strL == null) {
                                    strL = "";
                                }
                                strConcat = "fav_".concat(strL);
                                break;
                            case 8:
                            default:
                                strConcat = "sns_";
                                break;
                        }
                        String strA2 = nt0.k2.a(strConcat);
                        nt0.k2.d().c(strA2, true).i("prePublishId", strConcat);
                        intent.putExtra("reportSessionId", strA2);
                        intent.putExtra("KSnsIsUploadAdLandingPage", true);
                        oq4.l.o(env.a(), "sns", ".ui.SnsUploadUI", intent, 2001, false);
                        Activity activityA = env.a();
                        if (activityA != null) {
                            activityA.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
                        }
                        b(l());
                        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToTimeline");
                        return;
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ToFriend", "the share info is invalid!!!", null);
        b(g("the share info is invalid!!!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShareToTimeline");
    }
}
