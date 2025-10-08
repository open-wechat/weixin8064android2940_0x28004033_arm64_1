package wd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t5 f391060e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f391060e = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r5(this.f391060e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391059d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(pp2.f5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String str = this.f391060e.X().f355576a;
            this.f391059d = 1;
            obj = pp2.f5.d5((pp2.f5) mVarC, str, 0L, 1, this, 2, null);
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
