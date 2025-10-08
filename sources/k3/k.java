package k3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f285886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f285887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f285888f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f285887e = oVar;
        this.f285888f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f285887e, this.f285888f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f285886d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k2.e eVar = this.f285887e.f285893d;
            this.f285886d = 1;
            if (eVar.c(this.f285888f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
