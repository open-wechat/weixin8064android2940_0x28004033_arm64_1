package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u8 extends r8 {
    public static final int CTRL_INDEX = 905;
    public static final String NAME = "openAddressWithLightMode";

    public u8() {
        ib1.e.a(NAME);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.r8
    public void C(Intent intent, c0 c0Var, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(intent, "intent");
        intent.putExtra("force_light_mode", jSONObject != null ? jSONObject.optBoolean("forceLightMode", false) : false);
    }
}
