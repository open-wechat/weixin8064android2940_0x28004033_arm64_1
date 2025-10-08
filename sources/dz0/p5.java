package dz0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f217323d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b it = (ge4.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "#orderAndPay consumeData onSuccess", null);
        kotlin.jvm.internal.h0 h0Var = this.f217323d;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, "")));
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
