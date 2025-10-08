package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yq0.i2 f282922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282923e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(yq0.i2 i2Var, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282922d = i2Var;
        this.f282923e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t6(this.f282922d, this.f282923e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zA = this.f282922d.a();
        if (zA) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFilter >> clearFilter", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFilter >> " + this.f282922d.f438533a, null);
        }
        int iOrdinal = this.f282923e.f283111s.ordinal();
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
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFilter >> but state is " + this.f282923e.f283111s, null);
                    break;
            }
            return f0Var;
        }
        if (this.f282923e.f283111s != v.f282944f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFilter >> but state is " + this.f282923e.f283111s, null);
            return f0Var;
        }
        zj0.p0 p0Var = this.f282923e.H;
        if (p0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFilter >> but setup is error", null);
            return f0Var;
        }
        if (zA) {
            kotlinx.coroutines.l.f(null, new q6(this.f282923e, p0Var, null), 1, null);
        } else {
            this.f282923e.j0(v.f282950o);
            z7 z7Var = this.f282923e;
            kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(z7Var.I, null, null, new r6(z7Var, p0Var, this.f282922d, null), 3, null);
            ((kotlinx.coroutines.b3) q2VarD).N(new s6(this.f282923e));
            z7Var.f283115u = q2VarD;
        }
        return f0Var;
    }
}
