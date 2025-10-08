package w0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f387829d;

    /* renamed from: e, reason: collision with root package name */
    public int f387830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f387831f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f387832g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0.o f387833h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387834i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d5 d5Var, long j16, y0.o oVar, j1.u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f387831f = d5Var;
        this.f387832g = j16;
        this.f387833h = oVar;
        this.f387834i = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f387831f, this.f387832g, this.f387833h, this.f387834i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        y0.r rVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f387830e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) ((di5.a) this.f387831f.getValue()).invoke()).booleanValue()) {
                long j16 = f0.f387877a;
                this.f387830e = 1;
                if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar = (y0.r) this.f387829d;
                ResultKt.throwOnFailure(obj);
                this.f387834i.setValue(rVar);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        y0.r rVar2 = new y0.r(this.f387832g, null);
        this.f387829d = rVar2;
        this.f387830e = 2;
        if (((y0.p) this.f387833h).a(rVar2, this) == aVar) {
            return aVar;
        }
        rVar = rVar2;
        this.f387834i.setValue(rVar);
        return oh5.f0.f319900a;
    }
}
