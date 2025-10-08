package com.tencent.mm.plugin.finder.feed.ui;

import wq4.wk5;

/* loaded from: classes7.dex */
public final class r8 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveBizSearchUI f104686a;

    /* renamed from: b */
    public final /* synthetic */ di5.q f104687b;

    public r8(FinderLiveBizSearchUI finderLiveBizSearchUI, di5.q qVar) {
        this.f104686a = finderLiveBizSearchUI;
        this.f104687b = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        i62.j0 j0Var = i62.k0.f267332v;
        kotlin.jvm.internal.o.d(fVar);
        wk5 wk5Var = (wk5) j0Var.a(fVar, new wk5());
        if (wk5Var != null) {
            if ((fVar.f66520a == 0) && fVar.f66521b == 0) {
                int integer = wk5Var.getInteger(2);
                FinderLiveBizSearchUI finderLiveBizSearchUI = this.f104686a;
                finderLiveBizSearchUI.f103555z = integer;
                finderLiveBizSearchUI.A = wk5Var.getString(3);
            } else {
                int i16 = FinderLiveBizListUI.f103538z;
                com.tencent.mm.sdk.platformtools.m2.e("finder_live_biz_list", "SearchScreenCastReq Request Fail! errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
            }
            ah0.v.V(new q8(this.f104687b, fVar, wk5Var));
        }
        return oh5.f0.f319900a;
    }
}
