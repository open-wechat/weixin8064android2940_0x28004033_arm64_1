package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;
import wq4.k21;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f226296e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226297f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226298g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m82.h hVar, Continuation continuation, n nVar, long j16, int i16) {
        super(2, continuation);
        this.f226295d = hVar;
        this.f226296e = nVar;
        this.f226297f = j16;
        this.f226298g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f226295d, continuation, this.f226296e, this.f226297f, this.f226298g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k21 k21Var = (k21) ((m82.i) this.f226295d).f303345b;
        this.f226296e.c(this.f226297f, this.f226298g, k21Var);
        return oh5.f0.f319900a;
    }
}
