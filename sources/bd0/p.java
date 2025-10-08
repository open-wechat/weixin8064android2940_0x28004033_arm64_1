package bd0;

import io.flutter.embedding.engine.MMFlutterEngineGroup;
import io.flutter.embedding.engine.dart.DartExecutor;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class p extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f14368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f14369e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DartExecutor.DartEntrypoint f14370f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q1 f14371g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f14372h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f14373i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f14374m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, DartExecutor.DartEntrypoint dartEntrypoint, q1 q1Var, boolean z16, boolean z17, di5.l lVar, Continuation continuation) {
        super(1, continuation);
        this.f14369e = qVar;
        this.f14370f = dartEntrypoint;
        this.f14371g = q1Var;
        this.f14372h = z16;
        this.f14373i = z17;
        this.f14374m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new p(this.f14369e, this.f14370f, this.f14371g, this.f14372h, this.f14373i, this.f14374m, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((p) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14368d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMFlutterEngineGroup mMFlutterEngineGroupE = this.f14369e.e();
            DartExecutor.DartEntrypoint dartEntrypoint = this.f14370f;
            q1 q1Var = this.f14371g;
            boolean z16 = this.f14372h;
            boolean z17 = this.f14373i;
            o oVar = new o(q1Var, this.f14374m);
            this.f14368d = 1;
            obj = mMFlutterEngineGroupE.createAndRunEngine(dartEntrypoint, q1Var, z16, z17, oVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
