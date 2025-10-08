package com.tencent.mm.plugin.finder.ui.at;

import pb3.n0;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f121216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f121216d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f121216d;
        qb3.a aVarF = kVar.F();
        qb3.b bVarG = kVar.G();
        n0 n0Var = new n0();
        n0Var.f326460b = Integer.MAX_VALUE;
        return new FinderAtSomeoneLiveList(aVarF, bVarG, n0Var, kVar);
    }
}
