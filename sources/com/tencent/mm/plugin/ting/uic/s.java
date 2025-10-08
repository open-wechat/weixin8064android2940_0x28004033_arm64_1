package com.tencent.mm.plugin.ting.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s implements p74.b {

    /* renamed from: a */
    public final /* synthetic */ Continuation f164831a;

    public s(Continuation continuation) {
        this.f164831a = continuation;
    }

    @Override // p74.b
    public void a() {
        z.D3(this.f164831a, false);
    }

    @Override // p74.b
    public void onAnimationEnd() {
        z.D3(this.f164831a, true);
    }

    @Override // p74.b
    public void onAnimationStart() {
    }
}
