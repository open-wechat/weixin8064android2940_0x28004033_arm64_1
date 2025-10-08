package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.view.FinderLiveOverScrollRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: com.tencent.mm.plugin.finder.live.plugin.if, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Cif implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107000d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107001e;

    public Cif(vf vfVar, int i16) {
        this.f107000d = vfVar;
        this.f107001e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveOverScrollRecyclerView finderLiveOverScrollRecyclerViewB1 = this.f107000d.B1();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f107001e));
        Collections.reverse(arrayList);
        ie0.a.d(finderLiveOverScrollRecyclerViewB1, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$showStickTopTitleMsg$onTextClick$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        finderLiveOverScrollRecyclerViewB1.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(finderLiveOverScrollRecyclerViewB1, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$showStickTopTitleMsg$onTextClick$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
