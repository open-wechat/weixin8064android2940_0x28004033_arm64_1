package wd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f390922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p4 f390923e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(p4 p4Var, Continuation continuation) {
        super(2, continuation);
        this.f390923e = p4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j4(this.f390923e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390922d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kd2.g0 g0Var = this.f390923e.f391033r;
            this.f390922d = 1;
            obj = g0Var.d(this);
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
