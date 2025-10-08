package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ul extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ vl f104980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul(vl vlVar) {
        super(0);
        this.f104980d = vlVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        j1 j1Var = this.f104980d.f103192f;
        View viewFindViewById = (j1Var == null || (view = j1Var.f101172t) == null) ? null : view.findViewById(R.id.ilh);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$loadMoreData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$loadMoreData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
