package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f353320d;

    /* renamed from: e */
    public final /* synthetic */ z7 f353321e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(m82.h hVar, Continuation continuation, z7 z7Var) {
        super(2, continuation);
        this.f353320d = hVar;
        this.f353321e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s7(this.f353320d, continuation, this.f353321e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s7 s7Var = (s7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f353320d).f303333b).f303331a;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f353321e.f353525e, "[requestFeedBack] errCode = " + jVar.f23798f, null);
        }
        return oh5.f0.f319900a;
    }
}
