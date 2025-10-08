package com.tencent.mm.xcompat.viewpager2.widget;

import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f201408d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f201409e;

    public x(int i16, RecyclerView recyclerView) {
        this.f201408d = i16;
        this.f201409e = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f201409e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f201408d));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2$SmoothScrollToPosition", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.e0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/xcompat/viewpager2/widget/ViewPager2$SmoothScrollToPosition", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
