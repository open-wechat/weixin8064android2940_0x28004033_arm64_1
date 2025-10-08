package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import wq4.gk1;
import wq4.ok1;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class e10 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k20 f111641a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f111642b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gk1 f111643c;

    public e10(k20 k20Var, int i16, gk1 gk1Var) {
        this.f111641a = k20Var;
        this.f111642b = i16;
        this.f111643c = gk1Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        k20 k20Var = this.f111641a;
        k20Var.f112286y = false;
        int i16 = fVar.f66520a;
        if (i16 == 0 && fVar.f66521b == 0) {
            ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            com.tencent.mm.plugin.finder.live.plugin.i iVar = k20Var.f112264c;
            ((zd2.v0) iVar.P0(zd2.v0.class)).W5(ok1Var);
            ((zd2.v0) iVar.P0(zd2.v0.class)).q6(((wl1) fVar.f66523d).getBoolean(3));
            StringBuilder sb6 = new StringBuilder("click gameTeamInfo status:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(0)) : null);
            sb6.append(", in_teaming_up:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(5)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
            if (ok1Var != null) {
                int i17 = this.f111642b;
                if (i17 == 0) {
                    int integer = ok1Var.getInteger(0);
                    if (integer == 1 || integer == 2) {
                        k20Var.u(this.f111643c, ok1Var);
                    }
                } else if (i17 == k20Var.K) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "update gameTeamInfo from show invite", null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "resp.game_team_info null", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVisitorGameTeamWidget", "ljd do CgiFinderLiveGetGameTeamInfo fail errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
