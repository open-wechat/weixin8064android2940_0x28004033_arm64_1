package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class g implements fi1.b {

    /* renamed from: a */
    public final /* synthetic */ i f73669a;

    public g(i iVar) {
        this.f73669a = iVar;
    }

    @Override // fi1.b
    public void a() {
        i iVar = this.f73669a;
        m2.j(iVar.f73680w, "onAnimationCancel#onClosePermissionAllowed", null);
        iVar.f87776n.q(true);
    }

    @Override // fi1.b
    public void onAnimationEnd() {
        i iVar = this.f73669a;
        m2.j(iVar.f73680w, "onAnimationEnd#onClosePermissionAllowed", null);
        iVar.f87776n.q(false);
    }
}
