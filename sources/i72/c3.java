package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f267698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z92.a f267699e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(m3 m3Var, z92.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f267698d = m3Var;
        this.f267699e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c3(this.f267698d, this.f267699e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m3 m3Var = this.f267698d;
        wa2.i0 i0Var = m3Var.f267848m;
        if (i0Var != null) {
            i0Var.a(this.f267699e.f442894a, 1);
        }
        wa2.i0 i0Var2 = m3Var.f267848m;
        if (i0Var2 == null) {
            return null;
        }
        i0Var2.b();
        return oh5.f0.f319900a;
    }
}
