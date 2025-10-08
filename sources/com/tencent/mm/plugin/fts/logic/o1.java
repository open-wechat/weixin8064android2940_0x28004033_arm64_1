package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes9.dex */
public class o1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f129382d;

    public o1(e2 e2Var) {
        this.f129382d = e2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        e2 e2Var = this.f129382d;
        e2Var.k(0);
        e2Var.f129301p.dead();
        return false;
    }

    public String toString() {
        return super.toString() + "|mBackgroundTimer";
    }
}
