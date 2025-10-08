package com.tencent.mm.plugin.appbrand.jsapi.pay;

import java.util.Map;

/* loaded from: classes8.dex */
public class a1 implements g {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77705a;

    /* renamed from: b */
    public final /* synthetic */ int f77706b;

    /* renamed from: c */
    public final /* synthetic */ b1 f77707c;

    public a1(b1 b1Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77707c = b1Var;
        this.f77705a = c0Var;
        this.f77706b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.g
    public void a(String str, Map map) {
        this.f77705a.a(this.f77706b, this.f77707c.r(str, map));
    }
}
