package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mm.plugin.luckymoney.model.d3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.q1;
import com.tencent.mm.wallet_core.model.r1;
import com.tencent.mm.wallet_core.model.s1;
import com.tencent.mm.wallet_core.model.y1;

/* loaded from: classes10.dex */
public class r implements y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f137215a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137216b;

    public r(EnvelopeAppBarLayout envelopeAppBarLayout, long j16) {
        this.f137216b = envelopeAppBarLayout;
        this.f137215a = j16;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(s1 s1Var) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f137215a;
        boolean z16 = s1Var instanceof r1;
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137216b;
        if (!z16) {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((q1) s1Var).f200628a));
            envelopeAppBarLayout.f137092t.setVisibility(8);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, envelopeAppBarLayout.B1, 2, 3, Long.valueOf(jCurrentTimeMillis));
        } else {
            String str = ((r1) s1Var).f200630a;
            m2.j("MicroMsg.EnvelopeAppBarLayout", "downloadComplete success\uff0cfile path: %s", str);
            d3.f136561a.h(2, str, envelopeAppBarLayout.f137092t);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, envelopeAppBarLayout.B1, 1, 3, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
