package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class tn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI40 f104766d;

    public tn(OccupyFinderUI40 occupyFinderUI40) {
        this.f104766d = occupyFinderUI40;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        OccupyFinderUI40 occupyFinderUI40 = this.f104766d;
        FTSSearchView fTSSearchView = occupyFinderUI40.f103897z;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        occupyFinderUI40.X6(fTSSearchView.getFtsEditText().getEditText().getText().toString());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
