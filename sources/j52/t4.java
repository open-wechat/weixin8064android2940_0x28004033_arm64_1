package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uc2.a f277233e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(m82.h hVar, Continuation continuation, uc2.a aVar) {
        super(2, continuation);
        this.f277232d = hVar;
        this.f277233e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t4(this.f277232d, continuation, this.f277233e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t4 t4Var = (t4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f277232d).f303333b;
        StringBuilder sb6 = new StringBuilder("handleFaceResult verify fail: ");
        sb6.append(aVar2);
        sb6.append(" verifyData: ");
        uc2.a aVar3 = this.f277233e;
        sb6.append(aVar3);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRemindRestric", sb6.toString(), null);
        aVar3.f372065d.invoke(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
