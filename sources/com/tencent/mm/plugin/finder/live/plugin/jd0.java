package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class jd0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld0 f107075d;

    public jd0(ld0 ld0Var) {
        this.f107075d = ld0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.f fVar = (zd2.f) obj;
        ld0 ld0Var = this.f107075d;
        com.tencent.mm.sdk.platformtools.m2.j(ld0Var.f107309v, "onVideoPlayStateChange: " + fVar, null);
        int i16 = fVar == null ? -1 : id0.f106996a[fVar.ordinal()];
        com.tencent.mm.plugin.finder.live.widget.v30 v30Var = ld0Var.f107313z;
        if (i16 == 1 || i16 == 2) {
            v30Var.A.setAlpha(1.0f);
            v30Var.f113384z.setAlpha(1.0f);
        } else if (i16 == 3 || i16 == 4) {
            v30Var.A.setAlpha(0.0f);
            v30Var.f113384z.setAlpha(0.0f);
        }
    }
}
