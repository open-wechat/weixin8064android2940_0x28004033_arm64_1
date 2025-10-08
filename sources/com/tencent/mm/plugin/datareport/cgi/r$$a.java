package com.tencent.mm.plugin.datareport.cgi;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import rg0.j1;

/* loaded from: classes12.dex */
public final /* synthetic */ class r$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f91318d;

    public /* synthetic */ r$$a(r rVar) {
        this.f91318d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        a aVar;
        r rVar = this.f91318d;
        m2.j("MicroMsg.SDKCGIReport.ReportDataLogic", "check to send sending[%d] waiting[%d]", Integer.valueOf(rVar.f91316f.size()), Integer.valueOf(rVar.f91315e.size()));
        while (true) {
            boolean z16 = true;
            if (rVar.f91316f.size() >= 3) {
                return;
            }
            synchronized (rVar.f91314d) {
                qVar = rVar.f91315e.isEmpty() ? null : (q) rVar.f91315e.removeFirst();
            }
            if (qVar == null) {
                return;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = qVar.f91302d;
            if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                z16 = false;
            }
            if (z16) {
                m2.s("MicroMsg.SDKCGIReport.ReportDataLogic", "send data is null", null);
            } else {
                b bVar = rVar.f91312b;
                int i16 = qVar.f91299a;
                HashMap map = bVar.f91271a;
                if (map.containsKey(Integer.valueOf(i16))) {
                    aVar = (a) map.get(Integer.valueOf(i16));
                } else {
                    a aVar2 = new a(i16, 10072, "/cgi-bin/micromsg-bin/findersdkreport", 0);
                    map.put(Integer.valueOf(i16), aVar2);
                    aVar = aVar2;
                }
                p pVar = new p(aVar, qVar);
                rVar.f91316f.add(pVar);
                int i17 = pVar.f91293e.f91268b;
                HashSet hashSet = rVar.f91313c;
                if (!hashSet.contains(Integer.valueOf(i17))) {
                    m2.j("MicroMsg.SDKCGIReport.ReportDataLogic", "add scene end [%d] already[%s]", Integer.valueOf(i17), hashSet);
                    j1.d().a(i17, rVar.f91317g);
                    hashSet.add(Integer.valueOf(i17));
                }
                if (!j1.d().h(pVar, 0)) {
                    pVar.f91296h = 9999;
                    rVar.a(pVar);
                }
            }
        }
    }
}
