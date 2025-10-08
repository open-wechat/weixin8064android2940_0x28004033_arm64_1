package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f226278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226279f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226280g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(m82.h hVar, Continuation continuation, l0 l0Var, long j16, int i16) {
        super(2, continuation);
        this.f226277d = hVar;
        this.f226278e = l0Var;
        this.f226279f = j16;
        this.f226280g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f226277d, continuation, this.f226278e, this.f226279f, this.f226280g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        i0 i0Var = (i0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f226277d).f303333b;
        this.f226278e.a(this.f226279f, this.f226280g, aVar2);
        return oh5.f0.f319900a;
    }
}
