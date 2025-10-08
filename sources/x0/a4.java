package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418638d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418639e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f418640f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f418641g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f418642h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f418643i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f418644m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f418645n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(h2 h2Var, di5.q qVar, kotlinx.coroutines.x0 x0Var, di5.l lVar, di5.l lVar2, di5.l lVar3, Continuation continuation) {
        super(2, continuation);
        this.f418640f = h2Var;
        this.f418641g = qVar;
        this.f418642h = x0Var;
        this.f418643i = lVar;
        this.f418644m = lVar2;
        this.f418645n = lVar3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a4 a4Var = new a4(this.f418640f, this.f418641g, this.f418642h, this.f418643i, this.f418644m, this.f418645n, continuation);
        a4Var.f418639e = obj;
        return a4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a4) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418638d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f418639e;
            z3 z3Var = new z3(this.f418640f, this.f418641g, this.f418642h, this.f418643i, this.f418644m, this.f418645n, null);
            this.f418638d = 1;
            if (((l2.q0) a0Var).v(z3Var, this) == aVar) {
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
