package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class u9 extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.s("LoaderStateStore", "onEnterBackground", null);
        y9 y9Var = z9.f102640g;
        if (y9Var.b()) {
            y9Var.a().a();
        } else {
            z9.f102641h.clear();
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
    }
}
