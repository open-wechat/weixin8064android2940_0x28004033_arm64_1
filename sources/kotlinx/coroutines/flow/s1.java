package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f293041d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f293042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f293043f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f293044g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f293045h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(j jVar, h2 h2Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f293043f = jVar;
        this.f293044g = h2Var;
        this.f293045h = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s1 s1Var = new s1(this.f293043f, this.f293044g, this.f293045h, continuation);
        s1Var.f293042e = obj;
        return s1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((s2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293041d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = ((s2) this.f293042e).ordinal();
            h2 h2Var = this.f293044g;
            if (iOrdinal == 0) {
                this.f293041d = 1;
                if (this.f293043f.a(h2Var, this) == aVar) {
                    return aVar;
                }
            } else if (iOrdinal == 2) {
                kotlinx.coroutines.internal.l0 l0Var = q2.f293025a;
                Object obj2 = this.f293045h;
                if (obj2 == l0Var) {
                    h2Var.d();
                } else {
                    h2Var.e(obj2);
                }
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
