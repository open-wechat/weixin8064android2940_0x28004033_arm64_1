package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f353435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f353435d = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f353435d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w1 w1Var = (w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        for (Object obj2 : this.f353435d.f369882d.f369885d) {
            u42.h hVar = obj2 instanceof u42.h ? (u42.h) obj2 : null;
            if (hVar != null) {
                hVar.onLiveEnd();
            }
        }
        return oh5.f0.f319900a;
    }
}
