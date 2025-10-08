package ht1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f264774d;

    public h(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new h((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264774d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            it1.b bVar = new it1.b("");
            this.f264774d = 1;
            obj = d.a(bVar, this);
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
