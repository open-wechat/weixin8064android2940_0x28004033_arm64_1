package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class x implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122670a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f122671b;

    public x(fm2.d dVar, o0 o0Var) {
        this.f122670a = dVar;
        this.f122671b = o0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String strB;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "loadMoreLevel2Comments resp null", null);
            return new oh5.l(-2, p0Var);
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0 || fVar.f66523d == null) {
            return fVar.f66521b == -4032 ? new oh5.l(-1, p0Var) : new oh5.l(0, p0Var);
        }
        StringBuilder sb6 = new StringBuilder("loadMoreLevel2Comments after lastBuffer ");
        fm2.d dVar = this.f122670a;
        if (dVar.f231773d.D0().getLastBuffer() == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g lastBuffer = dVar.f231773d.D0().getLastBuffer();
            strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", sb6.toString(), null);
        LinkedList<FinderCommentInfo> comment_info = ((ds2) fVar.f66523d).f397592d;
        kotlin.jvm.internal.o.f(comment_info, "comment_info");
        ArrayList arrayList = new ArrayList(ph5.d0.q(comment_info, 10));
        for (FinderCommentInfo finderCommentInfo : comment_info) {
            dm2.b bVar = dm2.b.f214996a;
            kotlin.jvm.internal.o.d(finderCommentInfo);
            if (this.f122671b.f122552m == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            arrayList.add(bVar.b(finderCommentInfo, r4.f222078f, dVar.getItemId()));
        }
        return new oh5.l(0, arrayList);
    }
}
