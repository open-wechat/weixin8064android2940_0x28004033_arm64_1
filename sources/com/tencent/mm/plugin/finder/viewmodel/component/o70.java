package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class o70 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f127266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f127267e;

    public o70(LinearLayoutManager linearLayoutManager, boolean z16) {
        this.f127266d = linearLayoutManager;
        this.f127267e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayoutManager linearLayoutManager = this.f127266d;
        if (linearLayoutManager != null) {
            int i16 = !this.f127267e ? 1 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC$onActionbarClick$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC$onActionbarClick$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
