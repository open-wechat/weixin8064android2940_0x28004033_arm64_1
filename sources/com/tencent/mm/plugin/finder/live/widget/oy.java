package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class oy extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f112766d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy(qy qyVar) {
        super(1);
        this.f112766d = qyVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RecyclerView recyclerView = this.f112766d.M;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$timeRvAdapter$2$1$1", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$timeRvAdapter$2$1$1", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        return oh5.f0.f319900a;
    }
}
