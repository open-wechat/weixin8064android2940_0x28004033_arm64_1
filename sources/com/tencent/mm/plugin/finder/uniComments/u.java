package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class u implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ o0 f122642a;

    public u(o0 o0Var) {
        this.f122642a = o0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        String strB;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        if (fVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "loadMoreData resp null", null);
            return new ArrayList();
        }
        if (fVar2.f66520a != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "loadMoreData: it.errType:" + fVar2.f66520a + "t.errCode :" + fVar2.f66521b + ' ', null);
            return new ArrayList();
        }
        this.f122642a.l(((ds2) fVar).f397595g == 1);
        this.f122642a.f122557r = ((ds2) fVar2.f66523d).f397596h;
        StringBuilder sb6 = new StringBuilder("loadMoreData after lastBuffer ");
        if (this.f122642a.f122557r == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f122642a.f122557r;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", sb6.toString(), null);
        ArrayList arrayList = new ArrayList();
        o0 o0Var = this.f122642a;
        LinkedList<FinderCommentInfo> comment_info = ((ds2) fVar2.f66523d).f397592d;
        kotlin.jvm.internal.o.f(comment_info, "comment_info");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(comment_info, 10));
        for (FinderCommentInfo finderCommentInfo : comment_info) {
            dm2.b bVar = dm2.b.f214996a;
            kotlin.jvm.internal.o.d(finderCommentInfo);
            if (o0Var.f122552m == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            arrayList2.add(bVar.a(finderCommentInfo, r6.f222078f));
        }
        arrayList.addAll(arrayList2);
        return o0.a(this.f122642a, arrayList);
    }
}
