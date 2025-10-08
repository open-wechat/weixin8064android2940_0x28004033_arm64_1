package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ek0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f106536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f106537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek0(mk0 mk0Var, Continuation continuation) {
        super(2, continuation);
        this.f106537e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ek0(this.f106537e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ek0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106536d;
        mk0 mk0Var = this.f106537e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (md2.k4.f304092a.A1() && !mk0Var.w1() && !((zd2.v0) mk0Var.P0(zd2.v0.class)).W4()) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "anchor checkWishEnable", null);
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
                dk0 dk0Var = new dk0(mk0Var, null);
                this.f106536d = 1;
                if (kotlinx.coroutines.l.g(o0Var, dk0Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "anchor checkWishEnable finish", null);
        mk0Var.getClass();
        ld2.u.n(mk0Var, kotlinx.coroutines.p1.f293216c, null, new ck0(mk0Var, null), 2, null);
        return oh5.f0.f319900a;
    }
}
