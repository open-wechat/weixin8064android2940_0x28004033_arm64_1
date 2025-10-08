package hf2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import rg0.j1;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f261125d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f261125d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.n result = (ge4.n) obj;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("#orderAndPay consumeData complete");
        ge4.p pVar = result.f237872a;
        sb6.append(pVar);
        m2.j("Finder.FinderMemberPayUIC", sb6.toString(), null);
        j1.u().d().x(y2.USERINFO_FINDER_MEMBER_PAY_BOOLEAN_SYNC, Boolean.TRUE);
        kotlin.jvm.internal.h0 h0Var = this.f261125d;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new b0(pVar == ge4.p.f237876f, "", "")));
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
