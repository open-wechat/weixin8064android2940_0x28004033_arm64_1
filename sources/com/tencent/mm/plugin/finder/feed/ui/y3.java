package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class y3 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGallerySearchUI f104909d;

    public y3(FinderGallerySearchUI finderGallerySearchUI) {
        this.f104909d = finderGallerySearchUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$initContentView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FinderGallerySearchUI finderGallerySearchUI = this.f104909d;
        FTSSearchView fTSSearchView = finderGallerySearchUI.f103443s;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().d();
        finderGallerySearchUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$initContentView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
