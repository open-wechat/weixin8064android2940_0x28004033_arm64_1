package h1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f257475d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ float f257476e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x2 f257477f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(x2 x2Var, Continuation continuation) {
        super(3, continuation);
        this.f257477f = x2Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        h2 h2Var = new h2(this.f257477f, (Continuation) obj3);
        h2Var.f257475d = (kotlinx.coroutines.x0) obj;
        h2Var.f257476e = fFloatValue;
        oh5.f0 f0Var = oh5.f0.f319900a;
        h2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) this.f257475d, null, null, new g2(this.f257477f, this.f257476e, null), 3, null);
        return oh5.f0.f319900a;
    }
}
