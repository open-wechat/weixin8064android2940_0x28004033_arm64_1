package r44;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f342017d;

    public s(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(continuation);
        sVar.f342017d = obj;
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f342017d;
        u uVar = u.f342021a;
        m2.j("MicroMsg.StatusAffDBTransfer", "transferToAffDB: msgDataJob start", null);
        u uVar2 = u.f342021a;
        u.a(uVar2, x0Var, a.f341964f, new r(null));
        u.a(uVar2, x0Var, a.f341965g, new q(null));
        u.a(uVar2, x0Var, a.f341966h, new p(null));
        return oh5.f0.f319900a;
    }
}
