package n53;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f308938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f308939e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(Activity activity, Continuation continuation) {
        super(2, continuation);
        this.f308939e = activity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a1 a1Var = new a1(this.f308939e, continuation);
        a1Var.f308938d = obj;
        return a1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a1 a1Var = (a1) create((m82.a) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ah0.v.V(new z0(this.f308939e, (m82.a) this.f308938d));
        return oh5.f0.f319900a;
    }
}
