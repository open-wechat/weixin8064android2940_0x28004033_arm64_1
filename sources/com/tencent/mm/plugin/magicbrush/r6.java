package com.tencent.mm.plugin.magicbrush;

/* loaded from: classes8.dex */
public final class r6 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t6 f139378a;

    public r6(t6 t6Var) {
        this.f139378a = t6Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("MagicPkgFeatureService", "onEnterForeground", null);
        this.f139378a.ya().d();
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("MagicPkgFeatureService", "onExitForeground", null);
    }
}
