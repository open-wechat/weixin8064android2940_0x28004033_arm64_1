package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.plugin.appbrand.ic;
import com.tencent.mm.plugin.appbrand.xb;

/* loaded from: classes6.dex */
public final class k4 implements ic {

    /* renamed from: a */
    public boolean f85248a;

    /* renamed from: b */
    public final /* synthetic */ n4 f85249b;

    public k4(n4 n4Var) {
        this.f85249b = n4Var;
        xb xbVar = n4Var.f85266a.f70464e;
        if (xbVar != null) {
            b(xbVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ic
    public void a() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ic
    public void b(xb container) {
        kotlin.jvm.internal.o.g(container, "container");
        if (this.f85248a) {
            return;
        }
        n4 n4Var = this.f85249b;
        com.tencent.mm.sdk.platformtools.m2.j(n4Var.f85267b, "onAttachedToRuntimeContainer, first blood", null);
        n4Var.a();
        this.f85248a = true;
    }
}
