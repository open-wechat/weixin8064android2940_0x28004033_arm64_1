package y62;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.widget.g40;
import wq4.ng1;

/* loaded from: classes3.dex */
public final class a2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f430204d;

    public a2(e2 e2Var) {
        this.f430204d = e2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oh5.f0 f0Var;
        g40 g40Var;
        ng1 ng1Var = (ng1) obj;
        if (ng1Var != null) {
            int integer = ng1Var.getInteger(0);
            e2 e2Var = this.f430204d;
            if (e2Var.f430509n.contains(Integer.valueOf(integer))) {
                com.tencent.mm.sdk.platformtools.m2.s("FinderLiveApplyMicGuideController", "observe: has shown this guide, msgType=" + integer, null);
                return;
            }
            e2Var.f430509n.add(Integer.valueOf(integer));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveApplyMicGuideController", "showBubble info: " + ng1Var.toJSON(), null);
            Context contextB3 = e2Var.B3();
            Activity activity = contextB3 instanceof Activity ? (Activity) contextB3 : null;
            if (activity != null) {
                ld0 ld0Var = (ld0) e2Var.E3(ld0.class);
                ViewGroup viewGroup = (ld0Var == null || (g40Var = ld0Var.f107312y) == null) ? null : g40Var.f111863d;
                com.tencent.mm.plugin.finder.live.view.kc kcVar = e2Var.f208501e;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
                if (k0Var != null && viewGroup != null) {
                    com.tencent.mm.plugin.finder.live.widget.bc bcVar = new com.tencent.mm.plugin.finder.live.widget.bc(activity);
                    bcVar.f111333k = ng1Var.getInteger(1);
                    String string = ng1Var.getString(3);
                    if (string == null) {
                        string = "";
                    }
                    bcVar.f111330h = string;
                    bcVar.f111334l = true;
                    bcVar.f111331i = "ApplyMicGuideBubble";
                    bcVar.f111325c = b2.f430270d;
                    bcVar.f111332j = com.tencent.mm.plugin.finder.live.widget.cc.f111428e;
                    bcVar.f111326d = c2.f430340d;
                    com.tencent.mm.plugin.finder.live.widget.ic icVar = new com.tencent.mm.plugin.finder.live.widget.ic(bcVar);
                    e2Var.f430510o = icVar;
                    d2 d2Var = d2.f430434d;
                    com.tencent.mm.plugin.finder.live.widget.bc bcVar2 = icVar.f112071a;
                    bcVar2.getClass();
                    bcVar2.f111324b = d2Var;
                    icVar.b(viewGroup, k0Var.getViewScope());
                }
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveApplyMicGuideController", "observe: post null", null);
        }
    }
}
