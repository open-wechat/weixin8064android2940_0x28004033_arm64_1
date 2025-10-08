package cf4;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Continuation f23426d;

    /* renamed from: e */
    public final /* synthetic */ ge4.o f23427e;

    /* renamed from: f */
    public final /* synthetic */ n0 f23428f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Continuation continuation, ge4.o oVar, n0 n0Var) {
        super(1);
        this.f23426d = continuation;
        this.f23427e = oVar;
        this.f23428f = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.n it = (ge4.n) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int iOrdinal = it.f237872a.ordinal();
        ge4.o oVar = this.f23427e;
        Continuation continuation = this.f23426d;
        if (iOrdinal == 0) {
            vc5.g.c("WeCoinSubscribeMemberLogic", "fail");
            this.f23428f.b();
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new ge4.f(ge4.g.f237830d, oVar)));
        } else if (iOrdinal == 1) {
            vc5.g.c("WeCoinSubscribeMemberLogic", "cancel");
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new ge4.f(ge4.g.f237831e, oVar)));
        } else if (iOrdinal == 2) {
            vc5.g.c("WeCoinSubscribeMemberLogic", oa.b.SUCCESS);
            Result.Companion companion3 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new ge4.f(ge4.g.f237832f, oVar)));
        }
        return oh5.f0.f319900a;
    }
}
