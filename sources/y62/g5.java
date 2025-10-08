package y62;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430704d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f430704d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Continuation continuation = (Continuation) this.f430704d.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(0));
        }
        return oh5.f0.f319900a;
    }
}
