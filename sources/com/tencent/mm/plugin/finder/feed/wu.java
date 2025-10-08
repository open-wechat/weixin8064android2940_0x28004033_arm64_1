package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class wu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f105162d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(yx yxVar) {
        super(1);
        this.f105162d = yxVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        or orVar;
        RecyclerView recyclerView;
        int iIntValue = ((Number) obj).intValue();
        yx yxVar = this.f105162d;
        if (yxVar.C.getDataList().size() > 1 && (orVar = yxVar.f105318m) != null && (recyclerView = ((gz) orVar).getRecyclerView()) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue + 1));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$buildItemCoverts$1$getItemConvert$4", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$buildItemCoverts$1$getItemConvert$4", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
