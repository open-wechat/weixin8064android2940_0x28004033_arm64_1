package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class z7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMiniView f110448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(FinderLiveMiniView finderLiveMiniView) {
        super(0);
        this.f110448d = finderLiveMiniView;
    }

    @Override // di5.a
    public Object invoke() {
        WeImageView weImageView = this.f110448d.f109670n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(weImageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView$refreshData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        weImageView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(weImageView, "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView$refreshData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
