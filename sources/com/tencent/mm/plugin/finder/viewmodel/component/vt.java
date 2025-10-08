package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class vt implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f128133e;

    public vt(c75.s0 s0Var, int i16) {
        this.f128132d = s0Var;
        this.f128133e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerViewL = this.f128132d.l();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f128133e));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerViewL, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerViewL.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerViewL, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
