package hu0;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o extends vh5.l implements di5.p {
    public final /* synthetic */ int L;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f265032d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f265032d = vVar;
        this.L = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f265032d, this.L, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o oVar = (o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.g gVar = v.f265106n;
        v vVar = this.f265032d;
        boolean z16 = !vVar.M3().isEmpty();
        int i16 = this.L;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSC", "run(" + i16 + ") before init job size=" + vVar.M3().size(), null);
            Iterator it = vVar.M3().iterator();
            while (it.hasNext()) {
                kotlinx.coroutines.b3 b3Var = (kotlinx.coroutines.b3) ((kotlinx.coroutines.q2) it.next());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSC", "startBeforeInitJob(" + i16 + ") " + b3Var.hashCode() + " result:" + b3Var.c0(), null);
            }
            vVar.M3().clear();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSC", "run(" + i16 + ") before init job queue is empty", null);
        }
        return oh5.f0.f319900a;
    }
}
