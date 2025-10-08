package bd0;

import io.flutter.embedding.engine.FlutterEngine;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterEngine f14449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(FlutterEngine flutterEngine, Continuation continuation) {
        super(2, continuation);
        this.f14449d = flutterEngine;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f14449d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x0 x0Var = (x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f14449d.beforeDestroyInAnyThread();
        return oh5.f0.f319900a;
    }
}
