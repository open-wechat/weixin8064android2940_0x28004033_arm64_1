package com.tencent.mm.plugin.multitask;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import gf5.dw;
import gf5.v70;
import java.util.HashSet;

@cv4.b
/* loaded from: classes9.dex */
public final class j1 extends ug0.o implements k0 {
    public MultiTaskInfo Ca(String multiTaskId, int i16) {
        kotlin.jvm.internal.o.g(multiTaskId, "multiTaskId");
        if (!ug0.g.class.isAssignableFrom(a93.q.class)) {
            throw new IllegalArgumentException(j1.class.getName().concat(" must extends FeatureServiceComponent"));
        }
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(getViewModel(), new ug0.e(this)).a(a93.q.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        a93.q qVar = (a93.q) ((ug0.g) c1VarA);
        d93.b bVarJ3 = qVar.J3();
        MultiTaskInfo multiTaskInfoM3 = bVarJ3 != null ? bVarJ3.M3(multiTaskId, i16) : null;
        if (multiTaskInfoM3 != null) {
            return multiTaskInfoM3;
        }
        dw dwVarC = com.tencent.wechat.aff.star.d.f202965b.c(multiTaskId, qVar.I3(i16));
        if (!dwVarC.f239423f[1] || !dwVarC.b().f245300r[3] || !dwVarC.b().f245300r[1]) {
            return null;
        }
        v70 v70VarB = dwVarC.b();
        if ((v70VarB.f245300r[11] ? v70VarB.f245299q : com.tencent.mm.protobuf.g.f181695b) != null) {
            return qVar.L3(0, dwVarC);
        }
        return null;
    }

    public void Fa(c93.b bVar) {
        a93.q qVar = (a93.q) ug0.g.f372751e.a(this, a93.q.class);
        qVar.getClass();
        com.tencent.wechat.aff.star.d.f202965b.b(((Number) ((oh5.n) qVar.f1795g).getValue()).intValue(), new a93.j(qVar, bVar));
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(a93.q.class);
        set.add(a93.t.class);
    }
}
