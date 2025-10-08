package com.tencent.mm.plugin.finder.activity.poi.uic;

import java.util.Map;

/* loaded from: classes2.dex */
public final class z0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f96313a;

    public z0(b1 b1Var) {
        this.f96313a = b1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        q22.e eVar = q22.e.f332550a;
        b1 b1Var = this.f96313a;
        return eVar.a(b1Var.getActivity(), b1Var.getActivity().getIntent());
    }
}
