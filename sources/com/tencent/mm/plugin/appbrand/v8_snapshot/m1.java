package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.eclipsesource.mmv8.V8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m1 f85534d = new m1();

    public m1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            fk.x.a();
            jSONObject.put("mmnodeVersion", V8.getNodeVersion());
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
