package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class si implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ vi f138810d;

    public si(vi viVar) {
        this.f138810d = viVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        vi viVar = this.f138810d;
        View view = viVar.f138926e.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$21$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$21$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viVar.f138926e.f137824w.setBackgroundResource(R.color.a9e);
        viVar.f138926e.f137829y.setVisibility(4);
        viVar.f138926e.f137832z.setVisibility(4);
    }
}
