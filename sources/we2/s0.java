package we2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.km2;

/* loaded from: classes.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f391412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f391413f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(m82.h hVar, Continuation continuation, di5.p pVar) {
        super(2, continuation);
        this.f391412e = hVar;
        this.f391413f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f391412e, continuation, this.f391413f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391411d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            km2 km2Var = (km2) ((m82.i) this.f391412e).f303345b;
            di5.p pVar = this.f391413f;
            if (pVar != null) {
                this.f391411d = 1;
                if (pVar.invoke(km2Var, this) == aVar) {
                    return aVar;
                }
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
