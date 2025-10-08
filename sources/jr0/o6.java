package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yq0.r1 f282793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282794e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(yq0.r1 r1Var, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282793d = r1Var;
        this.f282794e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o6(this.f282793d, this.f282794e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yq0.r1 r1Var = this.f282793d;
        r1Var.getClass();
        boolean z16 = r1Var == yq0.r1.f438611g;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFaceEffect >> clearFaceEffect", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFaceEffect >> " + this.f282793d.f438612a, null);
        }
        int iOrdinal = this.f282794e.f283111s.ordinal();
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
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "clearFaceEffect >> but state is " + this.f282794e.f283111s, null);
                    break;
            }
            return f0Var;
        }
        if (this.f282794e.f283111s != v.f282944f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFaceEffect >> but state is " + this.f282794e.f283111s, null);
            return f0Var;
        }
        zj0.p0 p0Var = this.f282794e.H;
        if (p0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFaceEffect >> but setup is error", null);
            return f0Var;
        }
        if (z16) {
            kotlinx.coroutines.l.f(null, new l6(this.f282794e, p0Var, null), 1, null);
        } else {
            this.f282794e.j0(v.f282953r);
            z7 z7Var = this.f282794e;
            kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(z7Var.I, null, null, new m6(z7Var, p0Var, this.f282793d, null), 3, null);
            ((kotlinx.coroutines.b3) q2VarD).N(new n6(this.f282794e));
            z7Var.f283115u = q2VarD;
        }
        return f0Var;
    }
}
