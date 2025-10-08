package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f353890d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353890d = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f353890d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p0 p0Var = this.f353890d;
        p0Var.f353954n.a(true);
        if (p0Var.C0()) {
            ((s95.o) bv4.n0.c(s95.o.class)).Ag(p0Var.f353942b);
        }
        return oh5.f0.f319900a;
    }
}
