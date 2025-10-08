package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p4 f138559d;

    public m4(p4 p4Var) {
        this.f138559d = p4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p4 p4Var = this.f138559d;
        View view = p4Var.f138661e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$14$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$14$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        p4Var.f138661e.postDelayed(new l4(this), 100L);
    }
}
