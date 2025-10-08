package h32;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk5.w f258816d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f258817e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(zk5.w wVar, com.tencent.mm.modelbase.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f258816d = wVar;
        this.f258817e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f258816d, this.f258817e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.s("Finder.EnhanceStreamFetcher", "send...", null);
        com.tencent.mm.modelbase.f it = this.f258817e;
        kotlin.jvm.internal.o.f(it, "$it");
        Object objG = this.f258816d.g(it);
        StringBuilder sb6 = new StringBuilder("done[");
        sb6.append(!(objG instanceof zk5.b0));
        sb6.append(']');
        m2.s("Finder.EnhanceStreamFetcher", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
