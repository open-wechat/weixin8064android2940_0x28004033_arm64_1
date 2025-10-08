package x73;

import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f421265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f421266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w73.a f421267f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, w73.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f421266e = kVar;
        this.f421267f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f421266e, this.f421267f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f421265d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                k kVar = this.f421266e;
                w73.a aVar2 = this.f421267f;
                Result.Companion companion = Result.INSTANCE;
                w73.c cVar = kVar.f421274d;
                this.f421265d = 1;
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
            objM311constructorimpl = Result.m311constructorimpl((w73.b) obj);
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
