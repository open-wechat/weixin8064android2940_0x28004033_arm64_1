package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282466e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b4(this.f282466e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282465d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f282466e.f283111s == v.f282949n) {
                kotlinx.coroutines.l.f(null, new a4(this.f282466e, null), 1, null);
            }
            if (this.f282466e.f283111s != v.f282944f && this.f282466e.f283111s != v.f282948m) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "pauseMusic >> but state is " + this.f282466e.f283111s, null);
                return f0Var;
            }
            zj0.p0 p0Var = this.f282466e.H;
            if (p0Var == null) {
                bool = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "pauseMusic >> " + bool, null);
                return f0Var;
            }
            this.f282465d = 1;
            obj = p0Var.H(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "pauseMusic >> " + bool, null);
        return f0Var;
    }
}
