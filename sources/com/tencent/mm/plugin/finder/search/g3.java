package com.tencent.mm.plugin.finder.search;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g3 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMixSearchUI f118263d;

    public g3(FinderMixSearchUI finderMixSearchUI) {
        this.f118263d = finderMixSearchUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderMixSearchUI$initData$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FinderMixSearchUI finderMixSearchUI = this.f118263d;
        FTSSearchView fTSSearchView = finderMixSearchUI.f118145q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().d();
        finderMixSearchUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/search/FinderMixSearchUI$initData$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
