package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class gd implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f138314a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f138315b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f138316c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em3 f138317d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f138318e;

    public gd(long j16, View view, View view2, em3 em3Var, MMPAGView mMPAGView) {
        this.f138314a = j16;
        this.f138315b = view;
        this.f138316c = view2;
        this.f138317d = em3Var;
        this.f138318e = mMPAGView;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 result) {
        kotlin.jvm.internal.o.g(result, "result");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f138314a;
        if (result instanceof com.tencent.mm.wallet_core.model.r1) {
            String str = ((com.tencent.mm.wallet_core.model.r1) result).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "downloadComplete success\uff0cfile path: %s", str);
            View view = this.f138315b;
            if (view != null) {
                view.postDelayed(new fd(str, this.f138318e, this.f138317d, jCurrentTimeMillis), 150L);
                return;
            }
            return;
        }
        com.tencent.mm.wallet_core.model.q1 q1Var = result instanceof com.tencent.mm.wallet_core.model.q1 ? (com.tencent.mm.wallet_core.model.q1) result : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "downloadComplete failed\uff0cerrorCode: %s", q1Var != null ? Integer.valueOf(q1Var.f200628a) : null);
        View view2 = this.f138316c;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion$renderEnvelopeDynamicStatic$2", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$Companion$renderEnvelopeDynamicStatic$2", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        fm3 fm3Var = this.f138317d.f398299g;
        objArr[0] = fm3Var != null ? fm3Var.f399184x : null;
        objArr[1] = 2;
        objArr[2] = 2;
        objArr[3] = Long.valueOf(jCurrentTimeMillis);
        g0Var.c(28153, objArr);
    }
}
