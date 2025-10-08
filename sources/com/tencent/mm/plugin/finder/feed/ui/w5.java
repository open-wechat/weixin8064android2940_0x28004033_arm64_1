package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class w5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHorizontalVideoHalfFeedUI f104845d;

    /* renamed from: e */
    public final /* synthetic */ View f104846e;

    public w5(FinderHorizontalVideoHalfFeedUI finderHorizontalVideoHalfFeedUI, View view) {
        this.f104845d = finderHorizontalVideoHalfFeedUI;
        this.f104846e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI$showRetryTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderHorizontalVideoHalfFeedUI.f103483y;
        FinderHorizontalVideoHalfFeedUI finderHorizontalVideoHalfFeedUI = this.f104845d;
        finderHorizontalVideoHalfFeedUI.c7(true);
        View view2 = this.f104846e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI$showRetryTips$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI$showRetryTips$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.finder.feed.xb xbVar = finderHorizontalVideoHalfFeedUI.f103484u;
        if (xbVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        xbVar.k0();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI$showRetryTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
