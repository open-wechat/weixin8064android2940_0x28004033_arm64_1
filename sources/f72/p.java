package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;
import wq4.m21;

/* loaded from: classes.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f226311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226312f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226313g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(m82.h hVar, Continuation continuation, r rVar, long j16, int i16) {
        super(2, continuation);
        this.f226310d = hVar;
        this.f226311e = rVar;
        this.f226312f = j16;
        this.f226313g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f226310d, continuation, this.f226311e, this.f226312f, this.f226313g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        p pVar = (p) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m21 m21Var = (m21) ((m82.i) this.f226310d).f303345b;
        this.f226311e.c(this.f226312f, this.f226313g, m21Var);
        return oh5.f0.f319900a;
    }
}
