package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Bundle;
import java.util.LinkedHashMap;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class p implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f77777e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f77778f;

    public p(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, q qVar) {
        this.f77776d = c0Var;
        this.f77777e = i16;
        this.f77778f = qVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        Bundle bundle = (Bundle) obj;
        af0.c.b("MicroMsg.JsApiGetAccessibilitySecureRiskInfoWC", "callback result", new Object[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_readmode_enable", Boolean.valueOf(bundle.getBoolean("is_readmode_enable")));
        linkedHashMap.put("is_risk", Boolean.valueOf(bundle.getBoolean("is_risk")));
        q qVar = this.f77778f;
        qVar.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        linkedHashMap.put("errno", 0);
        this.f77776d.a(this.f77777e, qVar.t("ok", linkedHashMap));
    }
}
