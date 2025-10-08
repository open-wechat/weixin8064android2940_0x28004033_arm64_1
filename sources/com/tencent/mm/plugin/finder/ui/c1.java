package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderBlackListUI f121295d;

    public c1(FinderBlackListUI finderBlackListUI) {
        this.f121295d = finderBlackListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f121295d.f120824x;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderBlackListUI$delayLoadingRunnable$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderBlackListUI$delayLoadingRunnable$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
