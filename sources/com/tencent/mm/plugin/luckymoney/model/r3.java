package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class r3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f136856d;

    public r3(t3 t3Var, CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f136856d = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = this.f136856d;
        if (x8.K0(checkResUpdateCacheFileEvent.f51400g.f214048c)) {
            return;
        }
        if (r4.i(checkResUpdateCacheFileEvent.f51400g.f214048c, r4.e())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "luckyMoney new year resource file update succ", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 22);
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "luckyMoney new year resource file update fail", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 23);
            z16 = false;
        }
        rw.r rVar = (rw.r) bv4.n0.c(rw.r.class);
        dl.s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        ((qw.a) rVar).ya(s2Var.f214046a, s2Var.f214047b, s2Var.f214049d, z16);
    }
}
