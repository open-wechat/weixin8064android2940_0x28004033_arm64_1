package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;

/* loaded from: classes10.dex */
public class zi implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a */
    public final /* synthetic */ long f139105a;

    /* renamed from: b */
    public final /* synthetic */ View f139106b;

    /* renamed from: c */
    public final /* synthetic */ MMPAGView f139107c;

    /* renamed from: d */
    public final /* synthetic */ em3 f139108d;

    /* renamed from: e */
    public final /* synthetic */ View f139109e;

    public zi(long j16, View view, MMPAGView mMPAGView, em3 em3Var, View view2) {
        this.f139105a = j16;
        this.f139106b = view;
        this.f139107c = mMPAGView;
        this.f139108d = em3Var;
        this.f139109e = view2;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f139105a;
        if (s1Var instanceof com.tencent.mm.wallet_core.model.r1) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "downloadComplete success\uff0cfile path: %s", str);
            this.f139106b.postDelayed(new yi(this, str, jCurrentTimeMillis), 150L);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
        View view = this.f139109e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$23", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$23", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, this.f139108d.f398299g.f399184x, 2, 2, Long.valueOf(jCurrentTimeMillis));
    }
}
