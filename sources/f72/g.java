package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f226256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226257f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226258g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m82.h hVar, Continuation continuation, j jVar, long j16, int i16) {
        super(2, continuation);
        this.f226255d = hVar;
        this.f226256e = jVar;
        this.f226257f = j16;
        this.f226258g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f226255d, continuation, this.f226256e, this.f226257f, this.f226258g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f226255d).f303333b;
        this.f226256e.a(this.f226257f, this.f226258g, aVar2);
        return oh5.f0.f319900a;
    }
}
