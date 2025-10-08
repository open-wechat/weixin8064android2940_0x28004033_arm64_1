package ft4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f233582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f233583e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f233582d = sVar;
        this.f233583e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f233582d, this.f233583e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws CloneNotSupportedException {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws CloneNotSupportedException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s sVar = this.f233582d;
        a aVarC = sVar.f233591g.c();
        aVarC.f233567d = this.f233583e;
        sVar.f233592h.a(aVarC);
        sVar.f233591g = aVarC;
        a aVarC2 = aVarC.c();
        LifecycleScope lifecycleScope = (LifecycleScope) ((oh5.n) sVar.f233589e).getValue();
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleScope, b0.f293133a, null, new m(sVar, aVarC2, null), 2, null);
        return f0.f319900a;
    }
}
