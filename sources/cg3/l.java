package cg3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f23681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f23682e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f23683f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f23684g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(kotlinx.coroutines.flow.j jVar, kotlinx.coroutines.flow.j jVar2, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f23682e = jVar;
        this.f23683f = jVar2;
        this.f23684g = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f23682e, this.f23683f, this.f23684g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23681d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e2 e2Var = new e2(this.f23682e, this.f23683f, new i(null));
            k kVar = new k(this.f23684g);
            this.f23681d = 1;
            if (e2Var.a(kVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
