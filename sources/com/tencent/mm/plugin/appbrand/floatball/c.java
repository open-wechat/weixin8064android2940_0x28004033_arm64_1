package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements fi1.b {

    /* renamed from: a */
    public final /* synthetic */ d f73642a;

    public c(d dVar) {
        this.f73642a = dVar;
    }

    @Override // fi1.b
    public void a() {
        d dVar = this.f73642a;
        m2.j(dVar.f73650v, "onCloseWithAnimation, transform to float ball animation cancel", null);
        dVar.f87776n.q(true);
    }

    @Override // fi1.b
    public void onAnimationEnd() {
        d dVar = this.f73642a;
        m2.j(dVar.f73650v, "onCloseWithAnimation, transform to float ball animation end", null);
        dVar.f87776n.q(false);
    }
}
