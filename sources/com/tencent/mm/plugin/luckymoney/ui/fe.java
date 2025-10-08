package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class fe implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138272d;

    public fe(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138272d = luckyMoneyNewReceiveUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138272d;
        View view = luckyMoneyNewReceiveUI.C;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$renderEnvelopeDynamic$1$onAnimationStart$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$renderEnvelopeDynamic$1$onAnimationStart$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = luckyMoneyNewReceiveUI.C;
        if (view2 != null) {
            view2.postDelayed(new ee(luckyMoneyNewReceiveUI), 300L);
        }
    }
}
