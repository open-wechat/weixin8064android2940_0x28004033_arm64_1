package u0;

import j1.r4;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import v0.k2;

/* loaded from: classes12.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f368603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f368604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f368605f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(k2 k2Var, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f368604e = k2Var;
        this.f368605f = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f368604e, this.f368605f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f368603d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarF = r4.f(new i(this.f368604e));
            j jVar = new j(this.f368605f);
            this.f368603d = 1;
            if (((kotlinx.coroutines.flow.b) jVarF).a(jVar, this) == aVar) {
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
