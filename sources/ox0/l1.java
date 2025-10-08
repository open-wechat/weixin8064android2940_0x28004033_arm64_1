package ox0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f322912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f322913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f322914f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(kotlinx.coroutines.flow.j jVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f322913e = jVar;
        this.f322914f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f322913e, this.f322914f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f322912d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k1 k1Var = new k1(this.f322914f);
            this.f322912d = 1;
            if (this.f322913e.a(k1Var, this) == aVar) {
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
