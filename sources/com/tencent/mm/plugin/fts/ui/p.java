package com.tencent.mm.plugin.fts.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizPreSearchEvent;
import com.tencent.mm.sdk.platformtools.x3;
import java.io.IOException;
import vj.s6;
import wq4.sj5;
import wq4.tj5;
import wq4.uj5;

/* loaded from: classes9.dex */
public class p implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ FTSAddFriendUI f129830d;

    public p(FTSAddFriendUI fTSAddFriendUI) {
        this.f129830d = fTSAddFriendUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.d().s(106, this);
        int i18 = FTSAddFriendUI.Y;
        FTSAddFriendUI fTSAddFriendUI = this.f129830d;
        fTSAddFriendUI.getClass();
        x3.h(new s(fTSAddFriendUI));
        p53.q1 q1Var = (p53.q1) n1Var;
        fTSAddFriendUI.Q = q1Var.K();
        com.tencent.mm.modelbase.o oVar = q1Var.f324456e;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
            tj5 tj5Var = (tj5) fVar;
            tj5 tj5Var2 = (tj5) fVar;
            fTSAddFriendUI.T = tj5Var2 != null ? yy0.j1.g(tj5Var2.f410809d) : "";
            uj5 uj5Var = fTSAddFriendUI.Q;
            if (uj5Var.D > 0) {
                if (uj5Var.E.isEmpty()) {
                    tw4.e1.o(fTSAddFriendUI, R.string.icr, 0, true, null);
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("add_more_friend_search_scene", 3);
                if (fTSAddFriendUI.Q.E.size() > 1) {
                    try {
                        intent.putExtra("result", fTSAddFriendUI.Q.toByteArray());
                        oq4.l.j(fTSAddFriendUI.getContext(), "subapp", ".ui.pluginapp.ContactSearchResultUI", intent, null);
                        return;
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTSAddFriendUI", e16, "", new Object[0]);
                        return;
                    }
                }
                ((nt0.h0) ((s6) bv4.n0.c(s6.class))).aa(intent, (sj5) fTSAddFriendUI.Q.E.getFirst(), fTSAddFriendUI.W);
            }
            fTSAddFriendUI.R = 1;
            int i19 = tj5Var.f410814i;
            BizPreSearchEvent bizPreSearchEvent = new BizPreSearchEvent();
            dl.x0 x0Var = bizPreSearchEvent.f51353g;
            x0Var.f214517a = fTSAddFriendUI;
            x0Var.f214518b = 16;
            x0Var.f214519c = fTSAddFriendUI.f129597n;
            x0Var.f214522f = fTSAddFriendUI.getString(R.string.ics);
            x0Var.f214520d = 1L;
            r rVar = new r(fTSAddFriendUI, bizPreSearchEvent, i19);
            x0Var.f214523g = rVar;
            x0Var.f214521e = 1;
            if (!bizPreSearchEvent.e()) {
                bizPreSearchEvent.f51354h.f214614a = false;
                rVar.run();
            }
        } else {
            if (i17 == -24) {
                tl.a aVarB = tl.a.b(str);
                if (aVarB != null) {
                    fTSAddFriendUI.A.setText(aVarB.f365352b);
                } else {
                    fTSAddFriendUI.A.setText(R.string.h9y);
                }
            } else if (i17 == -4 && i16 != 4) {
                fTSAddFriendUI.A.setText(fTSAddFriendUI.getString(R.string.icn));
            } else {
                fTSAddFriendUI.A.setText(R.string.h9y);
            }
            fTSAddFriendUI.R = -1;
            fTSAddFriendUI.S = 1;
        }
        FTSAddFriendUI.W6(fTSAddFriendUI, ((tj5) oVar.f66620a.f66594a).f410814i);
    }
}
