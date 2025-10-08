package com.tencent.mm.plugin.finder.profile.uic;

import wq4.sv1;

/* loaded from: classes2.dex */
public final class ha extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116861d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(lb lbVar) {
        super(0);
        this.f116861d = lbVar;
    }

    @Override // di5.a
    public Object invoke() {
        lb lbVar = this.f116861d;
        com.tencent.mm.plugin.finder.profile.widget.b4 b4Var = lbVar.f117077v1;
        if (b4Var == null) {
            kotlin.jvm.internal.o.o("moreLiveListWidget");
            throw null;
        }
        rj.l lVar = n2.f117144s;
        j2 j2Var = (j2) lVar.get(lbVar.getUsername());
        sv1 sv1Var = j2Var != null ? j2Var.f116969l : null;
        j2 j2Var2 = (j2) lVar.get(lbVar.getUsername());
        pp2.za.a(b4Var, sv1Var, null, false, lbVar.C1, 0, 0, j2Var2 != null ? j2Var2.C : null, 54, null);
        return oh5.f0.f319900a;
    }
}
