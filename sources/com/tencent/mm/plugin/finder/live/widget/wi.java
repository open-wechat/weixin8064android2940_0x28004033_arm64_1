package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class wi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yi f113527d;

    public wi(yi yiVar) {
        this.f113527d = yiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveGamePostLicenseWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yi yiVar = this.f113527d;
        yiVar.b().setChecked(!yiVar.b().isChecked());
        yiVar.f113701d = yiVar.b().isChecked() ? 1 : 0;
        yiVar.f113700c.onChange();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGamePostLicenseWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
