package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f267711d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f267712e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z92.a f267713f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(oh5.l lVar, m3 m3Var, z92.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f267711d = lVar;
        this.f267712e = m3Var;
        this.f267713f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d3(this.f267711d, this.f267712e, this.f267713f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) this.f267711d.f319907d).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        m3 m3Var = this.f267712e;
        if (!zBooleanValue) {
            m3Var.P3();
            return f0Var;
        }
        wa2.i0 i0Var = m3Var.f267848m;
        if (i0Var != null) {
            i0Var.a(this.f267713f.f442894a, 2);
        }
        wa2.i0 i0Var2 = m3Var.f267848m;
        if (i0Var2 == null) {
            return null;
        }
        i0Var2.b();
        return f0Var;
    }
}
