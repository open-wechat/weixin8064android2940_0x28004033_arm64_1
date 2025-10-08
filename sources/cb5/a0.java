package cb5;

import eb5.a1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;

/* loaded from: classes14.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f21856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f21857e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f21858f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bb5.g f21859g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f21860h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f21861i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f21862m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(f0 f0Var, long j16, bb5.g gVar, int i16, float f16, long j17, Continuation continuation) {
        super(2, continuation);
        this.f21857e = f0Var;
        this.f21858f = j16;
        this.f21859g = gVar;
        this.f21860h = i16;
        this.f21861i = f16;
        this.f21862m = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f21857e, this.f21858f, this.f21859g, this.f21860h, this.f21861i, this.f21862m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        boolean z17;
        f0 f0Var;
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f21856d;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        float f16 = this.f21861i;
        int i18 = this.f21860h;
        f0 f0Var3 = this.f21857e;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = f0Var3.f21909g;
            long j17 = this.f21858f;
            f0Var3.f21909g = wa5.l.e(j16, wa5.m.a(Math.abs(wa5.l.b(j17)), Math.abs(wa5.l.c(j17))));
            boolean z18 = f0Var3.f21904b;
            wa5.l lVar = f0Var3.f21906d;
            bb5.g gVar = this.f21859g;
            boolean zB = gVar.b(4);
            boolean zB2 = gVar.b(2);
            boolean zB3 = gVar.b(1);
            gVar.f14107a.d(new z(z18, this.f21860h, lVar, zB, zB2, zB3));
            if (z18) {
                return f0Var2;
            }
            a1 a1Var = gVar.f14109c;
            if (zB && i18 == 1 && lVar != null) {
                f0Var3.f21907e = true;
                float fC = (wa5.l.c(j17) / ((db5.t) ((db5.y) ((g3) gVar.f14126t).getValue()).f209893a).f209885b) + 1.0f;
                a1Var.f(8);
                bb5.g gVar2 = this.f21859g;
                long j18 = lVar.f390253a;
                long j19 = wa5.l.f390250b;
                this.f21856d = 1;
                z16 = true;
                f0Var = f0Var3;
                if (gVar2.c(j18, j19, fC, 0.0f, this) == aVar) {
                    return aVar;
                }
                i16 = 2;
                z17 = false;
            } else {
                z16 = true;
                f0Var3.f21907e = false;
                if (zB2 || zB3) {
                    long j26 = zB3 ? j17 : wa5.l.f390250b;
                    float f17 = zB2 ? f16 : 1.0f;
                    a1Var.f(8);
                    bb5.g gVar3 = this.f21859g;
                    long j27 = this.f21862m;
                    this.f21856d = 2;
                    z17 = false;
                    f0Var = f0Var3;
                    if (gVar3.c(j27, j26, f17, 0.0f, this) == aVar) {
                        return aVar;
                    }
                } else {
                    z17 = false;
                    f0Var = f0Var3;
                }
                i16 = 2;
            }
        } else if (i17 == 1) {
            ResultKt.throwOnFailure(obj);
            z16 = true;
            f0Var = f0Var3;
            i16 = 2;
            z17 = false;
        } else {
            if (i17 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            z16 = true;
            f0Var = f0Var3;
            z17 = false;
            i16 = 2;
        }
        if (i18 == i16) {
            if (f16 != 1.0f) {
                z16 = z17;
            }
            if (!z16) {
                f0Var.f21908f = new wa5.l(this.f21862m);
            }
        }
        return f0Var2;
    }
}
