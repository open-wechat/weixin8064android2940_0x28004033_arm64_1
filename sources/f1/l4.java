package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l4 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f225169d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f225170e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ long f225171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f225172g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225173h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y0.o f225174i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(kotlinx.coroutines.x0 x0Var, j1.u2 u2Var, y0.o oVar, Continuation continuation) {
        super(3, continuation);
        this.f225172g = x0Var;
        this.f225173h = u2Var;
        this.f225174i = oVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        long j16 = ((z1.e) obj2).f441011a;
        y0.o oVar = this.f225174i;
        l4 l4Var = new l4(this.f225172g, this.f225173h, oVar, (Continuation) obj3);
        l4Var.f225170e = (x0.f2) obj;
        l4Var.f225171f = j16;
        return l4Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225169d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0.f2 f2Var = (x0.f2) this.f225170e;
            kotlinx.coroutines.l.d(this.f225172g, null, null, new j4(this.f225173h, this.f225171f, this.f225174i, null), 3, null);
            this.f225169d = 1;
            obj = ((x0.h2) f2Var).b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        kotlinx.coroutines.l.d(this.f225172g, null, null, new k4(this.f225173h, zBooleanValue, this.f225174i, null), 3, null);
        return oh5.f0.f319900a;
    }
}
