package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f112301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(WxRecyclerView wxRecyclerView) {
        super(1);
        this.f112301d = wxRecyclerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        WxRecyclerView wxRecyclerView = this.f112301d;
        RecyclerView.LayoutManager layoutManager = wxRecyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iB = is4.a.b(wxRecyclerView.getContext(), 40);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iB));
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
            ie0.a.d(linearLayoutManager2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSingSongAddWidget$initContentView$1$4", "invoke", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSingSongAddWidget$initContentView$1$4", "invoke", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        return oh5.f0.f319900a;
    }
}
