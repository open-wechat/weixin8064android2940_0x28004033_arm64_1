package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class l4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m4 f138504d;

    public l4(m4 m4Var) {
        this.f138504d = m4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m4 m4Var = this.f138504d;
        View view = m4Var.f138559d.f138662f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$14$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$14$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m4Var.f138559d.f138663g.setVisibility(4);
        View view2 = m4Var.f138559d.f138664h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$14$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$14$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m4Var.f138559d.f138665i.setBackgroundResource(R.color.a9e);
    }
}
