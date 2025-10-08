package com.tencent.mm.plugin.finder.feed.ui;

import wq4.ec3;

/* loaded from: classes7.dex */
public final class d8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBizListUI f104176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.q f104177b;

    public d8(FinderLiveBizListUI finderLiveBizListUI, di5.q qVar) {
        this.f104176a = finderLiveBizListUI;
        this.f104177b = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        i62.j0 j0Var = i62.k0.f267332v;
        kotlin.jvm.internal.o.d(fVar);
        ec3 ec3Var = (ec3) j0Var.a(fVar, new ec3());
        if (ec3Var != null) {
            if ((fVar.f66520a == 0) && fVar.f66521b == 0) {
                int integer = ec3Var.getInteger(2);
                FinderLiveBizListUI finderLiveBizListUI = this.f104176a;
                finderLiveBizListUI.f103544x = integer;
                finderLiveBizListUI.f103545y = ec3Var.getString(3);
            } else {
                int i16 = FinderLiveBizListUI.f103538z;
                com.tencent.mm.sdk.platformtools.m2.e("finder_live_biz_list", "GetProfileScreenCastReq Request Fail! errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
            }
            ah0.v.V(new c8(this.f104177b, fVar, ec3Var));
        }
        return oh5.f0.f319900a;
    }
}
