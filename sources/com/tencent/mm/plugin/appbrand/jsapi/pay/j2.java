package com.tencent.mm.plugin.appbrand.jsapi.pay;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class j2 implements j {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77745a;

    /* renamed from: b */
    public final /* synthetic */ int f77746b;

    /* renamed from: c */
    public final /* synthetic */ k2 f77747c;

    public j2(k2 k2Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77747c = k2Var;
        this.f77745a = c0Var;
        this.f77746b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.j
    public void a(boolean z16, String str) {
        k2 k2Var = this.f77747c;
        int i16 = this.f77746b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77745a;
        if (!z16) {
            c0Var.a(i16, k2Var.o("fail"));
            return;
        }
        HashMap map = new HashMap(1);
        map.put("token", str);
        c0Var.a(i16, k2Var.r("ok", map));
    }
}
