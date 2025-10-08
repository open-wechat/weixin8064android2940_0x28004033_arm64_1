package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f226229e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226230f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226231g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m82.h hVar, Continuation continuation, e eVar, long j16, int i16) {
        super(2, continuation);
        this.f226228d = hVar;
        this.f226229e = eVar;
        this.f226230f = j16;
        this.f226231g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f226228d, continuation, this.f226229e, this.f226230f, this.f226231g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f226229e.b(this.f226230f, this.f226231g);
        return oh5.f0.f319900a;
    }
}
