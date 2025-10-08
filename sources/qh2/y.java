package qh2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.o2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.al2;
import wq4.do2;
import wq4.hu;
import wq4.zx0;

/* loaded from: classes9.dex */
public final class y extends o2 {
    public y() {
        LinkedList linkedList = new LinkedList();
        al2 al2Var = new al2();
        al2Var.set(5, 135);
        super(linkedList, al2Var);
    }

    @Override // g32.o2
    public LinkedList A() {
        a aVar;
        LinkedList linkedList = new LinkedList();
        d dVar = d.f337028a;
        StringBuilder sb6 = new StringBuilder("getStatsReportFluencyInfo reportedDataSize: ");
        HashSet hashSet = d.f337035h;
        sb6.append(hashSet.size());
        Integer num = null;
        m2.j("FinderLiveNewSquareReporter", sb6.toString(), null);
        LinkedList linkedList2 = new LinkedList();
        synchronized (hashSet) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                zx0 zx0Var = new zx0();
                zx0Var.set(0, 3);
                zx0Var.set(2, Integer.valueOf(aVar2.f337012k));
                zx0Var.set(4, Integer.valueOf((int) aVar2.f337017p));
                zx0Var.set(13, Integer.valueOf(aVar2.f337006e));
                zx0Var.set(5, Integer.valueOf((int) aVar2.f337018q));
                zx0Var.set(9, Integer.valueOf((int) aVar2.f337020s));
                zx0Var.set(6, Integer.valueOf((int) aVar2.f337019r));
                zx0Var.set(11, Integer.valueOf(aVar2.f337014m));
                int i16 = (int) (aVar2.f337010i - aVar2.f337002a);
                if (i16 < 1) {
                    i16 = 1;
                }
                zx0Var.set(14, Integer.valueOf(i16));
                Integer numValueOf = Integer.valueOf((int) (aVar2.f337010i - d.f337036i));
                if (!Boolean.valueOf(numValueOf.intValue() > 0).booleanValue()) {
                    numValueOf = num;
                }
                zx0Var.set(15, Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 1));
                zx0Var.set(10, aVar2.f337011j);
                hu huVar = aVar2.f337022u;
                if (huVar != null) {
                    aVar = aVar2;
                    zx0Var.set(16, Long.valueOf(huVar.f401048q));
                    zx0Var.set(17, Long.valueOf(huVar.f401038d));
                    zx0Var.set(18, Long.valueOf(huVar.f401039e));
                    zx0Var.set(19, Long.valueOf(huVar.f401040f));
                    zx0Var.set(20, Long.valueOf(huVar.f401041g));
                    zx0Var.set(21, Long.valueOf(huVar.f401042h));
                    zx0Var.set(22, Long.valueOf(huVar.f401044m));
                    zx0Var.set(23, Long.valueOf(huVar.f401045n));
                } else {
                    aVar = aVar2;
                }
                linkedList2.add(zx0Var);
                a aVar3 = aVar;
                ah0.v.J(null, new c(aVar3));
                m2.j("FinderLiveNewSquareReporter", "getStatsReportFluencyInfo real report: \npullType = " + aVar3.f337012k + ", \ncommentScene = " + aVar3.f337014m + ", \nglobalInitCost = " + zx0Var.getInteger(4) + ",\ncgiType = " + aVar3.f337006e + "\ncgiCost = " + aVar3.f337018q + ",\ndbCost = " + aVar3.f337020s + ",\nshouUICost = " + aVar3.f337019r + ",\nloadingTimeCost = " + zx0Var.getInteger(15) + ",\ntotalTimeCost = " + zx0Var.getInteger(14) + ",\ndebugMessage = " + aVar3.f337011j + ",\nisFromClick = " + d.f337031d + ",\ntabName = " + aVar3.f337016o + ",\nstart_time = " + zx0Var.getLong(16) + "\nstart_connect_time = " + zx0Var.getLong(17) + "\nconnect_successful_time = " + zx0Var.getLong(18) + "\nstart_tls_handshake_time = " + zx0Var.getLong(19) + "\ntls_handshake_successful_time = " + zx0Var.getLong(20) + "\nstart_send_packet_time = " + zx0Var.getLong(21) + "\nstart_read_packet_time = " + zx0Var.getLong(22) + "\nread_packet_finished_time = " + zx0Var.getLong(23), null);
                num = null;
            }
            d.f337035h.clear();
        }
        linkedList.addAll(linkedList2);
        return linkedList;
    }

    @Override // g32.o2, qp2.j
    /* renamed from: B */
    public void z(int i16, int i17, String str, do2 resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.NewSquareLiveCgiStatusReport", "onCgiEnd errType: " + i16 + " errCode: " + i17 + " errMsg: " + str, null);
    }
}
