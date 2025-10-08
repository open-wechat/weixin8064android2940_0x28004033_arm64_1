package f72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f226281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f226282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226284g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m82.h hVar, Continuation continuation, l0 l0Var, long j16, int i16) {
        super(2, continuation);
        this.f226281d = hVar;
        this.f226282e = l0Var;
        this.f226283f = j16;
        this.f226284g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f226281d, continuation, this.f226282e, this.f226283f, this.f226284g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        j0 j0Var = (j0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f226282e.b(this.f226283f, this.f226284g);
        return oh5.f0.f319900a;
    }
}
