package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.ko1;

/* loaded from: classes3.dex */
public final class so extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ko1 f431723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ko1 f431724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ to f431725f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so(ko1 ko1Var, ko1 ko1Var2, to toVar, Continuation continuation) {
        super(2, continuation);
        this.f431723d = ko1Var;
        this.f431724e = ko1Var2;
        this.f431725f = toVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new so(this.f431723d, this.f431724e, this.f431725f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        so soVar = (so) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        soVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ko1 ko1Var = this.f431723d;
        this.f431725f.U3(ko1Var == null || !kotlin.jvm.internal.o.b(ko1Var.getString(8), this.f431724e.getString(8)));
        return oh5.f0.f319900a;
    }
}
