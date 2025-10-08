package bd0;

import io.flutter.Log;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f14313e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(String str, Continuation continuation) {
        super(2, continuation);
        this.f14313e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f14313e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14312d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n0 n0VarA = n0.f14352c.a(this.f14313e);
            if (n0VarA == null) {
                return null;
            }
            this.f14312d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            Log.i("MicroMsg.HybridNavPageStateChannel", "onMessageSuspend HybridNavPageState.EngineExit " + n0VarA.f14355b);
            n0VarA.f14354a.send("HybridNavPageState.EngineExit", new m0("HybridNavPageState.EngineExit", rVar));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (oh5.f0) obj;
    }
}
