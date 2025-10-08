package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class lm implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f138543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ em3 f138544b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hn f138545c;

    public lm(hn hnVar, long j16, em3 em3Var) {
        this.f138545c = hnVar;
        this.f138543a = j16;
        this.f138544b = em3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f138543a;
        boolean z16 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
        em3 em3Var = this.f138544b;
        hn hnVar = this.f138545c;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "downloadComplete success\uff0cfile path: %s", str);
            hnVar.f138377p = false;
            if (hnVar.f138369e == 1) {
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.g(1, str, hnVar.f138374m, true);
            } else {
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.g(1, str, hnVar.f138374m, hnVar.itemView.isSelected());
            }
            fm3 fm3Var = em3Var.f398299g;
            if (fm3Var != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.f399184x, 1, 5, Long.valueOf(jCurrentTimeMillis));
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
        View view = hnVar.f138373i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$13", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$13", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fm3 fm3Var2 = em3Var.f398299g;
        if (fm3Var2 != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var2.f399184x, 2, 5, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
