package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f226233e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226234f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226235g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m82.h hVar, Continuation continuation, e0 e0Var, long j16, int i16) {
        super(2, continuation);
        this.f226232d = hVar;
        this.f226233e = e0Var;
        this.f226234f = j16;
        this.f226235g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f226232d, continuation, this.f226233e, this.f226234f, this.f226235g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        c0 c0Var = (c0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f226233e.b(this.f226234f, this.f226235g);
        return oh5.f0.f319900a;
    }
}
