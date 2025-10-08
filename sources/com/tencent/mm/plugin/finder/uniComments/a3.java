package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class a3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fm2.i f122407a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q3 f122408b;

    public a3(fm2.i iVar, q3 q3Var) {
        this.f122407a = iVar;
        this.f122408b = q3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String strB;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicUni.DrawerPresenter", "loadMoreLevel2Comments resp null", null);
            return new oh5.l(-2, p0Var);
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0 || fVar.f66523d == null) {
            return fVar.f66521b == -4032 ? new oh5.l(-1, p0Var) : new oh5.l(0, p0Var);
        }
        StringBuilder sb6 = new StringBuilder("loadMoreLevel2Comments after lastBuffer ");
        fm2.i iVar = this.f122407a;
        if (iVar.f231789d.D0().getLastBuffer() == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g lastBuffer = iVar.f231789d.D0().getLastBuffer();
            strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", sb6.toString(), null);
        LinkedList<FinderCommentInfo> comment_info = ((ds2) fVar.f66523d).f397592d;
        kotlin.jvm.internal.o.f(comment_info, "comment_info");
        ArrayList arrayList = new ArrayList(ph5.d0.q(comment_info, 10));
        for (FinderCommentInfo finderCommentInfo : comment_info) {
            dm2.c cVar = dm2.c.f214997a;
            kotlin.jvm.internal.o.d(finderCommentInfo);
            if (this.f122408b.f122595h == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            arrayList.add(cVar.b(finderCommentInfo, r4.f222085f, iVar.getItemId()));
        }
        return new oh5.l(0, arrayList);
    }
}
