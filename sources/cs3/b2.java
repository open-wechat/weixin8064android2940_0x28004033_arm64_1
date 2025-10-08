package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b2 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ReportAdChannel");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID);
        String strOptString2 = data.optString("content");
        if (!(strOptString == null || wk5.n0.K(strOptString))) {
            if (!(strOptString2 == null || wk5.n0.K(strOptString2))) {
                pw3.l0.a(strOptString, strOptString2);
                b(l());
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ReportAdChannel");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("SnsAdMB.JsApi", "the key or content is empty, Please check it!!", null);
        b(g(": the key or content is empty, Please check it"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ReportAdChannel");
    }
}
