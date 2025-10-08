package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class li0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f107334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ni0 f107335e;

    public li0(View view, ni0 ni0Var) {
        this.f107334d = view;
        this.f107335e = ni0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ni0 ni0Var = this.f107335e;
        View view = this.f107334d;
        view.setTranslationY(com.tencent.mm.ui.nk.b(ni0Var.f3734d.getContext()).y / 2.0f);
        View view2 = this.f107334d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$showVrTip$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$showVrTip$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f107334d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$showVrTip$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$showVrTip$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.postDelayed((Runnable) ((oh5.n) ni0Var.f107572q).getValue(), 8000L);
    }
}
