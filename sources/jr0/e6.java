package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yq0.w f282552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282553e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(yq0.w wVar, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282552d = wVar;
        this.f282553e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e6(this.f282552d, this.f282553e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zA = this.f282552d.a();
        if (zA) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchBeauty >> Current beauty group item is blakn, should clear beauty desc.", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchBeauty >> Current beauty group item id: " + this.f282552d.f438651b, null);
        }
        int iOrdinal = this.f282553e.f283111s.ordinal();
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
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "clearBeauty >> but state is " + this.f282553e.f283111s, null);
                    break;
            }
            return f0Var;
        }
        if (this.f282553e.f283111s != v.f282944f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchBeauty >> but state is " + this.f282553e.f283111s, null);
            return f0Var;
        }
        zj0.p0 p0Var = this.f282553e.H;
        if (p0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchBeauty >> but setup is error", null);
            return f0Var;
        }
        if (zA) {
            kotlinx.coroutines.l.f(null, new b6(p0Var, null), 1, null);
            return f0Var;
        }
        this.f282553e.j0(v.f282951p);
        z7 z7Var = this.f282553e;
        kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(z7Var.I, null, null, new c6(z7Var, p0Var, this.f282552d, null), 3, null);
        ((kotlinx.coroutines.b3) q2VarD).N(new d6(this.f282553e));
        z7Var.f283115u = q2VarD;
        return f0Var;
    }
}
