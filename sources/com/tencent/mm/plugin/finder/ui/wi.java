package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class wi implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f122227e;

    public wi(FinderShareFeedRelUI finderShareFeedRelUI, View view) {
        this.f122226d = finderShareFeedRelUI;
        this.f122227e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$showRetryTips$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderShareFeedRelUI finderShareFeedRelUI = this.f122226d;
        finderShareFeedRelUI.E7(true);
        View view2 = this.f122227e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$showRetryTips$1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$showRetryTips$1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        zk zkVar = finderShareFeedRelUI.A;
        if (zkVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        zkVar.k0();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$showRetryTips$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
