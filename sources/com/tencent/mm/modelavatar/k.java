package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import rg0.j1;
import wq4.oh5;

/* loaded from: classes8.dex */
public class k implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public long f66354d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f66355e;

    public k(r rVar) {
        this.f66355e = rVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r rVar = this.f66355e;
        if (rVar.f66420d) {
            long j16 = this.f66354d;
            if (jCurrentTimeMillis - j16 > 60000) {
                m2.s("MicroMsg.AvatarService", "do scene TIMEOUT: %d", Long.valueOf(jCurrentTimeMillis - j16));
                rVar.f66420d = false;
            }
        }
        if (rVar.f66420d) {
            rVar.f66427n.c(1000L, 1000L);
            return false;
        }
        this.f66354d = jCurrentTimeMillis;
        rVar.f66420d = true;
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < 5 && rVar.f66423g.size() > 0; i16++) {
            String strE = ((q0) rVar.f66423g.pop()).e();
            if (strE == null) {
                strE = "";
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(138L, 42L, 1L, true);
            g0Var.c(14058, 100001, 42, "", 0, strE, "", -1, "", "", -1);
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = strE;
            oh5Var.f406578e = true;
            linkedList.add(oh5Var);
        }
        m2.j("MicroMsg.AvatarService", "To batch head img: %s", linkedList);
        j1.d().g(new s0(linkedList));
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.idkeyStat(138L, 44L, 1L, true);
        g0Var2.c(14058, 100001, 44, "", 0, "", "", -1, "", "", -1);
        return false;
    }
}
