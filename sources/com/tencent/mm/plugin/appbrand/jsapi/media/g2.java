package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes.dex */
public class g2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f76967e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f76968f;

    public g2(i2 i2Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f76968f = i2Var;
        this.f76966d = c0Var;
        this.f76967e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        HashMap map = new HashMap(1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCheckDeviceSupportHevc", "supportHevc:%b", Boolean.valueOf(iPCBoolean.f64400d));
        map.put("supportHevc", Boolean.valueOf(iPCBoolean.f64400d));
        i2 i2Var = this.f76968f;
        i2Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        this.f76966d.a(this.f76967e, i2Var.t("ok", map));
    }
}
