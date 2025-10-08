package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f128357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e32.c0 f128358f;

    public y5(c75.s0 s0Var, sf2.r1 r1Var, e32.c0 c0Var) {
        this.f128356d = s0Var;
        this.f128357e = r1Var;
        this.f128358f = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((FinderVideoLayout) this.f128356d.n(R.id.e_k)).setBulletLifecycle(!this.f128357e.L1() ? null : this.f128358f.getPlayStatusListener());
    }
}
