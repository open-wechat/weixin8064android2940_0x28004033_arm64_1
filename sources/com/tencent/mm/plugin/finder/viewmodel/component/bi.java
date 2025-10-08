package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class bi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f125864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di f125865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f125866f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f125867g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f125868h;

    public bi(int i16, di diVar, RecyclerView recyclerView, int i17, kotlin.jvm.internal.h0 h0Var) {
        this.f125864d = i16;
        this.f125865e = diVar;
        this.f125866f = recyclerView;
        this.f125867g = i17;
        this.f125868h = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = this.f125868h;
        RecyclerView recyclerView = this.f125866f;
        int i16 = this.f125864d;
        if (i16 <= 0) {
            ym2.b0 b0Var = (ym2.b0) h0Var.f292782d;
            if (b0Var != null) {
                b0Var.o("FinderHDRVideoOrientationUIC", false, true);
            }
        } else if (this.f125865e.f126124x) {
            RecyclerView recyclerView2 = this.f125866f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$resetToPortrait$3$2", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView2.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$resetToPortrait$3$2", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        } else {
            recyclerView.e1();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(this.f125867g));
                arrayList2.add(Integer.valueOf(i16));
                Collections.reverse(arrayList2);
                ie0.a.d(linearLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$resetToPortrait$3$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$resetToPortrait$3$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
            recyclerView.postDelayed(new zh(h0Var), 500L);
        }
        recyclerView.post(new ai(recyclerView));
    }
}
