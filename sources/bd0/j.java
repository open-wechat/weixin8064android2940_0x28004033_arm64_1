package bd0;

import io.flutter.embedding.engine.plugins.PluginRegistry;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class j extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f14303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f14304e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(z0 z0Var, q qVar, Continuation continuation) {
        super(1, continuation);
        this.f14303d = z0Var;
        this.f14304e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new j(this.f14303d, this.f14304e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j jVar = (j) create((Continuation) obj);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        PluginRegistry plugins = this.f14303d.f14454b.getPlugins();
        q qVar = this.f14304e;
        plugins.add(qVar.f14405l);
        plugins.add(qVar.f14406m);
        return oh5.f0.f319900a;
    }
}
