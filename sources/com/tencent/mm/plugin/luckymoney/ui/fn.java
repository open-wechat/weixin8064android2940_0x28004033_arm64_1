package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;

/* loaded from: classes10.dex */
public class fn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f138284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gn f138285e;

    public fn(gn gnVar, boolean z16) {
        this.f138285e = gnVar;
        this.f138284d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gn gnVar = this.f138285e;
        gnVar.f138335b.K.setVisibility(8);
        Dialog dialog = gnVar.f138335b.M.C;
        if (dialog != null && dialog.isShowing()) {
            gnVar.f138335b.M.C.dismiss();
        }
        em3 em3Var = gnVar.f138334a;
        if (em3Var.f398301i == 1 || em3Var.f398305p == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "envelope has expired do nothing", null);
            return;
        }
        hn hnVar = gnVar.f138335b;
        if (hnVar.f138369e == 1) {
            View view = hnVar.D;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f138284d) {
            View view2 = hnVar.D;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = hnVar.D;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        gnVar.f138335b.E.setVisibility(0);
        gnVar.f138335b.F.setVisibility(8);
        gnVar.f138335b.G.setVisibility(0);
    }
}
