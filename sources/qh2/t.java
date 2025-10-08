package qh2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.o2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.do2;
import wq4.hu;
import wq4.zx0;

/* loaded from: classes9.dex */
public final class t extends o2 {
    public t() {
        super(new LinkedList(), null);
    }

    @Override // g32.o2
    public LinkedList A() {
        LinkedList linkedList = new LinkedList();
        s sVar = s.f337091a;
        LinkedList linkedList2 = new LinkedList();
        HashSet hashSet = s.f337098h;
        synchronized (hashSet) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                q qVar = (q) it.next();
                zx0 zx0Var = new zx0();
                zx0Var.set(0, 3);
                zx0Var.set(2, Integer.valueOf(qVar.f337080i));
                zx0Var.set(4, Integer.valueOf((int) qVar.f337083l));
                zx0Var.set(5, Integer.valueOf((int) qVar.f337084m));
                zx0Var.set(9, Integer.valueOf((int) qVar.f337086o));
                zx0Var.set(6, Integer.valueOf((int) qVar.f337085n));
                zx0Var.set(10, qVar.f337079h);
                hu huVar = qVar.f337089r;
                if (huVar != null) {
                    zx0Var.set(16, Long.valueOf(huVar.f401048q));
                    zx0Var.set(17, Long.valueOf(huVar.f401038d));
                    zx0Var.set(18, Long.valueOf(huVar.f401039e));
                    zx0Var.set(19, Long.valueOf(huVar.f401040f));
                    zx0Var.set(20, Long.valueOf(huVar.f401041g));
                    zx0Var.set(21, Long.valueOf(huVar.f401042h));
                    zx0Var.set(22, Long.valueOf(huVar.f401044m));
                    zx0Var.set(23, Long.valueOf(huVar.f401045n));
                }
                linkedList2.add(zx0Var);
                ah0.v.J(null, new r(qVar));
                m2.j("FinderNearbyLiveLoadingReporter", "getStatsReportFluencyInfo real report: \npullType = " + qVar.f337080i + ", \nenterCost = " + qVar.f337083l + ", \ncgiCost = " + qVar.f337084m + ",\ndbCost = " + qVar.f337086o + ",\ndebugMessage = " + qVar.f337079h + ",\nisFromClick = " + s.f337094d + ",\ntabName = " + qVar.f337082k + ",\nstart_time = " + zx0Var.getLong(16) + "\nstart_connect_time = " + zx0Var.getLong(17) + "\nconnect_successful_time = " + zx0Var.getLong(18) + "\nstart_tls_handshake_time = " + zx0Var.getLong(19) + "\ntls_handshake_successful_time = " + zx0Var.getLong(20) + "\nstart_send_packet_time = " + zx0Var.getLong(21) + "\nstart_read_packet_time = " + zx0Var.getLong(22) + "\nread_packet_finished_time = " + zx0Var.getLong(23), null);
            }
            s.f337098h.clear();
        }
        linkedList.addAll(linkedList2);
        return linkedList;
    }

    @Override // g32.o2, qp2.j
    /* renamed from: B */
    public void z(int i16, int i17, String str, do2 resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.NearbyLiveCgiStatusReport", "onCgiEnd errType: " + i16 + " errCode: " + i17 + " errMsg: " + str, null);
    }
}
