package ho2;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f263775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h0 h0Var) {
        super(0);
        this.f263775d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f263775d;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        }
        h0Var.f292782d = null;
        return f0.f319900a;
    }
}
