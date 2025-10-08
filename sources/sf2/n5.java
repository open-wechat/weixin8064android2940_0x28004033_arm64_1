package sf2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ns0;

/* loaded from: classes7.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f355483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f355484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f355485f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ns0 f355486g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(k5 k5Var, String str, int i16, ns0 ns0Var, Continuation continuation) {
        super(2, continuation);
        this.f355483d = k5Var;
        this.f355484e = str;
        this.f355485f = i16;
        this.f355486g = ns0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5(this.f355483d, this.f355484e, this.f355485f, this.f355486g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n5 n5Var = (n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ns0 ns0Var = this.f355486g;
        this.f355483d.a(this.f355484e, this.f355485f, ns0Var.getInteger(1), ns0Var.getString(2));
        return oh5.f0.f319900a;
    }
}
