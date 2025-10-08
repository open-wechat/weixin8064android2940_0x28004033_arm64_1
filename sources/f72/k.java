package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f226286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226287f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226288g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m82.h hVar, Continuation continuation, n nVar, long j16, int i16) {
        super(2, continuation);
        this.f226285d = hVar;
        this.f226286e = nVar;
        this.f226287f = j16;
        this.f226288g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f226285d, continuation, this.f226286e, this.f226287f, this.f226288g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f226285d).f303333b;
        this.f226286e.a(this.f226287f, this.f226288g, aVar2);
        return oh5.f0.f319900a;
    }
}
