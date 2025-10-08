package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f348331d = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s7(this.f348331d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y8 y8Var = this.f348331d;
        if (y8Var.e4()) {
            return kotlinx.coroutines.l.e(y8Var.f348522x, new r7(y8Var, null));
        }
        y8Var.R = false;
        return Boolean.FALSE;
    }
}
