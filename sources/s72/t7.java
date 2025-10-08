package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qx0;

/* loaded from: classes2.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f353348d;

    /* renamed from: e */
    public final /* synthetic */ z7 f353349e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353350f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(m82.h hVar, Continuation continuation, z7 z7Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f353348d = hVar;
        this.f353349e = z7Var;
        this.f353350f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(this.f353348d, continuation, this.f353349e, this.f353350f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t7 t7Var = (t7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qx0 qx0Var = (qx0) ((m82.i) this.f353348d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353349e.f353525e, "[requestFeedBack] success", null);
        this.f353350f.f292782d = qx0Var;
        return oh5.f0.f319900a;
    }
}
