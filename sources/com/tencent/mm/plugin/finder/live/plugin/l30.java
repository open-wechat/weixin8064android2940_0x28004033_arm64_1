package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l30 implements u30 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v40 f107275a;

    public l30(v40 v40Var) {
        this.f107275a = v40Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public boolean a(qd2.t data) {
        kotlin.jvm.internal.o.g(data, "data");
        return (data instanceof qd2.m0) || (data instanceof qd2.k0);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public ul0 b(qd2.t promoteData) {
        kotlin.jvm.internal.o.g(promoteData, "promoteData");
        v40 v40Var = this.f107275a;
        View viewFindViewById = v40Var.f108627p.findViewById(R.id.muu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewInflate = com.tencent.mm.ui.ad.b(v40Var.f3734d.getContext()).inflate(R.layout.das, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new y70((ViewGroup) viewFindViewById, (ViewGroup) viewInflate, v40Var.f108629r, v40Var.f108626J, promoteData);
    }
}
