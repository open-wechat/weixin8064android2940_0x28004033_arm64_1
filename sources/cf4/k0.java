package cf4;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n0 f23443d;

    /* renamed from: e */
    public final /* synthetic */ Continuation f23444e;

    /* renamed from: f */
    public final /* synthetic */ ge4.o f23445f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(n0 n0Var, Continuation continuation, ge4.o oVar) {
        super(1);
        this.f23443d = n0Var;
        this.f23444e = continuation;
        this.f23445f = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a it = (ge4.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        vc5.g.c("WeCoinSubscribeMemberLogic", "fail");
        if (it.f237818a != ge4.j.f237847f) {
            this.f23443d.b();
        }
        try {
            Continuation continuation = this.f23444e;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new ge4.f(ge4.g.f237830d, this.f23445f)));
        } catch (IllegalStateException e16) {
            vc5.g.a("WeCoinSubscribeMemberLogic", e16);
        }
        return oh5.f0.f319900a;
    }
}
