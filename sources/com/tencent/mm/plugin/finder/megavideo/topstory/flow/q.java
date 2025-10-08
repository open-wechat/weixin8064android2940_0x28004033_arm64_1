package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoFlowLoader f114063d;

    /* renamed from: e */
    public final /* synthetic */ u f114064e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f114065f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MegaVideoFlowLoader megaVideoFlowLoader, u uVar, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super(1);
        this.f114063d = megaVideoFlowLoader;
        this.f114064e = uVar;
        this.f114065f = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        we2.k kVar = we2.l.f391354a;
        MegaVideoFlowLoader megaVideoFlowLoader = this.f114063d;
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) ((oh5.n) megaVideoFlowLoader.f113959d).getValue(), null, null, new p(task, this.f114064e, we2.k.d(kVar, null, megaVideoFlowLoader.getContextObj(), megaVideoFlowLoader.f113972t, 23, kVar.a(2), null, 32, null), this.f114063d, this.f114065f, null), 3, null);
        return oh5.f0.f319900a;
    }
}
