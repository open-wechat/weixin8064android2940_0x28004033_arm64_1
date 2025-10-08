package com.tencent.luggage.sdk.jsapi.component.service;

import android.content.res.AssetFileDescriptor;
import com.tencent.mm.plugin.appbrand.utils.c3;
import com.tencent.mm.sdk.platformtools.x8;
import fk.r3;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class u implements c3 {

    /* renamed from: a */
    public final String f29042a;

    /* renamed from: b */
    public final String f29043b;

    /* renamed from: c */
    public final long f29044c;

    /* renamed from: d */
    public final x f29045d;

    /* renamed from: e */
    public final n f29046e;

    /* renamed from: f */
    public final boolean f29047f;

    /* renamed from: g */
    public boolean f29048g;

    /* renamed from: h */
    public fk.k1 f29049h;

    /* renamed from: i */
    public final AtomicInteger f29050i;

    /* renamed from: j */
    public final long f29051j;

    /* renamed from: k */
    public final int f29052k;

    public u(String str, String str2, x xVar, n nVar, boolean z16, o oVar) {
        this.f29048g = false;
        this.f29049h = null;
        this.f29050i = new AtomicInteger(2);
        this.f29042a = str;
        this.f29043b = str2;
        boolean z17 = x8.f182599a;
        this.f29044c = (str2 == null ? "" : str2).length();
        this.f29045d = xVar;
        this.f29046e = nVar;
        this.f29047f = z16;
        this.f29051j = System.currentTimeMillis();
        this.f29052k = jc1.l.f(xVar.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c3
    public void a(fk.k1 k1Var) {
        this.f29049h = k1Var;
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        this.f29048g = false;
        c();
    }

    public final void c() {
        if (this.f29050i.decrementAndGet() == 0) {
            fk.k1 k1Var = this.f29049h;
            long j16 = k1Var == null ? this.f29051j : k1Var.f230023a;
            long jCurrentTimeMillis = k1Var == null ? System.currentTimeMillis() : k1Var.f230024b;
            com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
            String str = this.f29042a;
            nVar.f28882i = str;
            nVar.f28883j = this.f29043b;
            nVar.f28884k = this.f29044c;
            this.f29045d.L0(nVar, this.f29048g, j16, jCurrentTimeMillis, this.f29049h);
            this.f29046e.E0(this.f29048g, str, this.f29049h);
            jc1.l.h(this.f29045d.getAppId(), this.f29052k);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f29048g = true;
        c();
        if (this.f29042a.equals("WAServiceMainContext.js")) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f29051j;
            boolean z16 = this.f29047f;
            x xVar = this.f29045d;
            r3.c(2, jCurrentTimeMillis, z16 ? 1 : 0, xVar.getAppId(), -1, 0, xVar.z().i());
        }
    }

    public u(String str, AssetFileDescriptor assetFileDescriptor, x xVar, n nVar, boolean z16, o oVar) {
        this.f29048g = false;
        this.f29049h = null;
        this.f29050i = new AtomicInteger(2);
        this.f29042a = str;
        this.f29043b = null;
        this.f29044c = assetFileDescriptor.getLength();
        this.f29045d = xVar;
        this.f29046e = nVar;
        this.f29047f = z16;
        this.f29051j = System.currentTimeMillis();
        this.f29052k = jc1.l.f(xVar.hashCode() + "", "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
    }
}
