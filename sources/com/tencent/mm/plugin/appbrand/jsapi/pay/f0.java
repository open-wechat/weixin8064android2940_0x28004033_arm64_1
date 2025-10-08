package com.tencent.mm.plugin.appbrand.jsapi.pay;

import java.util.Map;

/* loaded from: classes8.dex */
public class f0 implements g {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77730a;

    /* renamed from: b */
    public final /* synthetic */ int f77731b;

    /* renamed from: c */
    public final /* synthetic */ g0 f77732c;

    public f0(g0 g0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77732c = g0Var;
        this.f77730a = c0Var;
        this.f77731b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.g
    public void a(String str, Map map) {
        this.f77730a.a(this.f77731b, this.f77732c.r(str, map));
    }
}
