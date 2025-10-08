package com.tencent.mm.plugin.luckymoney.model;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class t1 implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136900a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f136901b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashSet f136902c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f136903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f136904e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em3 f136905f;

    public t1(r2 r2Var, ListScrollPAGView listScrollPAGView, long j16, HashSet hashSet, View view, ImageView imageView, em3 em3Var) {
        this.f136900a = listScrollPAGView;
        this.f136901b = j16;
        this.f136902c = hashSet;
        this.f136903d = view;
        this.f136904e = imageView;
        this.f136905f = em3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        boolean z16 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
        em3 em3Var = this.f136905f;
        ImageView imageView = this.f136904e;
        ListScrollPAGView listScrollPAGView = this.f136900a;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            int iIntValue = ((Integer) listScrollPAGView.getTag(R.id.f42165j10)).intValue();
            long j16 = this.f136901b;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "loadBubblePagView downloadComplete success\uff0cid: %s\uff0cfile path: %s, status\uff1a%s\uff0chasplay\uff1a%s", Long.valueOf(j16), str, Integer.valueOf(iIntValue), Boolean.valueOf(this.f136902c.contains(Long.valueOf(j16))));
            if (iIntValue == 1) {
                d3.f136561a.f(0, str, listScrollPAGView);
                View view = this.f136903d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$18", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$18", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                imageView.setVisibility(8);
                fm3 fm3Var = em3Var.f398299g;
                if (fm3Var != null) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.f399183w, 1, 1);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
            View view2 = this.f136903d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$18", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$18", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            fm3 fm3Var2 = em3Var.f398299g;
            if (fm3Var2 != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var2.f399183w, 2, 1);
            }
        }
        listScrollPAGView.setTag(R.id.f42165j10, 0);
    }
}
