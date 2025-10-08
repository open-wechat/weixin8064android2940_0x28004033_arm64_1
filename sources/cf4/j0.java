package cf4;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f23440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge4.o f23441e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Continuation continuation, ge4.o oVar) {
        super(1);
        this.f23440d = continuation;
        this.f23441e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b it = (ge4.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        vc5.g.c("WeCoinSubscribeMemberLogic", oa.b.SUCCESS);
        try {
            Continuation continuation = this.f23440d;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new ge4.f(ge4.g.f237832f, this.f23441e)));
        } catch (IllegalStateException e16) {
            vc5.g.a("WeCoinSubscribeMemberLogic", e16);
        }
        return oh5.f0.f319900a;
    }
}
