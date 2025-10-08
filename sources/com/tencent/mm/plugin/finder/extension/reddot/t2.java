package com.tencent.mm.plugin.finder.extension.reddot;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f100131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f100132e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f100133f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v2 f100134g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(StringBuilder sb6, kotlin.jvm.internal.c0 c0Var, v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f100132e = sb6;
        this.f100133f = c0Var;
        this.f100134g = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f100132e, this.f100133f, this.f100134g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f100131d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            s2 s2Var = new s2(this.f100132e, this.f100133f, this.f100134g, null);
            this.f100131d = 1;
            if (kotlinx.coroutines.l.g(f3Var, s2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
