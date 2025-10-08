package ge3;

import android.util.Pair;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.RevokePatActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SendPatActionReportStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import nt0.w1;
import r53.i3;
import rg0.j1;
import sn0.g0;
import tw4.t4;
import v55.s0;
import wq4.rt4;
import wq4.st4;

/* loaded from: classes7.dex */
public class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pair f237787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f237788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f237789f;

    public i(j jVar, Pair pair, String str) {
        this.f237789f = jVar;
        this.f237787d = pair;
        this.f237788e = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 548) {
            this.f237789f.getClass();
            Pair pair = this.f237787d;
            rt4 rt4VarE = s0.e(g0.ch(this.f237788e, ((Long) pair.first).longValue()).j());
            st4 st4VarYa = ((ce3.l) ((de3.j) n0.c(de3.j.class))).ya(rt4VarE, ((Long) pair.second).longValue());
            if (st4VarYa != null) {
                if (st4VarYa.f410158i != 0) {
                    RevokePatActionReportStruct revokePatActionReportStruct = new RevokePatActionReportStruct();
                    revokePatActionReportStruct.f57089e = st4VarYa.f410156g;
                    revokePatActionReportStruct.f57090f = System.currentTimeMillis();
                    revokePatActionReportStruct.f57091g = revokePatActionReportStruct.b("UserName", st4VarYa.f410153d, true);
                    revokePatActionReportStruct.f57092h = revokePatActionReportStruct.b("PattedUserName", st4VarYa.f410154e, true);
                    revokePatActionReportStruct.f57093i = revokePatActionReportStruct.b("PatSuffix", ce3.p.a(st4VarYa.f410154e), true);
                    if (d3.A4(rt4VarE.f409276d)) {
                        revokePatActionReportStruct.f57094j = revokePatActionReportStruct.b("ChatRoomName", rt4VarE.f409276d, true);
                    }
                    revokePatActionReportStruct.f57095k = 2;
                    revokePatActionReportStruct.f57097m = 2;
                    revokePatActionReportStruct.k();
                    revokePatActionReportStruct.o();
                    return;
                }
                SendPatActionReportStruct sendPatActionReportStruct = new SendPatActionReportStruct();
                if (d3.A4(rt4VarE.f409276d)) {
                    sendPatActionReportStruct.f57299h = sendPatActionReportStruct.b("ChatroomName", rt4VarE.f409276d, true);
                }
                sendPatActionReportStruct.f57301j = ((Long) pair.second).longValue() - ((ce3.l) ((de3.j) n0.c(de3.j.class))).sa(rt4VarE.f409276d, pair);
                sendPatActionReportStruct.f57303l = ((Long) pair.second).longValue() <= ((u1) ((i3) j1.s(i3.class))).Ka().I3(rt4VarE.f409276d) ? 1 : 0;
                sendPatActionReportStruct.f57304m = ((ce3.l) ((de3.j) n0.c(de3.j.class))).Ba(rt4VarE, ((Long) pair.second).longValue()) + 1;
                sendPatActionReportStruct.f57297f = sendPatActionReportStruct.b("Username", w1.s(), true);
                sendPatActionReportStruct.f57298g = sendPatActionReportStruct.b("PattedUserName", rt4VarE.f409276d, true);
                sendPatActionReportStruct.f57296e = st4VarYa.f410156g;
                sendPatActionReportStruct.f57305n = sendPatActionReportStruct.b("PatSuffix", ce3.p.a(st4VarYa.f410154e), true);
                sendPatActionReportStruct.f57306o = 2;
                sendPatActionReportStruct.f57307p = 2;
                ce3.l.ma(sendPatActionReportStruct);
                sendPatActionReportStruct.k();
                sendPatActionReportStruct.o();
            }
        }
    }
}
