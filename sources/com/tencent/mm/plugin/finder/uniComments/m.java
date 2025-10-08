package com.tencent.mm.plugin.finder.uniComments;

import nt0.kc;
import wq4.as2;
import wq4.fs2;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f122525f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f122526g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o0 o0Var, fm2.d dVar, di5.a aVar, di5.a aVar2) {
        super(0);
        this.f122523d = o0Var;
        this.f122524e = dVar;
        this.f122525f = aVar;
        this.f122526g = aVar2;
    }

    @Override // di5.a
    public Object invoke() {
        o0 o0Var = this.f122523d;
        int i16 = o0Var.f122553n == 2 ? 2 : 3;
        bm2.e eVar = new bm2.e();
        em2.a aVar = o0Var.f122552m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        long itemId = this.f122524e.getItemId();
        String userName = aVar.f222074b;
        kotlin.jvm.internal.o.g(userName, "userName");
        String entity_id = aVar.f222073a;
        kotlin.jvm.internal.o.g(entity_id, "entity_id");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        as2 as2Var = new as2();
        as2Var.f395062g = entity_id;
        as2Var.f395074v = userName;
        as2Var.f395068p = 2;
        as2Var.f395069q = i16;
        as2Var.f395064i = itemId;
        as2Var.f395073u = kc.c();
        lVar.f66574a = as2Var;
        lVar.f66575b = new fs2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/statuscomment";
        lVar.f66577d = 9704;
        eVar.k(lVar.a());
        ma5.g gVarJ = eVar.j();
        gVarJ.m(o0Var);
        gVarJ.s(new l(this.f122525f, this.f122526g));
        return oh5.f0.f319900a;
    }
}
