package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bs0;

/* loaded from: classes2.dex */
public final class p7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f353227d;

    /* renamed from: e */
    public final /* synthetic */ z7 f353228e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353229f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(m82.h hVar, Continuation continuation, z7 z7Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f353227d = hVar;
        this.f353228e = z7Var;
        this.f353229f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7(this.f353227d, continuation, this.f353228e, this.f353229f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p7 p7Var = (p7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bs0 bs0Var = (bs0) ((m82.i) this.f353227d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353228e.f353525e, "[requestClickFeedBack] success", null);
        this.f353229f.f292782d = bs0Var;
        return oh5.f0.f319900a;
    }
}
