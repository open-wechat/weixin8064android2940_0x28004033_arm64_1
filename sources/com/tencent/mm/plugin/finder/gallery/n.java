package com.tencent.mm.plugin.finder.gallery;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class n implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryFragment f105559a;

    public n(FinderGalleryFragment finderGalleryFragment) {
        this.f105559a = finderGalleryFragment;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderGalleryFragment finderGalleryFragment = this.f105559a;
        v0 v0Var = finderGalleryFragment.f105497x;
        if (v0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View viewP = v0Var.p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryFragment$initOnCreate$2$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/gallery/FinderGalleryFragment$initOnCreate$2$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            v0 v0Var2 = finderGalleryFragment.f105497x;
            if (v0Var2 != null) {
                v0Var2.getRecyclerView().setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
    }
}
