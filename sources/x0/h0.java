package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418746d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418747e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f418748f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f418749g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f418750h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f418751i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(di5.l lVar, di5.p pVar, di5.a aVar, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f418748f = lVar;
        this.f418749g = pVar;
        this.f418750h = aVar;
        this.f418751i = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h0 h0Var = new h0(this.f418748f, this.f418749g, this.f418750h, this.f418751i, continuation);
        h0Var.f418747e = obj;
        return h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418746d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f418747e;
            g0 g0Var = new g0(this.f418748f, this.f418749g, this.f418750h, this.f418751i, null);
            this.f418746d = 1;
            if (((l2.q0) a0Var).v(g0Var, this) == aVar) {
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
