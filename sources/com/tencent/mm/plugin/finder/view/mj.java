package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class mj implements View.OnClickListener {

    /* renamed from: d */
    public final FinderTagView f124646d;

    public mj(FinderTagView tagView) {
        kotlin.jvm.internal.o.g(tagView, "tagView");
        this.f124646d = tagView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderTagView$flodOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderTagView finderTagView = this.f124646d;
        finderTagView.getTagLayout().post(new nj(finderTagView));
        finderTagView.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderTagView$flodOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
