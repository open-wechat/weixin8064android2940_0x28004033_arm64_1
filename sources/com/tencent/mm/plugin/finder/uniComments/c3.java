package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes2.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fm2.i f122438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f122439e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f122440f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(fm2.i iVar, q3 q3Var, boolean z16) {
        super(1);
        this.f122438d = iVar;
        this.f122439e = q3Var;
        this.f122440f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("loadMoreLevel2Comments before lastBuffer ");
        fm2.i iVar = this.f122438d;
        if (iVar.f231789d.D0().getLastBuffer() == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g lastBuffer = iVar.f231789d.D0().getLastBuffer();
            strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", sb6.toString(), null);
        q3 q3Var = this.f122439e;
        em2.b bVar = q3Var.f122595h;
        if (bVar != null) {
            new bm2.b(bVar.f222084e, bVar.f222081b, iVar.getItemId(), this.f122438d, this.f122440f).j().i(new a3(iVar, q3Var)).s(new b3(q3Var, iVar, this.f122440f, task)).m(q3Var);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }
}
