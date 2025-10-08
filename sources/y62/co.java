package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ko1;
import wq4.se1;

/* loaded from: classes.dex */
public final class co extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ to f430391e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co(m82.h hVar, Continuation continuation, to toVar) {
        super(2, continuation);
        this.f430390d = hVar;
        this.f430391e = toVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new co(this.f430390d, continuation, this.f430391e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        co coVar = (co) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        coVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        se1 se1Var = (se1) ((m82.i) this.f430390d).f303345b;
        to toVar = this.f430391e;
        com.tencent.mm.sdk.platformtools.m2.j(toVar.f431830m, "followAttend success", null);
        if (toVar.S3((ko1) se1Var.getCustom(2))) {
            to toVar2 = this.f430391e;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.p(toVar2, kotlinx.coroutines.internal.b0.f293133a, null, new ao(toVar2, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
