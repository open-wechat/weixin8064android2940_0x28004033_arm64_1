package com.tencent.mm.plugin.appbrand.headless;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.l8;
import kotlin.jvm.internal.c0;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f73881d;

    /* renamed from: e */
    public final /* synthetic */ c0 f73882e;

    /* renamed from: f */
    public final /* synthetic */ y f73883f;

    public v(k6 k6Var, c0 c0Var, y yVar) {
        this.f73881d = k6Var;
        this.f73882e = c0Var;
        this.f73883f = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k6 k6Var = this.f73881d;
        t tVar = new t(k6Var);
        if (k6Var != null) {
            l8 l8Var = new l8(tVar);
            if (k6Var.S) {
                l8Var.a();
            } else {
                k6Var.F.add(l8Var);
            }
        }
        y.a(k6Var, this.f73883f, new u(this.f73882e));
    }
}
