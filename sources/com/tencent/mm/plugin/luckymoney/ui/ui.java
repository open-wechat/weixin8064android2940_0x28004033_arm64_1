package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class ui implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ vi f138889d;

    public ui(vi viVar) {
        this.f138889d = viVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        vi viVar = this.f138889d;
        View view = viVar.f138926e.C;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$21$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$21$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viVar.f138926e.C.postDelayed(new ti(this), 300L);
    }
}
