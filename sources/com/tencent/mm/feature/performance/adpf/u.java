package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.adpf.IAdpfState;

/* loaded from: classes10.dex */
public final class u extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f63548b = oh5.h.a(t.f63544d);

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        ((IAdpfState.IMutableAdpfState) ((oh5.n) this.f63548b).getValue()).turnOffSync();
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        ((IAdpfState.IMutableAdpfState) ((oh5.n) this.f63548b).getValue()).turnOnSync();
    }
}
