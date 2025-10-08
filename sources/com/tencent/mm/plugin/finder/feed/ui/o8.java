package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class o8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveBizSearchUI f104586d;

    public o8(FinderLiveBizSearchUI finderLiveBizSearchUI) {
        this.f104586d = finderLiveBizSearchUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveBizSearchUI finderLiveBizSearchUI = this.f104586d;
        FTSSearchView fTSSearchView = finderLiveBizSearchUI.f103550u;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        finderLiveBizSearchUI.V6(fTSSearchView.getFtsEditText().getEditText().getText().toString());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
