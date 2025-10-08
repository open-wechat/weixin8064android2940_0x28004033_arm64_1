package com.tencent.mm.plugin.luckymoney.model;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class x1 implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136976a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f136977b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashSet f136978c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f136979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ em3 f136980e;

    public x1(r2 r2Var, ListScrollPAGView listScrollPAGView, long j16, HashSet hashSet, View view, em3 em3Var) {
        this.f136976a = listScrollPAGView;
        this.f136977b = j16;
        this.f136978c = hashSet;
        this.f136979d = view;
        this.f136980e = em3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        boolean z16 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
        em3 em3Var = this.f136980e;
        ListScrollPAGView listScrollPAGView = this.f136976a;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            int iIntValue = ((Integer) listScrollPAGView.getTag(R.id.qus)).intValue();
            long j16 = this.f136977b;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[loadBubbleAtmospherePagView] downloadComplete success\uff0cid: %s\uff0cfile path: %s, status\uff1a%s\uff0chasplay\uff1a%s", Long.valueOf(j16), str, Integer.valueOf(iIntValue), Boolean.valueOf(this.f136978c.contains(Long.valueOf(j16))));
            if (iIntValue == 1) {
                d3.f136561a.f(9, str, listScrollPAGView);
                View view = this.f136979d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$20", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$20", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                fm3 fm3Var = em3Var.f398299g;
                if (fm3Var != null) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.E, 1, 1);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[loadBubbleAtmospherePagView] failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
            View view2 = this.f136979d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$20", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$20", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fm3 fm3Var2 = em3Var.f398299g;
            if (fm3Var2 != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var2.E, 2, 1);
            }
        }
        listScrollPAGView.setTag(R.id.qus, 0);
    }
}
