package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class le implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ re f112421d;

    public le(re reVar) {
        this.f112421d = reVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        re reVar = this.f112421d;
        View view2 = reVar.f113032m;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("coverContainer");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "delCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "delCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = reVar.f113031i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("goSelectPhotoView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "delCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "delCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        reVar.f113041v = null;
        reVar.f113042w = null;
        reVar.z();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
