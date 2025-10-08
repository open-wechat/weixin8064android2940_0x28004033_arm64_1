package com.tencent.mm.plugin.ting.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p0 implements p74.b {

    /* renamed from: a */
    public final /* synthetic */ Continuation f164823a;

    /* renamed from: b */
    public final /* synthetic */ h84.a f164824b;

    public p0(Continuation continuation, h84.a aVar) {
        this.f164823a = continuation;
        this.f164824b = aVar;
    }

    @Override // p74.b
    public void a() {
        q0.a(this.f164823a, false);
    }

    @Override // p74.b
    public void onAnimationEnd() {
        q0.a(this.f164823a, true);
        q84.e eVar = (q84.e) this.f164824b;
        eVar.f259904s = true;
        eVar.f87720d.f87646s = true;
    }

    @Override // p74.b
    public void onAnimationStart() {
    }
}
