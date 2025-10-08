package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ga0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ha0 f126443d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f126444e;

    /* renamed from: f */
    public final /* synthetic */ View f126445f;

    public ga0(ha0 ha0Var, c75.s0 s0Var, View view) {
        this.f126443d = ha0Var;
        this.f126444e = s0Var;
        this.f126445f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ha0 ha0Var = this.f126443d;
        c75.s0 s0Var = this.f126444e;
        ha0Var.N3(s0Var);
        View view = this.f126445f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem$showWithAnimation$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem$showWithAnimation$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f126445f;
        view2.animate().alpha(1.0f).setDuration(250L).setListener(new fa0(view2, ha0Var, s0Var)).start();
    }
}
