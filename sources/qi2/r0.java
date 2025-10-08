package qi2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f337421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f337421d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("Finder.FinderPaidCollectionPayUIC", "#orderAndPay onCancel", null);
        kotlin.jvm.internal.h0 h0Var = this.f337421d;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new k0(false, "orderAndPay onCancel", "", 0)));
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
