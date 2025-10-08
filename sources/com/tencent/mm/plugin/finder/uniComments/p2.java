package com.tencent.mm.plugin.finder.uniComments;

import wq4.as2;
import wq4.fs2;

/* loaded from: classes2.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q3 f122578d;

    /* renamed from: e */
    public final /* synthetic */ fm2.i f122579e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f122580f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f122581g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(q3 q3Var, fm2.i iVar, di5.a aVar, di5.a aVar2) {
        super(0);
        this.f122578d = q3Var;
        this.f122579e = iVar;
        this.f122580f = aVar;
        this.f122581g = aVar2;
    }

    @Override // di5.a
    public Object invoke() {
        q3 q3Var = this.f122578d;
        int i16 = q3Var.f122596i == 2 ? 2 : 3;
        bm2.g gVar = new bm2.g();
        em2.b bVar = q3Var.f122595h;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        long itemId = this.f122579e.getItemId();
        String app_name = bVar.f222080a;
        kotlin.jvm.internal.o.g(app_name, "app_name");
        String entity_id = bVar.f222081b;
        kotlin.jvm.internal.o.g(entity_id, "entity_id");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        as2 as2Var = new as2();
        as2Var.f395061f = app_name;
        as2Var.f395062g = entity_id;
        as2Var.f395059d = g32.i4.f235504a.a(6964);
        as2Var.f395068p = 2;
        as2Var.f395069q = i16;
        as2Var.f395064i = itemId;
        lVar.f66574a = as2Var;
        lVar.f66575b = new fs2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderunicomment";
        lVar.f66577d = 6964;
        gVar.k(lVar.a());
        ma5.g gVarJ = gVar.j();
        gVarJ.m(q3Var);
        gVarJ.s(new o2(this.f122580f, this.f122581g));
        return oh5.f0.f319900a;
    }
}
