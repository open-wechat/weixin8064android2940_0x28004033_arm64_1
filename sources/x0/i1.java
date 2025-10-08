package x0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418777d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418778e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f418779f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d5 f418780g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y1 f418781h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zk5.w f418782i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f418783m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f418784n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(d5 d5Var, d5 d5Var2, y1 y1Var, zk5.w wVar, boolean z16, kotlinx.coroutines.x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f418779f = d5Var;
        this.f418780g = d5Var2;
        this.f418781h = y1Var;
        this.f418782i = wVar;
        this.f418783m = z16;
        this.f418784n = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i1 i1Var = new i1(this.f418779f, this.f418780g, this.f418781h, this.f418782i, this.f418783m, this.f418784n, continuation);
        i1Var.f418778e = obj;
        return i1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418777d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f418778e;
            h1 h1Var = new h1(this.f418779f, this.f418780g, this.f418781h, this.f418782i, this.f418783m, this.f418784n, null);
            this.f418777d = 1;
            if (((l2.q0) a0Var).v(h1Var, this) == aVar) {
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
