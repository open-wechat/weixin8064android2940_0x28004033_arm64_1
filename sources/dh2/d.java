package dh2;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import zg2.o;

/* loaded from: classes9.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f211502d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f211503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f211504f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih2.a f211505g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f211506h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f211507i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f211508m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f211509n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i16, ih2.a aVar, String str, int i17, int i18, int i19, Continuation continuation) {
        super(2, continuation);
        this.f211504f = i16;
        this.f211505g = aVar;
        this.f211506h = str;
        this.f211507i = i17;
        this.f211508m = i18;
        this.f211509n = i19;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f211504f, this.f211505g, this.f211506h, this.f211507i, this.f211508m, this.f211509n, continuation);
        dVar.f211503e = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f211502d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f211503e;
            c cVar = new c(this.f211504f, this.f211505g, this.f211506h, this.f211507i, this.f211508m, this.f211509n);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            o oVar = new o(cVar, (q2) f7257e.get(p2.f293217d), null);
            this.f211502d = 1;
            if (iq1.l.h(oVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
