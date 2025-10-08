package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class vb0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ xb0 f108665d;

    public vb0(xb0 xb0Var) {
        this.f108665d = xb0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        xb0 xb0Var = this.f108665d;
        com.tencent.mm.sdk.platformtools.m2.j(xb0Var.f108984s, "onVideoPlayStateChange: " + ((zd2.f) obj), null);
        xb0Var.s1();
    }
}
