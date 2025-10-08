package qi2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f337419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f337419d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a it = (ge4.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("#orderAndPay onFailed type:");
        ge4.j jVar = it.f237818a;
        sb6.append(jVar);
        m2.j("Finder.FinderPaidCollectionPayUIC", sb6.toString(), null);
        kotlin.jvm.internal.h0 h0Var = this.f337419d;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new k0(false, "orderAndPay onFailed type:" + jVar, "", 0)));
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
