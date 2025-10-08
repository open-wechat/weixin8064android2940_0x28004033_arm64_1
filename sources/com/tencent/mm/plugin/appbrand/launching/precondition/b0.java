package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.launching.b1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f80072a;

    public b0(d0 d0Var) {
        this.f80072a = d0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.b1
    public final void a() {
        m2.j("MicroMsg.AppBrandPreRenderColdStartService.Loader", "run()-showPrompt, id:" + this.f80072a.f80078d, null);
    }
}
