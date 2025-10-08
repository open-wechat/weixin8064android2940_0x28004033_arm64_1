package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPreviewCoverUI f122046d;

    public rb(FinderPreviewCoverUI finderPreviewCoverUI) {
        this.f122046d = finderPreviewCoverUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f122046d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
