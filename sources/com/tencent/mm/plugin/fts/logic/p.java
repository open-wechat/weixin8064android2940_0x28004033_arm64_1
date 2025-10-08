package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes9.dex */
public class p implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public int f129384d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f129385e;

    public p(v0 v0Var) {
        this.f129385e = v0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.plugin.fts.d0 d0Var = (com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class);
        if (!(d0Var.f129188i || !d0Var.f129189m)) {
            int i16 = this.f129384d + 1;
            this.f129384d = i16;
            if (i16 < 6) {
                return true;
            }
        }
        v0 v0Var = this.f129385e;
        ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(131093, new t0(v0Var, null));
        this.f129384d = 0;
        return true;
    }

    public String toString() {
        return super.toString() + "|delayIndexTimer";
    }
}
