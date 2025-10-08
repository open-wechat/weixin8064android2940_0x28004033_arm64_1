package eb5;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f220178d;

    /* renamed from: e */
    public int f220179e;

    /* renamed from: f */
    public final /* synthetic */ a1 f220180f;

    /* renamed from: g */
    public final /* synthetic */ long f220181g;

    /* renamed from: h */
    public final /* synthetic */ Map f220182h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(a1 a1Var, long j16, Map map, Continuation continuation) {
        super(2, continuation);
        this.f220180f = a1Var;
        this.f220181g = j16;
        this.f220182h = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f220180f, this.f220181g, this.f220182h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        wa5.n nVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220179e;
        a1 a1Var = this.f220180f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                long j16 = a1Var.f220155e;
                wa5.g gVar = new wa5.g(j16);
                if (!wa5.h.c(j16)) {
                    gVar = null;
                }
                if (gVar == null) {
                    return Boolean.FALSE;
                }
                long j17 = a1Var.f220156f;
                if ((wa5.h.c(j17) ? new wa5.g(j17) : null) == null) {
                    return Boolean.FALSE;
                }
                this.f220179e = 1;
                if (a1Var.g("fling", this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    nVar = (wa5.n) this.f220178d;
                    ResultKt.throwOnFailure(obj);
                    a1Var.f220151a.a(new a0(a1Var, nVar, this.f220181g));
                    a1Var.f(0);
                    return Boolean.TRUE;
                }
                ResultKt.throwOnFailure(obj);
            }
            a1Var.f(16);
            a1 a1Var2 = this.f220180f;
            long j18 = a1Var2.f220170t.f390269b;
            wa5.n nVar2 = a1Var2.F;
            a1Var2.f220151a.a(new w(a1Var2, j18, nVar2, this.f220181g));
            a1 a1Var3 = this.f220180f;
            a aVar2 = a1Var3.f220153c;
            long j19 = this.f220181g;
            Map map = this.f220182h;
            y yVar = new y(a1Var3, j19, j18);
            z zVar = z.f220376d;
            this.f220178d = nVar2;
            this.f220179e = 2;
            if (((cb5.p0) aVar2).b(j18, nVar2, j19, map, yVar, zVar, this) == aVar) {
                return aVar;
            }
            nVar = nVar2;
            a1Var.f220151a.a(new a0(a1Var, nVar, this.f220181g));
            a1Var.f(0);
            return Boolean.TRUE;
        } catch (Throwable th6) {
            a1Var.f(0);
            throw th6;
        }
    }
}
