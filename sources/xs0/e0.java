package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f427347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f427347d = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f427347d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b2 b2Var = this.f427347d;
        ((com.tencent.mm.mj_template.sns.compose.widget.c1) b2Var.f427308t.getValue()).f65771d = b2.B3(b2Var);
        return oh5.f0.f319900a;
    }
}
