package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;

/* loaded from: classes10.dex */
public class o5 implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f138623a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ em3 f138624b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f138625c;

    public o5(q5 q5Var, ListScrollPAGView listScrollPAGView, em3 em3Var, View view) {
        this.f138623a = listScrollPAGView;
        this.f138624b = em3Var;
        this.f138625c = view;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        boolean z16 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
        em3 em3Var = this.f138624b;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "downloadComplete success\uff0cfile path: %s", str);
            com.tencent.mm.plugin.luckymoney.model.d3.f136561a.f(1, str, this.f138623a);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, em3Var.f398299g.f399184x, 1, 6);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
        View view = this.f138625c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$8", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$8", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, em3Var.f398299g.f399184x, 2, 6);
    }
}
