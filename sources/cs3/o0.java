package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o0 implements ds3.b {

    /* renamed from: a, reason: collision with root package name */
    public final bs3.a f205805a;

    public o0(bs3.a aVar) {
        this.f205805a = aVar;
    }

    public void a(String pkg) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OnInstallAction");
        kotlin.jvm.internal.o.g(pkg, "pkg");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.InstallAction", "{pkg:\"" + pkg + "\", installed:1}", null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pkg", pkg);
        jSONObject.put("installed", 1);
        bs3.a aVar = this.f205805a;
        if (aVar != null) {
            aVar.a("onApkInstalled", jSONObject);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OnInstallAction");
    }
}
