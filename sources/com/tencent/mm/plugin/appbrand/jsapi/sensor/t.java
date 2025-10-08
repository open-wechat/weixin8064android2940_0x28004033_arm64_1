package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.plugin.appbrand.utils.f4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public final class t implements f4 {

    /* renamed from: a */
    public final String f78140a;

    public t(String str) {
        this.f78140a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.f4
    public void a(e4 e4Var, e4 e4Var2) {
        m2.j("MicroMsg.JsApiEnableDeviceOrientation", "OrientationListener lastOrientation:" + e4Var.name() + "; newOrientation:" + e4Var2.name(), null);
        x3.i(new s(this, e4Var2), 500L);
    }
}
