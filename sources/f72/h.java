package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;
import wq4.wl1;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f226267e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226268f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226269g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m82.h hVar, Continuation continuation, j jVar, long j16, int i16) {
        super(2, continuation);
        this.f226266d = hVar;
        this.f226267e = jVar;
        this.f226268f = j16;
        this.f226269g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f226266d, continuation, this.f226267e, this.f226268f, this.f226269g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        wl1 wl1Var = (wl1) ((m82.i) this.f226266d).f303345b;
        this.f226267e.c(this.f226268f, this.f226269g, wl1Var);
        return oh5.f0.f319900a;
    }
}
