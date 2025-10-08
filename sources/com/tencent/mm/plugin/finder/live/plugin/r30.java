package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes3.dex */
public final class r30 implements u30 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v40 f108053a;

    public r30(v40 v40Var) {
        this.f108053a = v40Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public boolean a(qd2.t data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data instanceof qd2.w;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public ul0 b(qd2.t promoteData) {
        kotlin.jvm.internal.o.g(promoteData, "promoteData");
        v40 v40Var = this.f108053a;
        Context context = v40Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        tb2.e eVarS0 = v40Var.S0();
        v40 v40Var2 = this.f108053a;
        return new b6(context, eVarS0, v40Var2.f108629r, v40Var2, v40Var2.f108626J, promoteData);
    }
}
