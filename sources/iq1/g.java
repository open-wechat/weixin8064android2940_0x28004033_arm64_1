package iq1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f272003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f272004e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f272004e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f272004e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272003d;
        l lVar = this.f272004e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f272003d = 1;
            obj = lVar.i(false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        lVar.e().a(true);
        lVar.e().c(obj, System.currentTimeMillis());
        ((jq1.f) lVar.e()).f282110d = null;
        lVar.g(obj);
        return obj;
    }
}
