package gu;

import java.util.LinkedList;
import wq4.ba5;
import wq4.ca5;

/* loaded from: classes12.dex */
public final class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f255967d;

    public m0(h0 h0Var) {
        this.f255967d = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = r0.f256019a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        h0 h0Var = h0.f255935e;
        h0 h0Var2 = this.f255967d;
        if (h0Var2 != h0Var || Math.abs(jCurrentTimeMillis - r0.f256029k) >= 300000) {
            r0.f256029k = jCurrentTimeMillis;
            r0.f256028j.y("lastBoxExposeReaTimeReportTime", jCurrentTimeMillis);
            LinkedList linkedList = r0.f256026h;
            if (linkedList.isEmpty()) {
                return;
            }
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            ba5 ba5Var = new ba5();
            ba5Var.f395396d.addAll(linkedList);
            lVar.f66574a = ba5Var;
            lVar.f66575b = new ca5();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/service_reddot_report";
            lVar.f66577d = 27111;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceMainCellExposeHelper", "realtimeReport accType = " + h0Var2.f255938d + ", size = " + linkedList.size(), null);
            linkedList.clear();
            com.tencent.mm.modelbase.c3.d(oVarA, l0.f255962d, false);
        }
    }
}
