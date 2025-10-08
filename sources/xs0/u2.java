package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f427481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f427482e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427483f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(boolean z16, v2 v2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f427481d = z16;
        this.f427482e = v2Var;
        this.f427483f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u2(this.f427481d, this.f427482e, this.f427483f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u2 u2Var = (u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f427481d;
        v2 v2Var = this.f427482e;
        if (z16) {
            v2Var.u4(this.f427483f, false);
        } else {
            v2Var.T3().dismiss();
        }
        return oh5.f0.f319900a;
    }
}
