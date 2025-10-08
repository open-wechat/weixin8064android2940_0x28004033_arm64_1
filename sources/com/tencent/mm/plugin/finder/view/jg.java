package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class jg implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProgressBar f124440d;

    public jg(FinderProgressBar finderProgressBar) {
        this.f124440d = finderProgressBar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderProgressBar$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProgressBar", "onLongClick...", null);
        int i16 = FinderProgressBar.f123619h;
        this.f124440d.b(true, 0L);
        view.performHapticFeedback(0, 2);
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/view/FinderProgressBar$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
