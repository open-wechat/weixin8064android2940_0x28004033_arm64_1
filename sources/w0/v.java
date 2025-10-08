package w0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import x0.d4;

/* loaded from: classes12.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f388065d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f388066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f388067f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0.o f388068g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388069h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d5 f388070i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f388071m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(boolean z16, y0.o oVar, j1.u2 u2Var, d5 d5Var, d5 d5Var2, Continuation continuation) {
        super(2, continuation);
        this.f388067f = z16;
        this.f388068g = oVar;
        this.f388069h = u2Var;
        this.f388070i = d5Var;
        this.f388071m = d5Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f388067f, this.f388068g, this.f388069h, this.f388070i, this.f388071m, continuation);
        vVar.f388066e = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f388065d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f388066e;
            t tVar = new t(this.f388067f, this.f388068g, this.f388069h, this.f388070i, null);
            u uVar = new u(this.f388067f, this.f388071m);
            this.f388065d = 1;
            if (d4.c(a0Var, tVar, uVar, this) == aVar) {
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
