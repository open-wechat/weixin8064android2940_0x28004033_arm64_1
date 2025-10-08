package qo1;

import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f338363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f338364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ po1.a f338365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, po1.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f338364e = kVar;
        this.f338365f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f338364e, this.f338365f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f338363d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                k kVar = this.f338364e;
                po1.a aVar2 = this.f338365f;
                Result.Companion companion = Result.INSTANCE;
                po1.c cVar = kVar.f338372d;
                this.f338363d = 1;
                obj = cVar.c(aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM311constructorimpl = Result.m311constructorimpl((po1.b) obj);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            return null;
        }
        return objM311constructorimpl;
    }
}
