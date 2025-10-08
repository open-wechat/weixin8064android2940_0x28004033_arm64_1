package cf4;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f23447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge4.o f23448e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Continuation continuation, ge4.o oVar) {
        super(0);
        this.f23447d = continuation;
        this.f23448e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        vc5.g.c("WeCoinSubscribeMemberLogic", "cancel");
        try {
            Continuation continuation = this.f23447d;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new ge4.f(ge4.g.f237831e, this.f23448e)));
        } catch (IllegalStateException e16) {
            vc5.g.a("WeCoinSubscribeMemberLogic", e16);
        }
        return oh5.f0.f319900a;
    }
}
