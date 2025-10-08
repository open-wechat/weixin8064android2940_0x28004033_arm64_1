package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import wq4.ok1;
import wq4.qx2;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class sz implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f113169a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b00 f113170b;

    public sz(Context context, b00 b00Var) {
        this.f113169a = context;
        this.f113170b = b00Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        qx2 qx2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Context context = this.f113169a;
        if (i16 == 0 && fVar.f66521b == 0) {
            ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            StringBuilder sb6 = new StringBuilder("click gameTeamInfo status:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(0)) : null);
            sb6.append(", in_teaming_up:");
            sb6.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(5)) : null);
            sb6.append(' ');
            sb6.append((ok1Var == null || (qx2Var = (qx2) ok1Var.getCustom(7)) == null) ? null : Integer.valueOf(qx2Var.getInteger(4)));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveVisitorGameTeamPaymentBottomPage", sb6.toString(), null);
            if (ok1Var != null) {
                qx2 qx2Var2 = (qx2) ok1Var.getCustom(7);
                if ((qx2Var2 != null ? qx2Var2.getInteger(4) : 0) > 0) {
                    tw4.u7.g(context, context.getString(R.string.cza));
                } else {
                    b00.e(this.f113170b);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "resp.game_team_info null", null);
            }
        } else {
            tw4.u7.makeText(context, context.getString(R.string.dgq), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
