package com.tencent.mm.plugin.appbrand.profile;

import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f82594d;

    /* renamed from: e */
    public final /* synthetic */ l0 f82595e;

    public k(o oVar, l0 l0Var) {
        this.f82594d = oVar;
        this.f82595e = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f82594d;
        t8 t8Var = oVar.f82600e;
        jc1.b bVarC = jc1.l.c(String.valueOf(t8Var != null ? Integer.valueOf(t8Var.hashCode()) : null));
        StringBuilder sb6 = new StringBuilder("appId:$");
        t8 t8Var2 = oVar.f82600e;
        sb6.append(t8Var2 != null ? Integer.valueOf(t8Var2.hashCode()) : null);
        sb6.append(':');
        sb6.append(bVarC);
        sb6.append(" initTraceBinding v8.isolatePtr:");
        l0 l0Var = this.f82595e;
        sb6.append(l0Var.Q());
        sb6.append(" v8.contextPtr:");
        sb6.append(l0Var.L());
        m2.j("Luggage.LuggageProfileManager", sb6.toString(), null);
        if (bVarC != null) {
            bVarC.d(l0Var.Q(), l0Var.L());
        }
    }
}
