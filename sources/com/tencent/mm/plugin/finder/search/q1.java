package com.tencent.mm.plugin.finder.search;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118382d;

    public q1(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118382d = finderFeedSearchUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FinderFeedSearchUI finderFeedSearchUI = this.f118382d;
        FTSSearchView fTSSearchView = finderFeedSearchUI.f118099q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().d();
        finderFeedSearchUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
