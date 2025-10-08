package gt0;

import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f255666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f255667e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d0 d0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f255666d = d0Var;
        this.f255667e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f255666d, this.f255667e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = this.f255667e - 1;
        d0 d0Var = this.f255666d;
        int iMin = Math.min(i16, d0Var.e());
        if (iMin < 0) {
            iMin = 0;
        }
        if (iMin != d0Var.e()) {
            ((p4) d0Var.f255659b).setValue(Integer.valueOf(iMin));
        }
        return oh5.f0.f319900a;
    }
}
