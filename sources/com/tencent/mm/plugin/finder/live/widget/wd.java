package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class wd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f113522d;

    public wd(yd ydVar) {
        this.f113522d = ydVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansAnnouncementLevelSettingPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113522d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansAnnouncementLevelSettingPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
