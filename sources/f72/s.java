package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f226325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226327g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m82.h hVar, Continuation continuation, v vVar, long j16, int i16) {
        super(2, continuation);
        this.f226324d = hVar;
        this.f226325e = vVar;
        this.f226326f = j16;
        this.f226327g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f226324d, continuation, this.f226325e, this.f226326f, this.f226327g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f226324d).f303333b;
        this.f226325e.a(this.f226326f, this.f226327g, aVar2);
        return oh5.f0.f319900a;
    }
}
