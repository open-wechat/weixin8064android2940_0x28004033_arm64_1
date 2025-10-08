package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f226306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226307f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226308g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m82.h hVar, Continuation continuation, r rVar, long j16, int i16) {
        super(2, continuation);
        this.f226305d = hVar;
        this.f226306e = rVar;
        this.f226307f = j16;
        this.f226308g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f226305d, continuation, this.f226306e, this.f226307f, this.f226308g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        o oVar = (o) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f226305d).f303333b;
        this.f226306e.a(this.f226307f, this.f226308g, aVar2);
        return oh5.f0.f319900a;
    }
}
