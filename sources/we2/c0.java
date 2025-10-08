package we2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f391285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f391286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f391287f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m82.h hVar, Continuation continuation, Context context, String str) {
        super(2, continuation);
        this.f391285d = hVar;
        this.f391286e = context;
        this.f391287f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f391285d, continuation, this.f391286e, this.f391287f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ah0.v.V(new b0(this.f391286e, this.f391287f, (m82.a) ((m82.b) this.f391285d).f303333b));
        return oh5.f0.f319900a;
    }
}
