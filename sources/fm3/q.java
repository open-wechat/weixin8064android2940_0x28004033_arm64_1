package fm3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f231830d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f231830d = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f231830d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        nf1.e eVar = nf1.f.f310832h;
        if (this.f231830d) {
            eVar.b().c().setStreamMute(3, true);
        } else {
            eVar.b().c().setStreamMute(3, false);
        }
        return f0.f319900a;
    }
}
