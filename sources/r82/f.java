package r82;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.plugin.finder.live.widget.bc;
import com.tencent.mm.plugin.finder.live.widget.cc;
import com.tencent.mm.plugin.finder.live.widget.g40;
import com.tencent.mm.plugin.finder.live.widget.ic;
import kotlin.coroutines.Continuation;
import md2.k4;
import wq4.dp1;

/* loaded from: classes3.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ q f343190d;

    public f(q qVar) {
        this.f343190d = qVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        g40 g40Var;
        dp1 dp1Var = (dp1) obj;
        q qVar = this.f343190d;
        qVar.getClass();
        ViewGroup viewGroup = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "checkKTVGuideOrderSongBubble text: " + dp1Var.getString(2) + " limit: " + dp1Var.getInteger(4), null);
        if (((zd2.x0) qVar.business(zd2.x0.class)).N3() && !k4.f304092a.B1()) {
            ei0.v0 v0VarD3 = qVar.D3();
            if (v0VarD3 != null && v0VarD3.V()) {
                Context contextB3 = qVar.B3();
                Activity activity = contextB3 instanceof Activity ? (Activity) contextB3 : null;
                if (activity != null) {
                    kc kcVar = qVar.f208501e;
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
                    ld0 ld0Var = (ld0) qVar.E3(ld0.class);
                    if (ld0Var != null && (g40Var = ld0Var.f107312y) != null) {
                        viewGroup = g40Var.f111863d;
                    }
                    if (k0Var != null && viewGroup != null) {
                        bc bcVar = new bc(activity);
                        dp1Var.getInteger(4);
                        bcVar.f111333k = 10000L;
                        String string = dp1Var.getString(2);
                        if (string == null) {
                            string = "";
                        }
                        bcVar.f111330h = string;
                        bcVar.f111334l = true;
                        bcVar.f111331i = "GuideOrderSongBubble";
                        bcVar.f111332j = cc.f111428e;
                        new ic(bcVar).b(viewGroup, k0Var.getViewScope());
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
