package iq1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f271993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f271994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f271995f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f271994e = lVar;
        this.f271995f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f271994e, this.f271995f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f271993d;
        l lVar = this.f271994e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            th5.l f7257e = lVar.d().getF7257e();
            b bVar = new b(lVar, this.f271995f, null);
            this.f271993d = 1;
            if (kotlinx.coroutines.l.g(f7257e, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        lVar.f272021f = null;
        return f0.f319900a;
    }
}
