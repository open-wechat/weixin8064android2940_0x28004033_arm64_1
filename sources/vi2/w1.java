package vi2;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f382429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(p2 p2Var, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f382428d = p2Var;
        this.f382429e = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f382428d, this.f382429e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w1 w1Var = (w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f382428d.N3(this.f382429e);
        return oh5.f0.f319900a;
    }
}
