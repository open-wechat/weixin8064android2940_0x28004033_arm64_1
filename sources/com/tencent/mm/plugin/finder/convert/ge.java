package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ge extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f97858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe f97860f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f97861g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97862h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Integer f97863i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f97864m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge(BaseFinderFeed baseFinderFeed, xe xeVar, long j16, c75.s0 s0Var, Integer num, String str, Continuation continuation) {
        super(2, continuation);
        this.f97859e = baseFinderFeed;
        this.f97860f = xeVar;
        this.f97861g = j16;
        this.f97862h = s0Var;
        this.f97863i = num;
        this.f97864m = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ge(this.f97859e, this.f97860f, this.f97861g, this.f97862h, this.f97863i, this.f97864m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ge) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f97858d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f97858d = 1;
            if (kotlinx.coroutines.j1.b(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        fe feVar = new fe(this.f97859e, this.f97860f, this.f97861g, this.f97862h, this.f97863i, this.f97864m, null);
        this.f97858d = 2;
        if (kotlinx.coroutines.l.g(f3Var, feVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
