package x0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418813d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418814e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f418815f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d5 f418816g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d5 f418817h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y1 f418818i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ zk5.w f418819m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f418820n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(boolean z16, d5 d5Var, d5 d5Var2, y1 y1Var, zk5.w wVar, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f418815f = z16;
        this.f418816g = d5Var;
        this.f418817h = d5Var2;
        this.f418818i = y1Var;
        this.f418819m = wVar;
        this.f418820n = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k1 k1Var = new k1(this.f418815f, this.f418816g, this.f418817h, this.f418818i, this.f418819m, this.f418820n, continuation);
        k1Var.f418814e = obj;
        return k1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418813d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f418814e;
            if (!this.f418815f) {
                return f0Var;
            }
            j1 j1Var = new j1(a0Var, this.f418816g, this.f418817h, this.f418818i, this.f418819m, this.f418820n, null);
            this.f418813d = 1;
            if (kotlinx.coroutines.y0.f(j1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
