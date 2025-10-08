package s74;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m2;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f353603e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f353604f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m2 m2Var, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f353603e = m2Var;
        this.f353604f = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f353603e, this.f353604f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353602d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2 m2Var = this.f353603e;
            if (m2Var == null) {
                return oh5.f0.f319900a;
            }
            h hVar = new h(this.f353604f);
            this.f353602d = 1;
            if (m2Var.a(hVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
