package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class ik implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lk f138412a;

    public ik(lk lkVar) {
        this.f138412a = lkVar;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 result) {
        kotlin.jvm.internal.o.g(result, "result");
        boolean z16 = result instanceof com.tencent.mm.wallet_core.model.r1;
        lk lkVar = this.f138412a;
        if (z16) {
            String str = ((com.tencent.mm.wallet_core.model.r1) result).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "downloadComplete success\uff0cfile path: %s", str);
            View view = lkVar.f138536g;
            if (view != null) {
                view.postDelayed(new hk(str, lkVar), 170L);
                return;
            } else {
                kotlin.jvm.internal.o.o("pagWidgetLl");
                throw null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) result).f200628a));
        View view2 = lkVar.f138536g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("pagWidgetLl");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationEnvelopeDynamicUIC$renderEnvelopeDynamic$2", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationEnvelopeDynamicUIC$renderEnvelopeDynamic$2", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
