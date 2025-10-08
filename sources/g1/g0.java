package g1;

import j1.d5;
import j1.r4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f234831d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f234832e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f234833f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0.d f234834g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(d5 d5Var, v0.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f234833f = d5Var;
        this.f234834g = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g0 g0Var = new g0(this.f234833f, this.f234834g, continuation);
        g0Var.f234832e = obj;
        return g0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234831d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f234832e;
            kotlinx.coroutines.flow.j jVarF = r4.f(new d0(this.f234833f));
            f0 f0Var = new f0(this.f234834g, x0Var);
            this.f234831d = 1;
            if (((kotlinx.coroutines.flow.b) jVarF).a(f0Var, this) == aVar) {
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
