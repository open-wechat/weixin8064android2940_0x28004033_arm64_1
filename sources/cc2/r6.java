package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f22606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22607e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(m82.h hVar, Continuation continuation, p8 p8Var) {
        super(2, continuation);
        this.f22606d = hVar;
        this.f22607e = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r6(this.f22606d, continuation, this.f22607e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r6 r6Var = (r6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f22606d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f22607e.f22515a, "result qrcode error: " + aVar2, null);
        return oh5.f0.f319900a;
    }
}
