package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;

/* loaded from: classes10.dex */
public class yl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f139072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zl f139073e;

    public yl(zl zlVar, boolean z16) {
        this.f139073e = zlVar;
        this.f139072d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        zl zlVar = this.f139073e;
        zlVar.f139114b.f138074t.setVisibility(8);
        Dialog dialog = zlVar.f139114b.f138080z.C;
        if (dialog != null && dialog.isShowing()) {
            zlVar.f139114b.f138080z.C.dismiss();
        }
        em3 em3Var = zlVar.f139113a;
        if (em3Var.f398301i == 1 || em3Var.f398305p == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "envelope has expired do nothing", null);
            return;
        }
        if (this.f139072d) {
            View view = zlVar.f139114b.f138068n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = zlVar.f139114b.f138068n;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        zlVar.f139114b.f138069o.setVisibility(0);
        zlVar.f139114b.f138070p.setVisibility(8);
        zlVar.f139114b.f138071q.setVisibility(0);
    }
}
