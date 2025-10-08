package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.plugin.appbrand.page.p5;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes6.dex */
public final class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 280;
    private static final String NAME = "getRegionData";

    /* renamed from: g */
    public static final AtomicReference f77852g = new AtomicReference();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        WeakReference weakReference = new WeakReference((p5) lVar);
        ((t0) t0.f344539d).h(new g(this, weakReference, i16), "MicroMsg.AppBrand.JsApiGetRegionData");
    }
}
