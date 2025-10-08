package com.tencent.mm.plugin.mv.ui.uic;

import wq4.wz0;

/* loaded from: classes9.dex */
public final class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMainUIC f142228d;

    /* renamed from: e */
    public final /* synthetic */ wz0 f142229e;

    /* renamed from: f */
    public final /* synthetic */ xa3.u f142230f;

    public b2(MusicMvMainUIC musicMvMainUIC, wz0 wz0Var, xa3.u uVar) {
        this.f142228d = musicMvMainUIC;
        this.f142229e = wz0Var;
        this.f142230f = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicMvMainUIC.C3(this.f142228d, this.f142229e, this.f142230f.hashCode());
    }
}
