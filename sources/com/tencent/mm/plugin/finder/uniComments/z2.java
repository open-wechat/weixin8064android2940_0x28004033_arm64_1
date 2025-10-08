package com.tencent.mm.plugin.finder.uniComments;

import wq4.cs2;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f122694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(q3 q3Var) {
        super(1);
        this.f122694d = q3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("loadMoreData before lastBuffer ");
        if (this.f122694d.f122599o == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f122694d.f122599o;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", sb6.toString(), null);
        bm2.a aVar = new bm2.a();
        q3 q3Var = this.f122694d;
        em2.b bVar = q3Var.f122595h;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String app_name = bVar.f222080a;
        String entity_id = bVar.f222081b;
        com.tencent.mm.protobuf.g gVar2 = q3Var.f122599o;
        kotlin.jvm.internal.o.g(app_name, "app_name");
        kotlin.jvm.internal.o.g(entity_id, "entity_id");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        cs2 cs2Var = new cs2();
        cs2Var.f396729e = app_name;
        cs2Var.f396730f = entity_id;
        cs2Var.f396728d = g32.i4.f235504a.a(6953);
        cs2Var.f396735n = 2;
        cs2Var.f396739r = gVar2;
        lVar.f66574a = cs2Var;
        lVar.f66575b = new ds2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderunigetcomment";
        lVar.f66577d = 6953;
        aVar.k(lVar.a());
        aVar.j().i(new x2(this.f122694d)).s(new y2(this.f122694d, task)).m(this.f122694d);
        return oh5.f0.f319900a;
    }
}
