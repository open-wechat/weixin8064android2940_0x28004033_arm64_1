package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;
import wq4.bg1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class pg0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rg0 f107849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bg1 f107850e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg0(rg0 rg0Var, bg1 bg1Var) {
        super(0);
        this.f107849d = rg0Var;
        this.f107850e = bg1Var;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        LinkedList list = this.f107850e.getList(1);
        su1 su1Var = list != null ? (su1) ph5.n0.X(list) : null;
        rg0 rg0Var = this.f107849d;
        rg0Var.f108105v = su1Var;
        rg0Var.u1(su1Var != null && qb2.q.b(su1Var));
        su1 su1Var2 = rg0Var.f108105v;
        if (su1Var2 != null && qb2.q.f(su1Var2)) {
            vj.k9 k9Var = (vj.k9) bv4.n0.c(vj.k9.class);
            su1 su1Var3 = rg0Var.f108105v;
            String string = su1Var3 != null ? su1Var3.getString(9) : null;
            if (string == null) {
                string = "";
            }
            ((pa0.m4) k9Var).aa(string, true, false, new og0(rg0Var));
        } else {
            oc2.k kVar = rg0Var.f108106w;
            if (kVar != null) {
                kVar.f317855h = rg0Var.f108105v;
                kVar.x();
            }
        }
        return oh5.f0.f319900a;
    }
}
