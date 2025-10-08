package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class kh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di f126901e;

    public kh(c75.s0 s0Var, di diVar) {
        this.f126900d = s0Var;
        this.f126901e = diVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerViewL = this.f126900d.l();
        int i16 = this.f126901e.f126117q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerViewL, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout$addPreview$2$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerViewL.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerViewL, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout$addPreview$2$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
