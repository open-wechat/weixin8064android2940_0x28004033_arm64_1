package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ll implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wl f112429d;

    public ll(wl wlVar) {
        this.f112429d = wlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f112429d.f113536e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
