package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class hn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f124328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f124329e;

    public hn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout, c75.s0 s0Var) {
        this.f124328d = horizontalVideoPreviewLayout;
        this.f124329e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout$attachSeekBar$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f124328d.p(this.f124329e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout$attachSeekBar$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
