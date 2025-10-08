package y62;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f430700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(h3 h3Var, Continuation continuation) {
        super(2, continuation);
        this.f430700d = h3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g3(this.f430700d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g3 g3Var = (g3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        n82.b viewScope;
        n82.b viewScope2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int iN = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * (x52.nl.f420402a.n() / 100.0f));
        h3 h3Var = this.f430700d;
        zk2.s5 s5Var = h3Var.f430795n;
        if (s5Var == null) {
            s5Var = new zk2.s5(h3Var.B3(), h3Var.getStore().getLiveRoomData(), iN);
        }
        h3Var.f430795n = s5Var;
        zk2.s5 s5Var2 = h3Var.f430795n;
        if (s5Var2 != null) {
            qd2.m0 m0Var = (qd2.m0) h3Var.f430796o.getValue();
            e3 e3Var = new e3(h3Var);
            s5Var2.u();
            s5Var2.x();
            s5Var2.f445788p = m0Var;
            s5Var2.f445789q = e3Var;
            if (((ArrayList) s5Var2.f445787o).isEmpty()) {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
                if (k0Var != null && (viewScope2 = k0Var.getViewScope()) != null) {
                    kotlinx.coroutines.l.d(viewScope2, null, null, new zk2.q5(s5Var2, null), 3, null);
                }
            } else {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = qb2.nc.f334687d;
                if (k0Var2 != null && (viewScope = k0Var2.getViewScope()) != null) {
                    kotlinx.coroutines.l.d(viewScope, null, null, new zk2.r5(s5Var2, null), 3, null);
                }
            }
        }
        zk2.s5 s5Var3 = h3Var.f430795n;
        if (s5Var3 != null) {
            s5Var3.f445790r = new f3(h3Var);
        }
        return oh5.f0.f319900a;
    }
}
