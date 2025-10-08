package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class bc implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f138107a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138108b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ em3 f138109c;

    public bc(long j16, LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI, em3 em3Var) {
        this.f138107a = j16;
        this.f138108b = luckyMoneyNewPrepareUI;
        this.f138109c = em3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 result) {
        kotlin.jvm.internal.o.g(result, "result");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f138107a;
        boolean z16 = result instanceof com.tencent.mm.wallet_core.model.r1;
        em3 em3Var = this.f138109c;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138108b;
        if (z16) {
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            String str2 = ((com.tencent.mm.wallet_core.model.r1) result).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "downloadComplete success\uff0cfile path: %s", str2);
            com.tencent.mm.plugin.luckymoney.model.d3.f136561a.h(3, str2, luckyMoneyNewPrepareUI.D);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[4];
            fm3 fm3Var = em3Var.f398299g;
            objArr[0] = fm3Var != null ? fm3Var.f399182v : null;
            objArr[1] = 1;
            objArr[2] = 4;
            objArr[3] = Long.valueOf(jCurrentTimeMillis);
            g0Var.c(28153, objArr);
            return;
        }
        com.tencent.mm.wallet_core.model.q1 q1Var = result instanceof com.tencent.mm.wallet_core.model.q1 ? (com.tencent.mm.wallet_core.model.q1) result : null;
        Integer numValueOf = q1Var != null ? Integer.valueOf(q1Var.f200628a) : null;
        String str3 = LuckyMoneyNewPrepareUI.f137548r2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "downloadComplete failed\uff0cerrorCode: %s", numValueOf);
        View view = luckyMoneyNewPrepareUI.C;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$renderEnvelopDynamic$3", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$renderEnvelopDynamic$3", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr2 = new Object[4];
        fm3 fm3Var2 = em3Var.f398299g;
        objArr2[0] = fm3Var2 != null ? fm3Var2.f399182v : null;
        objArr2[1] = 2;
        objArr2[2] = 4;
        objArr2[3] = Long.valueOf(jCurrentTimeMillis);
        g0Var2.c(28153, objArr2);
    }
}
