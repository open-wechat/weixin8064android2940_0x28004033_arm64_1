package bd0;

import io.flutter.Log;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class k extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f14314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f14315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f14316f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f14317g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f14318h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(z0 z0Var, q1 q1Var, long j16, long j17, q qVar, Continuation continuation) {
        super(1, continuation);
        this.f14314d = z0Var;
        this.f14315e = q1Var;
        this.f14316f = j16;
        this.f14317g = j17;
        this.f14318h = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new k(this.f14314d, this.f14315e, this.f14316f, this.f14317g, this.f14318h, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k kVar = (k) create((Continuation) obj);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = new a();
        String str = this.f14314d.f14453a;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        aVar2.f14194a = str;
        StringBuilder sb6 = new StringBuilder();
        q1 q1Var = this.f14315e;
        sb6.append(q1Var.f14412a);
        sb6.append('/');
        sb6.append(q1Var.f14414c);
        String string = sb6.toString();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        aVar2.f14200g = string;
        aVar2.f14195b = this.f14316f - this.f14317g;
        aVar2.f14196c = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = this.f14318h;
        aVar2.f14197d = jCurrentTimeMillis - qVar.f14409p;
        aVar2.f14199f = qVar.f();
        int iF = qVar.f();
        aVar2.f14198e = iF + (qVar.f14397d != null ? r1.getDestroyEngineCount() : 0);
        qVar.f14408o = aVar2;
        Log.i("MicroMsg.CachedFlutterEngineGroup", "create rootEngine cost:" + aVar2.f14195b);
        return oh5.f0.f319900a;
    }
}
