package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes9.dex */
public final class l1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ m1 f129350d;

    public l1(m1 m1Var) {
        this.f129350d = m1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m1 m1Var = this.f129350d;
        es2.y yVar = m1Var.f129354e;
        if (yVar == null) {
            return false;
        }
        ((com.tencent.mm.plugin.fts.t) yVar).b(m1Var.f129356g + 1, new h1(m1Var));
        return false;
    }

    public String toString() {
        return super.toString() + "|updateKefuContactTimer";
    }
}
