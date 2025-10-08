package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class fb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138266d;

    public fb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138266d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138266d;
        View view = luckyMoneyNewPrepareUI.f137594v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$onActivityResult$1$onRealClick$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$onActivityResult$1$onRealClick$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        luckyMoneyNewPrepareUI.L6();
    }
}
