package wd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t5 f391037e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f391037e = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p5(this.f391037e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391036d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.a1 a1Var = (s00.a1) bv4.n0.c(s00.a1.class);
            String str = this.f391037e.X().f355576a;
            this.f391036d = 1;
            obj = ((com.tencent.mm.feature.finder.live.z5) a1Var).sa(str, 1, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
