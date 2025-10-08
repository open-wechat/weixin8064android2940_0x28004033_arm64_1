package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ut3.b bVar) {
        super(2);
        this.f205856d = bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo$onServerRun$1");
        int iIntValue = ((Number) obj).intValue();
        JSONObject data = (JSONObject) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo$onServerRun$1");
        kotlin.jvm.internal.o.g(data, "data");
        ut3.b bVar = this.f205856d;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("error", iIntValue);
            String string = data.toString();
            if (string == null) {
                string = "{}";
            }
            bundle.putString("pkgInfo", string);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo$onServerRun$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetAdChannelAppInfo$onServerRun$1");
        return f0Var;
    }
}
