package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class se0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f108257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ef0 f108258e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se0(com.tencent.mm.modelbase.f fVar, ef0 ef0Var) {
        super(0);
        this.f108257d = fVar;
        this.f108258e = ef0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.f fVar = this.f108257d;
        String str = fVar.f66522c;
        boolean z16 = str == null || str.length() == 0;
        ef0 ef0Var = this.f108258e;
        tw4.u7.g(ef0Var.f3734d.getContext(), !z16 ? fVar.f66522c : ef0Var.f3734d.getContext().getString(R.string.f47434de5));
        return oh5.f0.f319900a;
    }
}
