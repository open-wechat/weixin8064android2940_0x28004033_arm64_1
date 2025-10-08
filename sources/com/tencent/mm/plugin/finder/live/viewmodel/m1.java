package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f110788d;

    public m1(n1 n1Var) {
        this.f110788d = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        n1 n1Var = this.f110788d;
        View view = n1Var.f110812f;
        if (view == null) {
            kotlin.jvm.internal.o.o("viewRoot");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLivePromoteUIC", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLivePromoteUIC", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rc2.f0 f0Var = n1Var.f110811e;
        if (f0Var != null) {
            f0Var.a0();
        } else {
            kotlin.jvm.internal.o.o("view");
            throw null;
        }
    }
}
