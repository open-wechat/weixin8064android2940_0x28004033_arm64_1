package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class i implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77539a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f77540b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f77541c;

    public i(j jVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77541c = jVar;
        this.f77539a = lVar;
        this.f77540b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.nfc.f
    public void onResult(int i16, String str) {
        m2.j("MicroMsg.JsApiGetHCEState", "checkIsSupport onResult errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        j jVar = this.f77541c;
        int i17 = this.f77540b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77539a;
        if (i16 == 0) {
            lVar.a(i17, v.a(jVar, i16, "ok", map));
            return;
        }
        lVar.a(i17, v.a(jVar, i16, "fail " + str, map));
    }
}
