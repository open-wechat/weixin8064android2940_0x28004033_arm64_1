package com.tencent.mm.plugin.ting.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l implements p74.b {

    /* renamed from: a */
    public final /* synthetic */ Continuation f164811a;

    /* renamed from: b */
    public final /* synthetic */ h84.a f164812b;

    public l(Continuation continuation, h84.a aVar) {
        this.f164811a = continuation;
        this.f164812b = aVar;
    }

    @Override // p74.b
    public void a() {
        m.a(this.f164811a, false);
    }

    @Override // p74.b
    public void onAnimationEnd() {
        m.a(this.f164811a, true);
        m84.l lVar = (m84.l) this.f164812b;
        lVar.f259904s = true;
        lVar.f87720d.f87646s = true;
    }

    @Override // p74.b
    public void onAnimationStart() {
    }
}
