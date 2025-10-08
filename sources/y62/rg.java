package y62;

import wq4.ok1;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class rg implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sg f431630a;

    public rg(sg sgVar) {
        this.f431630a = sgVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            boolean z16 = ((wl1) fVar.f66523d).getBoolean(3);
            sg sgVar = this.f431630a;
            String str = sgVar.f431695m;
            StringBuilder sb6 = new StringBuilder("click gameTeamInfo status:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(0)) : null);
            sb6.append(", in_teaming_up:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(5)) : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            if (ok1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "resp.game_team_info null", null);
            } else {
                ((zd2.v0) sgVar.business(zd2.v0.class)).W5(ok1Var);
                ((zd2.v0) sgVar.business(zd2.v0.class)).q6(z16);
            }
        }
        return oh5.f0.f319900a;
    }
}
