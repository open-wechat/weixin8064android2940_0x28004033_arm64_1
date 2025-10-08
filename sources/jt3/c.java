package jt3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import l23.a0;
import nx3.n0;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class c extends kt3.e {
    @Override // l23.c0
    public String f() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetAdPageDataSync");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetAdPageDataSync");
        return "getAdPageDataSync";
    }

    @Override // kt3.e
    public a0 r(a0 data) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetAdPageDataSync");
        kotlin.jvm.internal.o.g(data, "data");
        l23.e eVar = this.f295323a;
        Activity activityB = eVar != null ? eVar.B() : null;
        n0 n0VarR7 = activityB instanceof SnsAdNativeLandingPagesUI ? ((SnsAdNativeLandingPagesUI) activityB).r7() : activityB instanceof VideoFullScreenActivity ? ((VideoFullScreenActivity) activityB).K6() : new qs3.l();
        HashMap map = new HashMap();
        map.put(oa.b.SOURCE, Integer.valueOf(x8.o1(Integer.valueOf(n0VarR7.l()), 0)));
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(x8.o1(Integer.valueOf(n0VarR7.l()), 0)));
        map.put("originScene", Integer.valueOf(x8.q1(Integer.valueOf(n0VarR7.g()))));
        map.put("uxinfo", fs3.h.a(n0VarR7));
        SnsMethodCalculate.markStartTimeMs("getUin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = n0VarR7.f315177f;
        SnsMethodCalculate.markEndTimeMs("getUin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        if (str == null) {
            str = "";
        }
        map.put("uin", str);
        map.put("bizId", Integer.valueOf(n0VarR7.d()));
        String strC = n0VarR7.c();
        if (strC == null) {
            strC = "";
        }
        map.put("aid", strC);
        String strM = n0VarR7.m();
        if (strM == null) {
            strM = "";
        }
        map.put("traceId", strM);
        map.put("canvasId", Long.valueOf(x8.E1(n0VarR7.e())));
        String strP = n0VarR7.p();
        if (strP == null) {
            strP = "";
        }
        map.put("viewId", strP);
        String strJ = n0VarR7.j();
        if (strJ == null) {
            strJ = "";
        }
        map.put("snsId", strJ);
        String strJ2 = n0VarR7.j();
        if (strJ2 == null) {
            strJ2 = "";
        }
        map.put("rawSnsId", strJ2);
        String strF = n0VarR7.f();
        if (strF == null) {
            strF = "";
        }
        map.put("commInfo", strF);
        String strA = n0VarR7.a();
        if (strA == null) {
            strA = "";
        }
        map.put("adExtInfo", strA);
        String strI = n0VarR7.i();
        map.put("pageId", strI != null ? strI : "");
        map.put("isHalfScreenMode", Boolean.valueOf(n0VarR7.s()));
        map.put("isNativeAd", Boolean.valueOf(n0VarR7.t()));
        a0 a0VarL = l(map);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.MBJsApiGetAdPageDataSync");
        return a0VarL;
    }
}
