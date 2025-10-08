package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qx0;

/* loaded from: classes2.dex */
public final class z5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f353521d;

    /* renamed from: e */
    public final /* synthetic */ e6 f353522e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353523f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(m82.h hVar, Continuation continuation, e6 e6Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f353521d = hVar;
        this.f353522e = e6Var;
        this.f353523f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z5(this.f353521d, continuation, this.f353522e, this.f353523f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z5 z5Var = (z5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qx0 qx0Var = (qx0) ((m82.i) this.f353521d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353522e.f352912e, "[requestFeedBack] success", null);
        this.f353523f.f292782d = qx0Var;
        return oh5.f0.f319900a;
    }
}
