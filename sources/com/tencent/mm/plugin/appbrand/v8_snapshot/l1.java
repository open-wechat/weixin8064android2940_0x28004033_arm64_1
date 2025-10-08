package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.eclipsesource.mmv8.V8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f85520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(n1 n1Var) {
        super(0);
        this.f85520d = n1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            this.f85520d.getClass();
            jSONObject.put("v8Flag", "");
            jSONObject.put("keepCompiledData", o1.f85547a);
            fk.x.a();
            jSONObject.put("mmv8Version", V8.getV8Version());
            jSONObject.put("compress", false);
            jSONObject.put("snapshotHarmonyShippingFeatures", true);
            jSONObject.put("v8Debug", false);
            jSONObject.put("mmj2v8Version", "1.0.24");
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
