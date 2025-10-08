package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class x2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ q3 f122674a;

    public x2(q3 q3Var) {
        this.f122674a = q3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        String strB;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        if (fVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicUni.DrawerPresenter", "loadMoreData resp null", null);
            return new ArrayList();
        }
        if (fVar2.f66520a != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            return new ArrayList();
        }
        this.f122674a.J(((ds2) fVar).f397595g == 1);
        this.f122674a.f122599o = ((ds2) fVar2.f66523d).f397596h;
        StringBuilder sb6 = new StringBuilder("loadMoreData after lastBuffer ");
        if (this.f122674a.f122599o == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f122674a.f122599o;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", sb6.toString(), null);
        ArrayList arrayList = new ArrayList();
        q3 q3Var = this.f122674a;
        LinkedList<FinderCommentInfo> comment_info = ((ds2) fVar2.f66523d).f397592d;
        kotlin.jvm.internal.o.f(comment_info, "comment_info");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(comment_info, 10));
        for (FinderCommentInfo finderCommentInfo : comment_info) {
            dm2.c cVar = dm2.c.f214997a;
            kotlin.jvm.internal.o.d(finderCommentInfo);
            if (q3Var.f122595h == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            arrayList2.add(cVar.a(finderCommentInfo, r6.f222085f));
        }
        arrayList.addAll(arrayList2);
        return q3.c(this.f122674a, arrayList);
    }
}
