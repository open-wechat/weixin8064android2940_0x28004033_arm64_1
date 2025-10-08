package com.tencent.mm.plugin.appbrand.jsapi.pay;

import java.util.Map;

/* loaded from: classes8.dex */
public class a2 implements g {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77708a;

    /* renamed from: b */
    public final /* synthetic */ int f77709b;

    /* renamed from: c */
    public final /* synthetic */ b2 f77710c;

    public a2(b2 b2Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77710c = b2Var;
        this.f77708a = c0Var;
        this.f77709b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.g
    public void a(String str, Map map) {
        this.f77708a.a(this.f77709b, this.f77710c.r(str, map));
    }
}
