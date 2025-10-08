package kt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import l23.a0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ d f294017d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(1);
        this.f294017d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase$invoke$1$jsApiEnv$1");
        JSONObject obj2 = (JSONObject) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase$invoke$1$jsApiEnv$1");
        o.g(obj2, "obj");
        SnsMethodCalculate.markStartTimeMs("toMBJSONObject", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBaseKt");
        a0 a0Var = new a0();
        Iterator<String> itKeys = obj2.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            a0Var.put(next, obj2.opt(next));
        }
        SnsMethodCalculate.markEndTimeMs("toMBJSONObject", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBaseKt");
        this.f294017d.t(a0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase$invoke$1$jsApiEnv$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.jsapi.base.MBJsApiSnsAdLoggedAsyncBase$invoke$1$jsApiEnv$1");
        return f0Var;
    }
}
