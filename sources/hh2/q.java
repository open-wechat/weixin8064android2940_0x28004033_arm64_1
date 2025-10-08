package hh2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f261662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f261662e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f261662e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261661d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f261661d = 1;
            if (j1.b(50L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f261662e.c("loadDataWithCgi");
        return f0.f319900a;
    }
}
