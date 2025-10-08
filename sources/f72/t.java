package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;
import wq4.ea1;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f226329e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226330f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226331g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(m82.h hVar, Continuation continuation, v vVar, long j16, int i16) {
        super(2, continuation);
        this.f226328d = hVar;
        this.f226329e = vVar;
        this.f226330f = j16;
        this.f226331g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f226328d, continuation, this.f226329e, this.f226330f, this.f226331g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ea1 ea1Var = (ea1) ((m82.i) this.f226328d).f303345b;
        this.f226329e.c(this.f226330f, this.f226331g, ea1Var);
        return oh5.f0.f319900a;
    }
}
