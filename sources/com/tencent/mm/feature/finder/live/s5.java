package com.tencent.mm.feature.finder.live;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f63035d;

    /* renamed from: e, reason: collision with root package name */
    public int f63036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f63037f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63038g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f63039h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(di5.l lVar, String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f63037f = lVar;
        this.f63038g = str;
        this.f63039h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f63037f, this.f63038g, this.f63039h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f63036e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.a1 a1Var = (s00.a1) bv4.n0.c(s00.a1.class);
            di5.l lVar2 = this.f63037f;
            this.f63035d = lVar2;
            this.f63036e = 1;
            obj = ((z5) a1Var).ya(this.f63038g, this.f63039h, this);
            if (obj == aVar) {
                return aVar;
            }
            lVar = lVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (di5.l) this.f63035d;
            ResultKt.throwOnFailure(obj);
        }
        lVar.invoke(obj);
        return oh5.f0.f319900a;
    }
}
