package a10;

import com.tencent.pigeon.mm_foundation.DartServiceCallerApi;
import dz0.l9;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rq2.f0 f362f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(s0 s0Var, rq2.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f361e = s0Var;
        this.f362f = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f361e, this.f362f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FlutterEngine flutterEngine;
        DartExecutor dartExecutor;
        FlutterEngine flutterEngine2;
        PluginRegistry plugins;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f360d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.q qVar = this.f361e.f385e;
            if (qVar != null) {
                this.f360d = 1;
                if (qVar.b(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        s0 s0Var = this.f361e;
        if (s0Var.f389i) {
            s0Var.Ca(false);
        }
        bd0.q qVar2 = this.f361e.f385e;
        if (qVar2 != null && (flutterEngine2 = qVar2.f14398e) != null && (plugins = flutterEngine2.getPlugins()) != null) {
            plugins.add(new l9());
        }
        bd0.q qVar3 = this.f361e.f385e;
        if (qVar3 != null && (flutterEngine = qVar3.f14398e) != null && (dartExecutor = flutterEngine.getDartExecutor()) != null) {
            this.f361e.f388h = new DartServiceCallerApi(dartExecutor, null, 2, null);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        e0 e0Var = new e0(this.f362f);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(e0Var, 1000L, false);
        return oh5.f0.f319900a;
    }
}
