package hf2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f261122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f261122d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a it = (ge4.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("#orderAndPay consumeData onFailed errorType:");
        ge4.j jVar = it.f237818a;
        sb6.append(jVar);
        m2.j("Finder.FinderMemberPayUIC", sb6.toString(), null);
        kotlin.jvm.internal.h0 h0Var = this.f261122d;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new b0(false, "orderAndPay consumeData onFailed errorType:" + jVar, "")));
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
