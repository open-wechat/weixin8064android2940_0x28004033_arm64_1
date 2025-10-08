package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ki0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f107186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ni0 f107187e;

    public ki0(View view, ni0 ni0Var) {
        this.f107186d = view;
        this.f107187e = ni0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yh0.a aVarQ;
        View view = this.f107186d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$hideVrTip$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$hideVrTip$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h90 h90Var = (h90) this.f107187e.W0(h90.class);
        xh0.w wVarY1 = h90Var != null ? h90Var.y1() : null;
        yh0.c cVar = wVarY1 instanceof yh0.c ? (yh0.c) wVarY1 : null;
        if (cVar == null || (aVarQ = cVar.Q()) == null) {
            return;
        }
        ((yh0.b) aVarQ).v(false);
    }
}
