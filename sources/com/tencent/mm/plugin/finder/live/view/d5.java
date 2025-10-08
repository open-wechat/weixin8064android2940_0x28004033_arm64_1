package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class d5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f109863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f109864e;

    public d5(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView, int i16) {
        this.f109863d = finderLiveCameraOptMakeupSubDetailsView;
        this.f109864e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$MakeupSubTypeAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f109863d;
        finderLiveCameraOptMakeupSubDetailsView.setSelectedEffect((c5) ph5.n0.Y(finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems(), this.f109864e));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$MakeupSubTypeAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
