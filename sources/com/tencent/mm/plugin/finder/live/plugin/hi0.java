package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class hi0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f106890d;

    public hi0(View view) {
        this.f106890d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f106890d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$autoHideTipTask$2$1$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRActionTipsLazyPlugin$autoHideTipTask$2$1$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
