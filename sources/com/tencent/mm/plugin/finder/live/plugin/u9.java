package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;

/* loaded from: classes.dex */
public final class u9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v9 f108504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(v9 v9Var) {
        super(0);
        this.f108504d = v9Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        v9 v9Var = this.f108504d;
        v9Var.K0(0);
        rc2.f0 f0Var = v9Var.f108658r;
        f0Var.W().g(false);
        ((com.tencent.mm.plugin.finder.live.view.wb) ((oh5.n) f0Var.V).getValue()).g(false);
        f0Var.a0();
        return oh5.f0.f319900a;
    }
}
