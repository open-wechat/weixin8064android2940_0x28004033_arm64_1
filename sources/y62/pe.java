package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pe extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f431478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ se f431479e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe(m82.h hVar, Continuation continuation, se seVar) {
        super(2, continuation);
        this.f431478d = hVar;
        this.f431479e = seVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pe(this.f431478d, continuation, this.f431479e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        pe peVar = (pe) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        peVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f431478d).f303333b;
        String str = this.f431479e.f431691m;
        StringBuilder sb6 = new StringBuilder("requestDelete fail! errType=");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23797e) : null);
        sb6.append(", errCode=");
        ch0.j jVar2 = aVar2.f303331a;
        sb6.append(jVar2 != null ? new Integer(jVar2.f23798f) : null);
        sb6.append(", errMsg=");
        sb6.append(jVar2 != null ? jVar2.f23799g : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
