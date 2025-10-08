package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class yj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ak f139070d;

    public yj(ak akVar) {
        this.f139070d = akVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f139070d.f138057n;
        if (view == null) {
            kotlin.jvm.internal.o.o("containerView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationDefaultUIC$initUIC$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationDefaultUIC$initUIC$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
