package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tn extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f431828d;

    /* renamed from: e */
    public final /* synthetic */ zn f431829e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn(m82.h hVar, Continuation continuation, zn znVar) {
        super(2, continuation);
        this.f431828d = hVar;
        this.f431829e = znVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new tn(this.f431828d, continuation, this.f431829e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        tn tnVar = (tn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tnVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f431828d).f303333b;
        String str = this.f431829e.f432357m;
        StringBuilder sb6 = new StringBuilder("[cgiGetPanelData], errcode = ");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23798f) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
