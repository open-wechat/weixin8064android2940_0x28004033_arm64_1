package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k2 f110640d;

    public f2(k2 k2Var) {
        this.f110640d = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f110640d.f110724g;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameProtocolUIC$hide$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameProtocolUIC$hide$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
