package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wn1;

/* loaded from: classes.dex */
public final class s6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f22633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f22634e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f22633d = hVar;
        this.f22634e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s6(this.f22633d, continuation, this.f22634e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s6 s6Var = (s6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f22634e.f292782d = (wn1) ((m82.i) this.f22633d).f303345b;
        return oh5.f0.f319900a;
    }
}
