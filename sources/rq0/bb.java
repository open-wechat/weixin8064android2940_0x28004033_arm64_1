package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class bb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f347818e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(gb gbVar, Continuation continuation) {
        super(2, continuation);
        this.f347818e = gbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bb(this.f347818e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347817d;
        gb gbVar = this.f347818e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uq0.h0 h0Var = (uq0.h0) gbVar.R.j();
            if (h0Var != null) {
                this.f347817d = 1;
                if (h0Var.b(this) == aVar) {
                    return aVar;
                }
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
        if (gbVar.G3().A.getValue() == b7.f347809h) {
            y8 y8VarG3 = gbVar.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f347817d = 2;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
