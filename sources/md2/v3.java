package md2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.iz3;

/* loaded from: classes.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f304252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb2.e f304253e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ iz3 f304254f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(tb2.e eVar, iz3 iz3Var, Continuation continuation) {
        super(2, continuation);
        this.f304253e = eVar;
        this.f304254f = iz3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v3(this.f304253e, this.f304254f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f304252d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k4 k4Var = k4.f304092a;
            this.f304252d = 1;
            obj = k4Var.K(this.f304253e, this.f304254f, this);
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
