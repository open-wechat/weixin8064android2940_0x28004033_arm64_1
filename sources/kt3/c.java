package kt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import pk0.j0;

/* loaded from: classes4.dex */
public final class c implements bs3.a {

    /* renamed from: a */
    public final /* synthetic */ d f294018a;

    public c(d dVar) {
        this.f294018a = dVar;
    }

    @Override // bs3.a
    public final void a(String event, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase$invoke$1$jsApiEnv$2");
        o.g(event, "event");
        o.g(data, "data");
        l23.e eVar = this.f294018a.f295323a;
        if (eVar instanceof j0) {
            m2.j("SnsAdMB.JsApi", "[" + event + "]: " + data, null);
            String string = data.toString();
            o.f(string, "toString(...)");
            ((j0) eVar).K(event, string);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase$invoke$1$jsApiEnv$2");
    }
}
