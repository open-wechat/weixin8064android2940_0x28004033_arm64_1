package hf2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f261123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f261123d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("Finder.FinderMemberPayUIC", "#orderAndPay consumeData onCancel", null);
        kotlin.jvm.internal.h0 h0Var = this.f261123d;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new b0(false, "orderAndPay consumeData onCancel", "")));
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
