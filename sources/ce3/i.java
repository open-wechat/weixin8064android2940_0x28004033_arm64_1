package ce3;

import android.os.Message;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SendPatActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import rg0.j1;
import sn0.g0;
import v55.s0;
import wq4.rt4;
import wq4.st4;

/* loaded from: classes7.dex */
public class i implements n3 {

    /* renamed from: d */
    public final /* synthetic */ l f23246d;

    public i(l lVar) {
        this.f23246d = lVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        i8 i8VarCh;
        rt4 rt4VarE;
        st4 st4VarYa;
        if (message.what == 291) {
            fe3.c cVar = (fe3.c) message.obj;
            Pair pair = cVar.f228415e;
            m2.j("MicroMsg.PatMsgExtension", "send pat msg, msgId:%d, createTime:%d scene:%d, talker:%s, patUser:%s", pair.first, pair.second, Integer.valueOf(cVar.f228412b), cVar.f228413c, cVar.f228414d);
            int i16 = cVar.f228412b;
            Pair pair2 = cVar.f228415e;
            boolean z16 = cVar.f228416f;
            String str = cVar.f228413c;
            l lVar = this.f23246d;
            lVar.getClass();
            m2.j("MicroMsg.PatMsgExtension", "send pat, scene %d, msg (%d,%d)", Integer.valueOf(i16), pair2.first, pair2.second);
            if (((r) n0.c(r.class)).ga() && (i8VarCh = g0.ch(str, ((Long) pair2.first).longValue())) != null && i8VarCh.getMsgId() == ((Long) pair2.first).longValue() && (st4VarYa = lVar.ya((rt4VarE = s0.e(i8VarCh.j())), ((Long) pair2.second).longValue())) != null) {
                if (lVar.aa(i16, rt4VarE.f409276d, st4VarYa.f410154e)) {
                    SendPatActionReportStruct sendPatActionReportStruct = new SendPatActionReportStruct();
                    sendPatActionReportStruct.f57295d = i16;
                    if (d3.A4(rt4VarE.f409276d)) {
                        sendPatActionReportStruct.f57299h = sendPatActionReportStruct.b("ChatroomName", rt4VarE.f409276d, true);
                    }
                    sendPatActionReportStruct.f57301j = ((Long) pair2.second).longValue() - ((l) ((de3.j) n0.c(de3.j.class))).sa(rt4VarE.f409276d, pair2);
                    sendPatActionReportStruct.f57303l = lVar.Na(rt4VarE.f409276d, pair2) ? 1 : 0;
                    sendPatActionReportStruct.f57304m = lVar.Ba(rt4VarE, ((Long) pair2.second).longValue()) + 1;
                    sendPatActionReportStruct.f57297f = sendPatActionReportStruct.b("Username", st4VarYa.f410153d, true);
                    sendPatActionReportStruct.f57298g = sendPatActionReportStruct.b("PattedUserName", st4VarYa.f410154e, true);
                    sendPatActionReportStruct.f57296e = st4VarYa.f410156g;
                    sendPatActionReportStruct.f57305n = sendPatActionReportStruct.b("PatSuffix", p.a(st4VarYa.f410154e), true);
                    sendPatActionReportStruct.f57308q = z16 ? 1 : 0;
                    fe3.b bVar = new fe3.b(pair2, rt4VarE.f409276d, st4VarYa.f410154e, 0);
                    bVar.f228410g = sendPatActionReportStruct;
                    j1.d().g(bVar);
                } else {
                    m2.s("MicroMsg.PatMsgExtension", "cannot pat, scene %d, talker %s, patUser %s", Integer.valueOf(i16), rt4VarE.f409276d, st4VarYa.f410154e);
                }
            }
        }
        return false;
    }
}
