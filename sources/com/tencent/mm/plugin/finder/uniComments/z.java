package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f122690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f122691f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(fm2.d dVar, o0 o0Var, boolean z16) {
        super(1);
        this.f122689d = dVar;
        this.f122690e = o0Var;
        this.f122691f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("loadMoreLevel2Comments before lastBuffer ");
        fm2.d dVar = this.f122689d;
        if (dVar.f231773d.D0().getLastBuffer() == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g lastBuffer = dVar.f231773d.D0().getLastBuffer();
            strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", sb6.toString(), null);
        o0 o0Var = this.f122690e;
        em2.a aVar = o0Var.f122552m;
        if (aVar != null) {
            new bm2.d(aVar.f222074b, aVar.f222073a, dVar.getItemId(), this.f122689d, this.f122691f).j().i(new x(dVar, o0Var)).s(new y(o0Var, dVar, this.f122691f, task)).m(o0Var);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }
}
