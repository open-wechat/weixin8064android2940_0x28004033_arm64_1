package com.tencent.mm.plugin.finder.uniComments;

import wq4.cs2;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(o0 o0Var) {
        super(1);
        this.f122663d = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("loadMoreData before lastBuffer ");
        if (this.f122663d.f122557r == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f122663d.f122557r;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", sb6.toString(), null);
        bm2.c cVar = new bm2.c();
        o0 o0Var = this.f122663d;
        em2.a aVar = o0Var.f122552m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String userName = aVar.f222074b;
        String entity_id = aVar.f222073a;
        com.tencent.mm.protobuf.g gVar2 = o0Var.f122557r;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(entity_id, "entity_id");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        cs2 cs2Var = new cs2();
        cs2Var.f396730f = entity_id;
        cs2Var.f396735n = 2;
        cs2Var.f396739r = gVar2;
        cs2Var.f396738q = userName;
        lVar.f66574a = cs2Var;
        lVar.f66575b = new ds2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/statusgetcommentlist";
        lVar.f66577d = 7865;
        cVar.k(lVar.a());
        cVar.j().i(new u(this.f122663d)).s(new v(this.f122663d, task)).m(this.f122663d);
        return oh5.f0.f319900a;
    }
}
