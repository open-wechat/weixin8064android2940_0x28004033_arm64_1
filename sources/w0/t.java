package w0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f388041d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f388042e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ long f388043f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f388044g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0.o f388045h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388046i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f388047m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z16, y0.o oVar, j1.u2 u2Var, d5 d5Var, Continuation continuation) {
        super(3, continuation);
        this.f388044g = z16;
        this.f388045h = oVar;
        this.f388046i = u2Var;
        this.f388047m = d5Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        long j16 = ((z1.e) obj2).f441011a;
        t tVar = new t(this.f388044g, this.f388045h, this.f388046i, this.f388047m, (Continuation) obj3);
        tVar.f388042e = (x0.f2) obj;
        tVar.f388043f = j16;
        return tVar.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f388041d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0.f2 f2Var = (x0.f2) this.f388042e;
            long j16 = this.f388043f;
            if (this.f388044g) {
                y0.o oVar = this.f388045h;
                j1.u2 u2Var = this.f388046i;
                d5 d5Var = this.f388047m;
                this.f388041d = 1;
                Object objF = kotlinx.coroutines.y0.f(new c0(f2Var, j16, oVar, u2Var, d5Var, null), this);
                if (objF != aVar) {
                    objF = f0Var;
                }
                if (objF == aVar) {
                    return aVar;
                }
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
