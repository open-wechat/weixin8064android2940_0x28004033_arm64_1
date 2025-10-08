package d33;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import l23.a0;
import l23.b0;
import l23.x;
import rg0.j1;
import rj1.f0;
import sj1.u;

/* loaded from: classes.dex */
public final class l extends b0 {
    @Override // l23.c0
    public String f() {
        return "openUrlWithExtraWebview";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        ((tk0.a0) ((tk0.r) n0.c(tk0.r.class))).aa(tk0.t.f365133m);
        String strOptString = data.optString("url");
        if (x8.K0(strOptString)) {
            r().invoke(i(x.f295370d));
            return;
        }
        m2.j("MicroMsg.MBJsApiOpenUrlWithExtraWebview", "url:" + strOptString, null);
        Intent intentPutExtra = new Intent().putExtra("rawUrl", strOptString);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
        intentPutExtra.putExtra("geta8key_scene", iOptInt);
        String strOptString2 = data.optString("adUxInfo", "");
        he3.a.c("MagicBrush", "openUrlWithExtraWebView", strOptString2, "param");
        String strOptString3 = data.optString("adIsNeedReport");
        if (kotlin.jvm.internal.o.b(strOptString3 == null ? "" : strOptString3, "1")) {
            Bundle bundle = new Bundle();
            bundle.putString("ad_report_ux_info", strOptString2);
            bundle.putInt("ad_report_scene", iOptInt);
            bundle.putBoolean("ad_need_report", true);
            intentPutExtra.putExtra("ad_report_bundle", bundle);
            m2.j("MicroMsg.MBJsApiOpenUrlWithExtraWebview", "adIsNeedReport=" + strOptString3 + ", adScene=" + iOptInt + " , adUxInfo:" + strOptString2, null);
        }
        intentPutExtra.putExtra("ad_ux_info_for_jsapi_pay", strOptString2);
        String strOptString4 = data.optString("commonUxInfo", "");
        he3.a.d("MagicBrush", "openUrlWithExtraWebView", strOptString4, "param");
        intentPutExtra.putExtra("common_ux_info_for_jsapi_pay", strOptString4);
        ((f0) ((u) j1.s(u.class))).getClass();
        intentPutExtra.putExtra("kBizSessionId", i1.f183472b);
        l23.e eVar = this.f295323a;
        oq4.l.j(eVar != null ? eVar.B() : null, "webview", ".ui.tools.WebViewUI", intentPutExtra, null);
        r().invoke(k());
    }
}
