package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f105361d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f105362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b7 f105363f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f105364g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ tn2.n f105365h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(b7 b7Var, long j16, tn2.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f105363f = b7Var;
        this.f105364g = j16;
        this.f105365h = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z6 z6Var = new z6(this.f105363f, this.f105364g, this.f105365h, continuation);
        z6Var.f105362e = obj;
        return z6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f105361d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f105362e;
            int iE = this.f105363f.f100476g.e(this.f105364g);
            if (!kotlinx.coroutines.y0.h(x0Var)) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.DrawerPresenter", "onJumpToLastViewed scope canceled", null);
                return f0Var;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            y6 y6Var = new y6(iE, this.f105363f, this.f105364g, this.f105365h, null);
            this.f105361d = 1;
            if (kotlinx.coroutines.l.g(f3Var, y6Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
