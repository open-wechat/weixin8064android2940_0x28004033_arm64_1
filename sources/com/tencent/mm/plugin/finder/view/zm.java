package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class zm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125439d;

    public zm(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        this.f125439d = horizontalVideoPreviewLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = HorizontalVideoPreviewLayout.M;
        this.f125439d.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/HorizontalVideoPreviewLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
