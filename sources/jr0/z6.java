package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yq0.b3 f283091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(yq0.b3 b3Var, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f283091d = b3Var;
        this.f283092e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z6(this.f283091d, this.f283092e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yq0.b3 b3Var = this.f283091d;
        b3Var.getClass();
        boolean z16 = b3Var == yq0.b3.f438475g;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMakeup >> clearMakeup", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMakeup >> " + this.f283091d.f438476a, null);
        }
        int iOrdinal = this.f283092e.f283111s.ordinal();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (iOrdinal != 2) {
            switch (iOrdinal) {
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    break;
                default:
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "clearMakeup >> but state is " + this.f283092e.f283111s, null);
                    break;
            }
            return f0Var;
        }
        if (this.f283092e.f283111s != v.f282944f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMakeup >> but state is " + this.f283092e.f283111s, null);
            return f0Var;
        }
        zj0.p0 p0Var = this.f283092e.H;
        if (p0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMakeup >> but setup is error", null);
            return f0Var;
        }
        if (z16) {
            kotlinx.coroutines.l.f(null, new w6(this.f283092e, p0Var, null), 1, null);
        } else {
            this.f283092e.j0(v.f282952q);
            z7 z7Var = this.f283092e;
            kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(z7Var.I, null, null, new x6(z7Var, p0Var, this.f283091d, null), 3, null);
            ((kotlinx.coroutines.b3) q2VarD).N(new y6(this.f283092e));
            z7Var.f283115u = q2VarD;
        }
        return f0Var;
    }
}
