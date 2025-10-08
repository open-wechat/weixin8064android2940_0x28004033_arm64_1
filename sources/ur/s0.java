package ur;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f375220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f375221e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(u0 u0Var, StringBuilder sb6, Continuation continuation) {
        super(2, continuation);
        this.f375220d = u0Var;
        this.f375221e = sb6;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f375220d, this.f375221e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        u0 u0Var = this.f375220d;
        u0Var.f375231e = u0Var.aa();
        StringBuilder sb6 = this.f375221e;
        sb6.append(" getDiscoveryRedDotType retry success!");
        return sb6;
    }
}
