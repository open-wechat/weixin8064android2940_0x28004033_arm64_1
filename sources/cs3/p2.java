package cs3;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p2 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws JSONException {
        String str;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("qrUrl");
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = data.optString("qrExtInfo");
        String str2 = strOptString2 == null ? "" : strOptString2;
        boolean zOptBoolean = data.optBoolean("needUpdateQRUrl", false);
        boolean zOptBoolean2 = data.optBoolean("useLBS", false);
        double dOptDouble = data.optDouble("latitude", 0.0d);
        double dOptDouble2 = data.optDouble("longitude", 0.0d);
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        if (strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ScanQRCode", "the qr url is empty!!!", null);
            b(g("the qr url is empty!!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
            return;
        }
        if (env.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ScanQRCode", "the activity is null!!!", null);
            b(g("the activity is null!!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
            return;
        }
        if (zOptBoolean2) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("latitude", dOptDouble);
            jSONObject.put("longitude", dOptDouble2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.d(string);
            str = string;
        } else {
            str = "";
        }
        String strO = env.b().o();
        String str3 = strO == null ? "" : strO;
        String strJ = env.b().j();
        String str4 = strJ == null ? "" : strJ;
        Activity activityA = env.a();
        qs3.l lVarB = env.b();
        Bundle bundle = new Bundle();
        bundle.putString("qrExtInfo", str2);
        bundle.putInt("qrIsDirectJump", 1);
        bundle.putBoolean("qrInitBottomSheet", false);
        pw3.a0 a0Var = new pw3.a0(activityA, lVarB, iOptInt, bundle);
        if (zOptBoolean) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.ScanQRCode", "the need update qr url is true", null);
            j2 j2Var = new j2(this, a0Var, strOptString);
            SnsMethodCalculate.markStartTimeMs("request", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
            rg0.j1.d().a(TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, new l2(j2Var));
            rg0.j1.d().g(new vx3.m(str, str2, "", str3, "", str4));
            SnsMethodCalculate.markEndTimeMs("request", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
        } else {
            p(strOptString, a0Var);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
    }

    public final void p(String str, pw3.a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("work", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
        String strL = mx3.t0.l("adId", str);
        if ((strL == null || strL.length() == 0) || !w6.k(strL)) {
            o2 o2Var = new o2(this, a0Var, str);
            SnsMethodCalculate.markStartTimeMs("download", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
            mx3.t0.d("adId", str, new k2(str, o2Var));
            SnsMethodCalculate.markEndTimeMs("download", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
        } else {
            a0Var.k(strL, str, m2.f205800a);
            b(l());
        }
        SnsMethodCalculate.markEndTimeMs("work", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
    }
}
