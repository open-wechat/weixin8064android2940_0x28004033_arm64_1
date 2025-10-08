package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes3.dex */
public final class h30 implements u30 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v40 f106810a;

    public h30(v40 v40Var) {
        this.f106810a = v40Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public boolean a(qd2.t data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data instanceof qd2.b0;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public ul0 b(qd2.t promoteData) {
        kotlin.jvm.internal.o.g(promoteData, "promoteData");
        v40 v40Var = this.f106810a;
        Context context = v40Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new g20(context, v40Var.S0(), v40Var.f108629r, v40Var.f108626J, promoteData);
    }
}
