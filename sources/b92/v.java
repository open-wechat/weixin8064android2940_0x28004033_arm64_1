package b92;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import wq4.dj1;

/* loaded from: classes.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13370d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f13371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dj1 f13372f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ka2.w f13373g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f13374h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(dj1 dj1Var, ka2.w wVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f13372f = dj1Var;
        this.f13373g = wVar;
        this.f13374h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f13372f, this.f13373g, this.f13374h, continuation);
        vVar.f13371e = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13370d;
        dj1 dj1Var = this.f13372f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f13371e;
            long integer = dj1Var.getInteger(3) * 1000;
            this.f13371e = x0Var2;
            this.f13370d = 1;
            if (kotlinx.coroutines.j1.b(integer, this) == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f13371e;
            ResultKt.throwOnFailure(obj);
            x0Var = x0Var3;
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        return kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new u(this.f13373g, dj1Var, this.f13374h, null), 2, null);
    }
}
