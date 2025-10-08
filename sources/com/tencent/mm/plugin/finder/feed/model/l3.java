package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m3 f102272d;

    /* renamed from: e */
    public final /* synthetic */ Object f102273e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102274f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(m3 m3Var, Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super(1);
        this.f102272d = m3Var;
        this.f102273e = obj;
        this.f102274f = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        h32.j0 j0Var = this.f102272d.f102301d;
        k3 k3Var = new k3(this.f102274f, task);
        i3 i3Var = (i3) this.f102273e;
        h32.j0.l0(j0Var, k3Var, i3Var.f102077b, null, i3Var.f102076a, false, false, null, null, null, null, 944, null);
        return oh5.f0.f319900a;
    }
}
