package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes9.dex */
public class l2 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ x2 f129351d;

    public l2(x2 x2Var) {
        this.f129351d = x2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        x2 x2Var = this.f129351d;
        if (!x2Var.f129499i) {
            x2Var.f129499i = true;
            es2.y yVar = x2Var.f129495e;
            if (yVar != null) {
                ((com.tencent.mm.plugin.fts.t) yVar).b(131112, new n2(x2Var, null));
            }
        }
        x2Var.f129501n.dead();
        return false;
    }

    public String toString() {
        return super.toString() + "|mBackgroundTimer";
    }
}
