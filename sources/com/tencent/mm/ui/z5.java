package com.tencent.mm.ui;

import wq4.dk4;
import wq4.sj4;

/* loaded from: classes9.dex */
public final class z5 implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ b6 f199308d;

    public z5(b6 b6Var) {
        this.f199308d = b6Var;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        f60.b0 state = (f60.b0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        boolean z16 = this.f199308d.f185615a.f185060t.f221314g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreTopStoryRedLogic", "isExpose: " + z16 + ", action: " + state.f233567d, null);
        b6 b6Var = this.f199308d;
        ft4.d dVar = state.f233567d;
        if (dVar == null || !(dVar instanceof g60.i)) {
            return;
        }
        g60.i iVar = (g60.i) dVar;
        StringBuilder sb6 = new StringBuilder("start process ");
        StringBuilder sb7 = new StringBuilder("NewLifeShowFindRedDotAction(redDotCacheData=");
        sj4 sj4Var = iVar.f236172b;
        sb7.append(sj4Var != null ? sj4Var.toJSON() : null);
        sb7.append(", isNewLifeRedDot=");
        sb7.append(iVar.f236173c);
        sb7.append(", tipsInfo=");
        dk4 dk4Var = iVar.f236174d;
        sb7.append(dk4Var != null ? dk4Var.toJSON() : null);
        sb7.append(", source='");
        sb7.append(iVar.f236175e);
        sb7.append("')");
        sb6.append(sb7.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreTopStoryRedLogic", sb6.toString(), null);
        ((f60.v) bv4.n0.c(f60.v.class)).getClass();
        ((rd5.t0) rd5.t0.f344539d).B(new y5(b6Var, iVar, false, ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).sa(), z16));
    }
}
