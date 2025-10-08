package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes9.dex */
public class q implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f129389d;

    public q(v0 v0Var) {
        this.f129389d = v0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        v0 v0Var = this.f129389d;
        ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(131093, new t0(v0Var, null));
        return false;
    }

    public String toString() {
        return super.toString() + "|atOnceIndexTimer";
    }
}
