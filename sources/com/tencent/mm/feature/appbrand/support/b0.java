package com.tencent.mm.feature.appbrand.support;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 implements com.tencent.mm.plugin.appbrand.appusage.b1 {

    /* renamed from: a */
    public final /* synthetic */ yr.h f61952a;

    public b0(yr.h hVar) {
        this.f61952a = hVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.b1
    public final void a(boolean z16, String str) {
        yr.h hVar = this.f61952a;
        if (hVar != null) {
            td1.c0 c0Var = (td1.c0) hVar;
            m2.j("MicroMsg.AppBrandRecentDesktopViewModel", "fetchNextPageFromServer: " + z16 + ' ' + str, null);
            td1.d0 d0Var = c0Var.f363631a;
            di5.l lVar = c0Var.f363632b;
            d0Var.getClass();
            ((rd5.t0) rd5.t0.f344539d).p(new td1.b0(d0Var, lVar));
        }
    }
}
