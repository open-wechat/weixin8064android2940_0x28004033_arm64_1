package com.tencent.mm.plugin.finder.feed;

import java.util.LinkedList;
import wq4.q01;

/* loaded from: classes2.dex */
public final class p7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f102859a;

    public p7(e8 e8Var) {
        this.f102859a = e8Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        String strB;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        if (fVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FavListDrawerPresenter", "loadMoreData resp null", null);
            return new LinkedList();
        }
        if (fVar2.f66520a != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            return new LinkedList();
        }
        this.f102859a.f(((q01) fVar).f407856f == 1);
        this.f102859a.f100771f = ((q01) fVar2.f66523d).f407855e;
        StringBuilder sb6 = new StringBuilder("loadMoreData after lastBuffer ");
        if (this.f102859a.f100771f == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f102859a.f100771f;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", sb6.toString(), null);
        return ((q01) fVar2.f66523d).f407854d;
    }
}
