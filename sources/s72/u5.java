package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f353379d;

    /* renamed from: e */
    public final /* synthetic */ e6 f353380e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(m82.h hVar, Continuation continuation, e6 e6Var) {
        super(2, continuation);
        this.f353379d = hVar;
        this.f353380e = e6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u5(this.f353379d, continuation, this.f353380e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u5 u5Var = (u5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f353379d).f303333b).f303331a;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f353380e.f352912e, "[requestClickFeedBack] errCode = " + jVar.f23798f, null);
        }
        return oh5.f0.f319900a;
    }
}
