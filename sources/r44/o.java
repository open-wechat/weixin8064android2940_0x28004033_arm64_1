package r44;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f342013d;

    public o(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(continuation);
        oVar.f342013d = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o oVar = (o) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f342013d;
        u uVar = u.f342021a;
        m2.j("MicroMsg.StatusAffDBTransfer", "transferToAffDB: statusDataJob start", null);
        u uVar2 = u.f342021a;
        u.a(uVar2, x0Var, a.f341962d, new n(null));
        u.a(uVar2, x0Var, a.f341963e, new m(null));
        return oh5.f0.f319900a;
    }
}
