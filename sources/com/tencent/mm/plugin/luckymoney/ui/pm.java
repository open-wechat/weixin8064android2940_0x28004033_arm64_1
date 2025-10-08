package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class pm implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f138691a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ em3 f138692b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hn f138693c;

    public pm(hn hnVar, long j16, em3 em3Var) {
        this.f138693c = hnVar;
        this.f138691a = j16;
        this.f138692b = em3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f138691a;
        boolean z16 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
        em3 em3Var = this.f138692b;
        hn hnVar = this.f138693c;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "downloadComplete success\uff0cfile path: %s", str);
            if (hnVar.f138369e == 1) {
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.g(1, str, hnVar.f138379r, true);
            } else {
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.g(1, str, hnVar.f138379r, hnVar.itemView.isSelected());
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, em3Var.f398299g.f399184x, 1, 5, Long.valueOf(jCurrentTimeMillis));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
        View view = hnVar.f138378q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$17", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$17", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fm3 fm3Var = em3Var.f398299g;
        if (fm3Var != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.f399184x, 2, 5, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
