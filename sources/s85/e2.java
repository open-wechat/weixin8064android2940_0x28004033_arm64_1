package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ de4.t f353884e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(String str, de4.t tVar, Continuation continuation) {
        super(2, continuation);
        this.f353883d = str;
        this.f353884e = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f353883d, this.f353884e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e2 e2Var = (e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = i2.f353906c;
        if (aVar2 != null) {
            aVar2.I(this.f353883d, this.f353884e);
        }
        return oh5.f0.f319900a;
    }
}
