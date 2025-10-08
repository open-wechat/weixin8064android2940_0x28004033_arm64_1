package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class x extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("appId");
        String strOptString2 = data.optString("pkg");
        String strOptString3 = data.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID);
        boolean zOptBoolean = data.optBoolean("useGameDownloadWidget", false);
        if (f()) {
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.d(strOptString2);
            kotlin.jvm.internal.o.d(strOptString3);
            p(strOptString, strOptString2, strOptString3, zOptBoolean, new u(this));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("appId", strOptString);
            bundle.putString("pkg", strOptString2);
            bundle.putString(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, strOptString3);
            bundle.putBoolean("useGameDownloadWidget", zOptBoolean);
            i(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
    }

    @Override // bs3.d
    public void n(Bundle bundle) {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
        int i16 = -1;
        int iF = com.tencent.mm.sdk.platformtools.c2.f(bundle, "error", -1);
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "pkgInfo");
        if (strK == null) {
            strK = "{}";
        }
        try {
            jSONObject = new JSONObject(strK);
            i16 = iF;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.GetAdChannelApp", "the parse json failed", null);
            jSONObject = new JSONObject();
        }
        q(i16, jSONObject);
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "appId");
        String str = strK == null ? "" : strK;
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "pkg");
        String str2 = strK2 == null ? "" : strK2;
        String strK3 = com.tencent.mm.sdk.platformtools.c2.k(bundle, AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID);
        p(str, str2, strK3 == null ? "" : strK3, com.tencent.mm.sdk.platformtools.c2.b(bundle, "useGameDownloadWidget", false), new v(bVar));
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
        return null;
    }

    public final void p(String str, String str2, String str3, boolean z16, di5.p pVar) {
        SnsMethodCalculate.markStartTimeMs("request", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
        rg0.j1.d().g(new vx3.b(str, str2, str3, z16));
        rg0.j1.d().a(1210, new w(pVar, str2));
        SnsMethodCalculate.markEndTimeMs("request", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
    }

    public final void q(int i16, JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("toJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
        if (i16 != 0 || jSONObject.length() <= 0) {
            b(bs3.d.k(this, -1, "get ad channel app info failed!", null, 4, null));
        } else {
            m(jSONObject);
            b(jSONObject);
        }
        SnsMethodCalculate.markEndTimeMs("toJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo");
    }
}
