package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f347895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f347895d = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f347895d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e2 e2Var = (e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c5 c5Var = this.f347895d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = c5Var.Z;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        c5Var.Z = null;
        return oh5.f0.f319900a;
    }
}
