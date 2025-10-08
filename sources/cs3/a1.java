package cs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import nr3.u4;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        String str = strOptString == null ? "" : strOptString;
        String strOptString2 = data.optString("finderLiveId");
        String str2 = strOptString2 == null ? "" : strOptString2;
        String strOptString3 = data.optString("finderLiveFeedExportId");
        String str3 = strOptString3 == null ? "" : strOptString3;
        String strOptString4 = data.optString("finderLiveFeedNonceId");
        String str4 = strOptString4 == null ? "" : strOptString4;
        boolean zOptBoolean = data.optBoolean("openShopShelf", false);
        if (!(str.length() == 0)) {
            if (!(str2.length() == 0)) {
                if (!(str3.length() == 0)) {
                    if (!(str4.length() == 0)) {
                        Activity activityA = env.a();
                        if (activityA == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenFinderLiveUI", "the activity is null, are you sure??", null);
                            b(g("the activity is null"));
                            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI");
                            return;
                        }
                        String strA = fs3.h.a(env.b());
                        String strJ = env.b().j();
                        if (strJ == null) {
                            strJ = "0";
                        }
                        String strL = u4.l(strA, strJ, 9);
                        if (strL == null || strL.length() == 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenFinderLiveUI", "the ad info to finder is invalid!!", null);
                            b(g("the sns ad info to finder is invalid!!"));
                            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI");
                            return;
                        } else {
                            ux1.o.f376758a.f(strL, str);
                            oh5.l lVar = new oh5.l("is_from_ad", Boolean.TRUE);
                            kotlin.jvm.internal.o.d(strL);
                            fr3.h.e(activityA, str, str2, str3, str4, ph5.c1.j(lVar, new oh5.l("key_extra_info", strL), new oh5.l("key_auto_open_shopping_list", Boolean.valueOf(zOptBoolean)), new oh5.l("key_comment_scene_for_ad", Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR))), "0", new z0(this));
                            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI");
                            return;
                        }
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.OpenFinderLiveUI", "the necessary params are empty, please check them!!", null);
        b(g("the input params are invalid!!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenFinderLiveUI");
    }
}
