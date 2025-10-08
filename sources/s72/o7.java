package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f353196d;

    /* renamed from: e */
    public final /* synthetic */ z7 f353197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(m82.h hVar, Continuation continuation, z7 z7Var) {
        super(2, continuation);
        this.f353196d = hVar;
        this.f353197e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o7(this.f353196d, continuation, this.f353197e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o7 o7Var = (o7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f353196d).f303333b).f303331a;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f353197e.f353525e, "[requestClickFeedBack] errCode = " + jVar.f23798f, null);
        }
        return oh5.f0.f319900a;
    }
}
