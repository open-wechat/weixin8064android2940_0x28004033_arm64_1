package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f226221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226222f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226223g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(m82.h hVar, Continuation continuation, e eVar, long j16, int i16) {
        super(2, continuation);
        this.f226220d = hVar;
        this.f226221e = eVar;
        this.f226222f = j16;
        this.f226223g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f226220d, continuation, this.f226221e, this.f226222f, this.f226223g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f226220d).f303333b;
        this.f226221e.a(this.f226222f, this.f226223g, aVar2);
        return oh5.f0.f319900a;
    }
}
