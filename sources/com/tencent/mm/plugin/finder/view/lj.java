package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class lj implements View.OnClickListener {

    /* renamed from: d */
    public final FinderTagView f124582d;

    /* renamed from: e */
    public final /* synthetic */ FinderTagView f124583e;

    public lj(FinderTagView finderTagView, FinderTagView tagView) {
        kotlin.jvm.internal.o.g(tagView, "tagView");
        this.f124583e = finderTagView;
        this.f124582d = tagView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderTagView$expandOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderTagView finderTagView = this.f124582d;
        if (finderTagView.isFolded) {
            Iterator it = finderTagView.foldedView.iterator();
            while (it.hasNext()) {
                finderTagView.getTagLayout().addView((View) it.next());
            }
            finderTagView.foldedView.clear();
            finderTagView.isFolded = false;
            finderTagView.b();
            di5.a aVar = finderTagView.onExpandListener;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        this.f124583e.setClickExpand(1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderTagView$expandOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
