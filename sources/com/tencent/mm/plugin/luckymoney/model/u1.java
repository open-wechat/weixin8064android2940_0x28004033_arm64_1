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
public class u1 implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136914a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f136915b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f136916c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f136917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f136918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em3 f136919f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HashSet f136920g;

    public u1(r2 r2Var, ListScrollPAGView listScrollPAGView, boolean z16, long j16, View view, ImageView imageView, em3 em3Var, HashSet hashSet) {
        this.f136914a = listScrollPAGView;
        this.f136915b = z16;
        this.f136916c = j16;
        this.f136917d = view;
        this.f136918e = imageView;
        this.f136919f = em3Var;
        this.f136920g = hashSet;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        boolean z16 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
        ImageView imageView = this.f136918e;
        ListScrollPAGView listScrollPAGView = this.f136914a;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            int iIntValue = ((Integer) listScrollPAGView.getTag(R.id.j0z)).intValue();
            boolean z17 = this.f136915b;
            Boolean boolValueOf = Boolean.valueOf(z17);
            Integer numValueOf = Integer.valueOf(iIntValue);
            long j16 = this.f136916c;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "setBubblePagView downloadComplete success\uff0cfile path: %s, needPlay\uff1a%s\uff0cstatus: %s\uff0cid:%s", str, boolValueOf, numValueOf, Long.valueOf(j16));
            if (iIntValue == 1) {
                if (z17) {
                    d3.f136561a.f(0, str, listScrollPAGView);
                    View view = this.f136917d;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$19", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$19", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setVisibility(8);
                    fm3 fm3Var = this.f136919f.f398299g;
                    if (fm3Var != null) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.f399183w, 1, 1);
                    }
                } else if (!this.f136920g.contains(Long.valueOf(j16))) {
                    listScrollPAGView.n();
                    listScrollPAGView.setPath(str);
                    listScrollPAGView.setProgress(0.0d);
                    View view2 = this.f136917d;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$19", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$19", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setVisibility(8);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
            View view3 = this.f136917d;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$19", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$19", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
        }
        listScrollPAGView.setTag(R.id.j0z, 0);
    }
}
