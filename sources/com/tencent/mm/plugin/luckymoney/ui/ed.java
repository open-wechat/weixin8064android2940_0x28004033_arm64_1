package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class ed implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f138218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f138219b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ em3 f138220c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f138221d;

    public ed(long j16, View view, em3 em3Var, MMPAGView mMPAGView) {
        this.f138218a = j16;
        this.f138219b = view;
        this.f138220c = em3Var;
        this.f138221d = mMPAGView;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 result) {
        kotlin.jvm.internal.o.g(result, "result");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f138218a;
        boolean z16 = result instanceof com.tencent.mm.wallet_core.model.r1;
        View view = this.f138219b;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) result).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "downloadComplete success\uff0cfile path: %s", str);
            if (view != null) {
                view.postDelayed(new dd(str, this.f138221d, this.f138220c, jCurrentTimeMillis), 170L);
                return;
            }
            return;
        }
        com.tencent.mm.wallet_core.model.q1 q1Var = result instanceof com.tencent.mm.wallet_core.model.q1 ? (com.tencent.mm.wallet_core.model.q1) result : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "downloadComplete failed\uff0cerrorCode: %s", q1Var != null ? Integer.valueOf(q1Var.f200628a) : null);
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion$renderEnvelopeDynamicStatic$1", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion$renderEnvelopeDynamicStatic$1", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        fm3 fm3Var = this.f138220c.f398299g;
        objArr[0] = fm3Var != null ? fm3Var.f399184x : null;
        objArr[1] = 2;
        objArr[2] = 2;
        objArr[3] = Long.valueOf(jCurrentTimeMillis);
        g0Var.c(28153, objArr);
    }
}
