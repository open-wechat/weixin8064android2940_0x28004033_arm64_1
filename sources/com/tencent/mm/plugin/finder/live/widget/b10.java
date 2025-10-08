package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import org.json.JSONException;
import wq4.ok1;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class b10 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k20 f111300a;

    public b10(k20 k20Var) {
        this.f111300a = k20Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        k20 k20Var = this.f111300a;
        k20Var.P = false;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            boolean z16 = ((wl1) fVar.f66523d).getBoolean(3);
            com.tencent.mm.plugin.finder.live.plugin.i iVar = k20Var.f112264c;
            ((zd2.v0) iVar.P0(zd2.v0.class)).W5(ok1Var);
            ((zd2.v0) iVar.P0(zd2.v0.class)).q6(z16);
            StringBuilder sb6 = new StringBuilder("click gameTeamInfo status:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(0)) : null);
            sb6.append(", in_teaming_up:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(5)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
            if (ok1Var != null) {
                k20.a(k20Var, ok1Var);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "resp.game_team_info null", null);
            }
        } else {
            ViewGroup viewGroup = k20Var.f112262a;
            tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getString(R.string.dgq), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
