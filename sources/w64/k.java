package w64;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ g f389426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(g gVar, Continuation continuation) {
        super(2, continuation);
        this.f389426d = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f389426d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        g gVar = this.f389426d;
        gVar.stop();
        m2.j("MicroMsg.TPFlexiblePlayerManager", "stop cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        gVar.reset();
        m2.j("MicroMsg.TPFlexiblePlayerManager", "reset cost:" + (System.currentTimeMillis() - jCurrentTimeMillis2), null);
        return f0.f319900a;
    }
}
