package mc4;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.g0;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f303860d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f303860d = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f303860d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h hVar = (h) g.f303870b.get(new Long(this.f303860d.f292780d));
        if (hVar == null) {
            return null;
        }
        hVar.a();
        return f0.f319900a;
    }
}
