package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import com.tencent.mm.R;
import wq4.ok1;
import wq4.qx2;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class p10 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ k20 f112775a;

    public p10(k20 k20Var) {
        this.f112775a = k20Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        qx2 qx2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            k20 k20Var = this.f112775a;
            boolean z16 = ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).F2;
            StringBuilder sb6 = new StringBuilder("onResume ");
            sb6.append(z16);
            sb6.append(' ');
            ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            if (ok1Var == null) {
                ok1Var = new ok1();
            }
            sb6.append(ah0.b0.g(ok1Var));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
            ok1 ok1Var2 = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            if (ok1Var2 != null && (qx2Var = (qx2) ok1Var2.getCustom(7)) != null && kotlin.jvm.internal.o.b(qx2Var.getString(1), k20Var.L) && qx2Var.getInteger(2) > 0 && qx2Var.getInteger(3) == 0 && z16) {
                ViewGroup viewGroup = k20Var.f112262a;
                tw4.u7.g(viewGroup.getContext(), viewGroup.getContext().getString(R.string.czb));
            }
            k20Var.L = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveVisitorGameTeamWidget", "CgiFinderLiveGetGameTeamInfo failed " + fVar.f66521b + ' ' + fVar.f66520a, null);
        }
        return oh5.f0.f319900a;
    }
}
