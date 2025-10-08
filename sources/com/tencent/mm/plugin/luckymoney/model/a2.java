package com.tencent.mm.plugin.luckymoney.model;

import android.view.View;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class a2 implements com.tencent.mm.wallet_core.model.y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f136495a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f136496b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f136497c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f136498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em3 f136500f;

    public a2(r2 r2Var, long j16, View view, View view2, int i16, ListScrollPAGView listScrollPAGView, em3 em3Var) {
        this.f136495a = j16;
        this.f136496b = view;
        this.f136497c = view2;
        this.f136498d = i16;
        this.f136499e = listScrollPAGView;
        this.f136500f = em3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.y1
    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
        fm3 fm3Var;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f136495a;
        if (s1Var instanceof com.tencent.mm.wallet_core.model.r1) {
            String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[renderEnvelopeCoverAtmosphereDynamic] downloadComplete success\uff0cfile path: %s", str);
            this.f136496b.postDelayed(new z1(this, str, jCurrentTimeMillis), 300L);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[renderEnvelopeCoverAtmosphereDynamic] downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
        View view = this.f136497c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$22", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$22", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        em3 em3Var = this.f136500f;
        if (em3Var == null || (fm3Var = em3Var.f398299g) == null) {
            return;
        }
        int i16 = this.f136498d;
        if (i16 == 11) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.G, 2, 8, Long.valueOf(jCurrentTimeMillis));
        } else if (i16 == 10) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.F, 2, 7, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
