package we2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f391382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f391383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f391384f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f391383e = context;
        this.f391384f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o0 o0Var = new o0(this.f391383e, this.f391384f, continuation);
        o0Var.f391382d = obj;
        return o0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 o0Var = (o0) create((m82.a) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ah0.v.V(new n0(this.f391383e, this.f391384f, (m82.a) this.f391382d));
        return oh5.f0.f319900a;
    }
}
