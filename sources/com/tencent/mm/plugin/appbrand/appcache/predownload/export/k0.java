package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.launching.h6;
import com.tencent.mm.plugin.appbrand.launching.m6;
import com.tencent.mm.plugin.appbrand.launching.s6;
import com.tencent.mm.plugin.appbrand.launching.v6;
import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.plugin.appbrand.service.g5;
import wq4.u20;

/* loaded from: classes8.dex */
public final class k0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f71415a;

    /* renamed from: b */
    public final /* synthetic */ int f71416b;

    /* renamed from: c */
    public final /* synthetic */ g5 f71417c;

    /* renamed from: d */
    public final /* synthetic */ f5 f71418d;

    public k0(String str, int i16, g5 g5Var, f5 f5Var) {
        this.f71415a = str;
        this.f71416b = i16;
        this.f71417c = g5Var;
        this.f71418d = f5Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        m6 m6Var = new m6(this.f71415a, "", 0, this.f71416b, new s6(0, true, null, 5, null), false);
        h6 h6Var = v6.f80392a;
        i0 i0Var = new i0(this.f71415a, this.f71416b, m6Var, this.f71417c);
        j0 j0Var = new j0(m6Var, this.f71418d);
        u20 u20Var = new u20();
        u20Var.f411239f = 1;
        return h6.a(h6Var, m6Var, i0Var, j0Var, null, null, u20Var, null, null, null, null, 984, null);
    }
}
