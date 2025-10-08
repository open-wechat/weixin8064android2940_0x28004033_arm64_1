package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import nt0.i2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i2 f76008a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f76009b;

    public z(e0 e0Var, i2 i2Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f76008a = i2Var;
        this.f76009b = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.coverview.c
    public void a(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        m5 d0Var = new d0();
        HashMap map = new HashMap();
        map.put("data", str2);
        map.put("stage", str);
        map.put("drag", jSONObject);
        map.put("target", jSONObject2);
        d0Var.t(map);
        m2.j("MicroMsg.JsApiInsertTextView", "callback stage:%s, drag:%s, data:%s\uff0c target:%s", str, jSONObject, str2, jSONObject2);
        boolean zEquals = "webview".equals(this.f76008a.f("sendTo", null));
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f76009b;
        if (zEquals) {
            tVar.w(d0Var);
        } else {
            tVar.j(d0Var, null);
        }
    }
}
