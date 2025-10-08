package com.tencent.mm.plugin.finder.feed;

import java.util.LinkedList;
import wq4.q01;

/* loaded from: classes2.dex */
public final class u7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f103297a;

    public u7(e8 e8Var) {
        this.f103297a = e8Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        String strB;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        if (fVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FavListDrawerPresenter", "refreshData resp null", null);
            return new oh5.o(Boolean.FALSE, null, null);
        }
        if (fVar2.f66520a != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            return new oh5.o(Boolean.FALSE, null, null);
        }
        this.f103297a.f100771f = ((q01) fVar).f407855e;
        e8 e8Var = this.f103297a;
        q01 q01Var = (q01) fVar2.f66523d;
        e8Var.f100772g = q01Var.f407857g;
        e8Var.f100773h = q01Var.f407859i;
        e8Var.f100774i = q01Var.f407860m;
        e8Var.f100775m = q01Var.f407862o;
        StringBuilder sb6 = new StringBuilder("refreshData: lastBuffer=");
        if (this.f103297a.f100771f == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f103297a.f100771f;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        sb6.append(", totalCount=");
        sb6.append(this.f103297a.f100772g);
        sb6.append(", snsFavCount=");
        sb6.append(this.f103297a.f100773h);
        sb6.append(", commentFavCount: ");
        sb6.append(this.f103297a.f100774i);
        sb6.append(", fromMySnsFingerLikeCount: ");
        sb6.append(this.f103297a.f100775m);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", sb6.toString(), null);
        this.f103297a.f(((q01) fVar2.f66523d).f407856f == 1);
        LinkedList linkedList = new LinkedList();
        com.tencent.mm.storage.d3 d3VarH = nt0.w1.h();
        StringBuilder sb7 = new StringBuilder("contact: ");
        sb7.append(d3VarH == null);
        sb7.append(", canShowLikeEdu:false");
        this.f103297a.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", sb7.toString(), null);
        linkedList.addAll(((q01) fVar2.f66523d).f407854d);
        return new oh5.o(Boolean.TRUE, linkedList, ((q01) fVar2.f66523d).f407861n);
    }
}
