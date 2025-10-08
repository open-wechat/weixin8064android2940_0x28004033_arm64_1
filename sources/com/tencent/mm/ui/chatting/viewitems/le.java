package com.tencent.mm.ui.chatting.viewitems;

import android.util.Pair;
import com.tencent.mm.autogen.mmdata.rpt.RevokePatActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SendPatActionReportStruct;
import wq4.rt4;
import wq4.st4;

/* loaded from: classes7.dex */
public class le implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f191719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Pair f191720e;

    public le(ge geVar, String str, Pair pair) {
        this.f191719d = str;
        this.f191720e = pair;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        Pair pair = this.f191720e;
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(this.f191719d, ((Long) pair.first).longValue());
        rt4 rt4VarE = v55.s0.e(i8VarCh.j());
        st4 st4VarYa = ((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).ya(rt4VarE, ((Long) pair.second).longValue());
        if (st4VarYa != null) {
            if (st4VarYa.f410158i != 0) {
                RevokePatActionReportStruct revokePatActionReportStruct = new RevokePatActionReportStruct();
                revokePatActionReportStruct.f57089e = st4VarYa.f410156g;
                revokePatActionReportStruct.f57090f = System.currentTimeMillis();
                revokePatActionReportStruct.f57091g = revokePatActionReportStruct.b("UserName", st4VarYa.f410153d, true);
                revokePatActionReportStruct.f57092h = revokePatActionReportStruct.b("PattedUserName", st4VarYa.f410154e, true);
                revokePatActionReportStruct.f57093i = revokePatActionReportStruct.b("PatSuffix", ce3.p.a(st4VarYa.f410154e), true);
                if (com.tencent.mm.storage.d3.A4(rt4VarE.f409276d)) {
                    revokePatActionReportStruct.f57094j = revokePatActionReportStruct.b("ChatRoomName", rt4VarE.f409276d, true);
                    revokePatActionReportStruct.f57088d = 2;
                } else {
                    revokePatActionReportStruct.f57088d = 1;
                }
                revokePatActionReportStruct.f57095k = 1;
                revokePatActionReportStruct.f57097m = 2;
                revokePatActionReportStruct.f57096l = 1;
                revokePatActionReportStruct.k();
                revokePatActionReportStruct.o();
                return;
            }
            SendPatActionReportStruct sendPatActionReportStruct = new SendPatActionReportStruct();
            if (com.tencent.mm.storage.d3.E4(i8VarCh.V0())) {
                sendPatActionReportStruct.f57299h = sendPatActionReportStruct.b("ChatroomName", i8VarCh.V0(), true);
                sendPatActionReportStruct.f57295d = 2;
            } else {
                sendPatActionReportStruct.f57295d = 1;
            }
            sendPatActionReportStruct.f57301j = ((Long) pair.second).longValue() - ((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).sa(rt4VarE.f409276d, pair);
            sendPatActionReportStruct.f57303l = ((Long) pair.second).longValue() <= ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().I3(rt4VarE.f409276d) ? 1 : 0;
            sendPatActionReportStruct.f57297f = sendPatActionReportStruct.b("Username", nt0.w1.s(), true);
            sendPatActionReportStruct.f57298g = sendPatActionReportStruct.b("PattedUserName", rt4VarE.f409276d, true);
            sendPatActionReportStruct.f57296e = st4VarYa.f410156g;
            sendPatActionReportStruct.f57305n = sendPatActionReportStruct.b("PatSuffix", ce3.p.a(st4VarYa.f410154e), true);
            sendPatActionReportStruct.f57307p = 1;
            sendPatActionReportStruct.f57306o = 2;
            de3.j jVar = (de3.j) bv4.n0.c(de3.j.class);
            String str = sendPatActionReportStruct.f57297f;
            String str2 = sendPatActionReportStruct.f57298g;
            ((ce3.l) jVar).getClass();
            String strSa = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).sa(str);
            String strMa = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).ma(str);
            String strSa2 = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).sa(str2);
            String strMa2 = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).ma(str2);
            sendPatActionReportStruct.f57309r = sendPatActionReportStruct.b("FromStatusID", strSa, true);
            sendPatActionReportStruct.f57311t = sendPatActionReportStruct.b("FromStatusIcon", strMa, true);
            sendPatActionReportStruct.f57310s = sendPatActionReportStruct.b("ToStatusID", strSa2, true);
            sendPatActionReportStruct.f57312u = sendPatActionReportStruct.b("ToStatusIcon", strMa2, true);
            sendPatActionReportStruct.k();
            sendPatActionReportStruct.o();
        }
    }
}
