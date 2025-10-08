package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f226225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226226f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226227g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(m82.h hVar, Continuation continuation, e0 e0Var, long j16, int i16) {
        super(2, continuation);
        this.f226224d = hVar;
        this.f226225e = e0Var;
        this.f226226f = j16;
        this.f226227g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f226224d, continuation, this.f226225e, this.f226226f, this.f226227g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        b0 b0Var = (b0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f226224d).f303333b;
        this.f226225e.a(this.f226226f, this.f226227g, aVar2);
        return oh5.f0.f319900a;
    }
}
