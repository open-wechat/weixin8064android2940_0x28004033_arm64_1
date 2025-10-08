package com.tencent.mm.plugin.finder.search;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderContactSearchIncludeFollowUI f118210d;

    public d(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI) {
        this.f118210d = finderContactSearchIncludeFollowUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$initContentView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI = this.f118210d;
        FTSSearchView fTSSearchView = finderContactSearchIncludeFollowUI.f118054e;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().d();
        finderContactSearchIncludeFollowUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$initContentView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
