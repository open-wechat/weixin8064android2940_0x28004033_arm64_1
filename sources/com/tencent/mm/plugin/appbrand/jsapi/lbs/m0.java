package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class m0 implements cd1.b {

    /* renamed from: d */
    public final /* synthetic */ t8 f76647d;

    /* renamed from: e */
    public final /* synthetic */ int f76648e;

    /* renamed from: f */
    public final /* synthetic */ r0 f76649f;

    public m0(r0 r0Var, t8 t8Var, int i16) {
        this.f76649f = r0Var;
        this.f76647d = t8Var;
        this.f76648e = i16;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        m2.j("MicroMsg.JsApiOpenMapApp", "errCode:%d, errStr:%s, location:%s", Integer.valueOf(i16), str, aVar);
        r0 r0Var = this.f76649f;
        y0 y0Var = r0Var.f76669o;
        t8 t8Var = this.f76647d;
        y0Var.b(t8Var.getRuntime());
        int i17 = this.f76648e;
        if (i16 != 0) {
            HashMap map = new HashMap(1);
            map.put("errCode", Integer.valueOf(i16));
            t8Var.a(i17, r0Var.r("fail:" + str, map));
            return;
        }
        LocationInfo locationInfo = r0Var.f76671q;
        locationInfo.f135915e = aVar.f22952a;
        locationInfo.f135916f = aVar.f22953b;
        locationInfo.f135917g = 15;
        x3.h(new l0(this));
        t8Var.a(i17, r0Var.o("ok"));
    }
}
