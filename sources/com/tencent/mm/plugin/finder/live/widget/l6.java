package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v6 f112411d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(v6 v6Var) {
        super(1);
        this.f112411d = v6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        WxRecyclerView wxRecyclerView = this.f112411d.f113397p1;
        if (wxRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget$initView$4$4", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget$initView$4$4", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
