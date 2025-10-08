package com.tencent.mm.plugin.finder.search;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFansSearchUI f118289d;

    public j0(FinderFansSearchUI finderFansSearchUI) {
        this.f118289d = finderFansSearchUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderFansSearchUI$initContentView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FinderFansSearchUI finderFansSearchUI = this.f118289d;
        FTSSearchView fTSSearchView = finderFansSearchUI.f118085q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().d();
        finderFansSearchUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$initContentView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
