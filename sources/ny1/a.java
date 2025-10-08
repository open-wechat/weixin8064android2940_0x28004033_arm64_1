package ny1;

import com.tencent.mm.autogen.events.KvReportEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import de5.j;
import dl.ki;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import pw1.n;
import rg0.j1;
import uw1.l;

/* loaded from: classes8.dex */
public class a implements j {

    /* renamed from: d */
    public final /* synthetic */ KvReportEvent f315308d;

    /* renamed from: e */
    public final /* synthetic */ b f315309e;

    public a(b bVar, KvReportEvent kvReportEvent) {
        this.f315309e = bVar;
        this.f315308d = kvReportEvent;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "callbackOfKvReportEvent_tasks";
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map;
        boolean z16;
        l lVar = kw1.f.fa().f294348d;
        KvReportEvent kvReportEvent = this.f315308d;
        ki kiVar = kvReportEvent.f51807g;
        String str = kiVar.f213419b;
        int i16 = (int) kiVar.f213418a;
        lVar.getClass();
        if (kw1.i.h()) {
            if (((HashMap) n.da().f331244f).containsKey(String.valueOf(i16))) {
                if (i16 <= 0 || ym5.l.e(str)) {
                    m2.e("EdgeComputingDataSourceService", "[EdgeComputingDataSourceService] sendKV data or reportID isEmpty!", null);
                } else {
                    kw1.i.a("EdgeComputingDataSourceService", "[EdgeComputingDataSourceService] sendKV reportID : " + i16 + ", data : " + str);
                    lVar.f376452b.post(new uw1.c(lVar, i16, System.currentTimeMillis(), str));
                }
            }
        }
        ki kiVar2 = kvReportEvent.f51807g;
        long j16 = kiVar2.f213418a;
        String str2 = kiVar2.f213419b;
        b bVar = this.f315309e;
        bVar.getClass();
        if (j16 != 11110 && j16 != 11108 && a3.q() && (!x8.K0(bVar.f315310d))) {
            i iVar = new i();
            iVar.f315327h = str2;
            iVar.f315324e = 10001;
            iVar.f315326g = (int) j16;
            j1.d().g(iVar);
        }
        long j17 = kiVar2.f213418a;
        String str3 = kiVar2.f213419b;
        if (!bVar.f315311e || (map = bVar.f315312f) == null) {
            return;
        }
        List linkedList = (List) map.get(j17 + "");
        if (linkedList == null) {
            linkedList = new LinkedList();
            z16 = false;
        } else {
            h hVar = (h) linkedList.get(linkedList.size() - 1);
            hVar.getClass();
            boolean z17 = x8.f182599a;
            boolean z18 = System.currentTimeMillis() - hVar.f315320b < 1000;
            if (z18) {
                hVar.f315322d = true;
            }
            z16 = z18;
        }
        boolean z19 = x8.f182599a;
        linkedList.add(0, new h(j17, str3, System.currentTimeMillis(), z16));
        map.put(j17 + "", linkedList);
    }
}
