package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class mf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostFooter f124637d;

    public mf(FinderPostFooter finderPostFooter) {
        this.f124637d = finderPostFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPostFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        Object tag = ((ImageView) view).getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Boolean");
        boolean z16 = !((Boolean) tag).booleanValue();
        int i16 = FinderPostFooter.f123546s;
        this.f124637d.a(z16, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPostFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
