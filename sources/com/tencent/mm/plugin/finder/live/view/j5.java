package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptMakeupView f110047d;

    public j5(FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView) {
        this.f110047d = finderLiveCameraOptMakeupView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.l goToSubListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$MakeupAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = this.f110047d;
        vi0.w0 w0Var = finderLiveCameraOptMakeupView.selectedMakeup;
        if (w0Var != null && (goToSubListener = finderLiveCameraOptMakeupView.getGoToSubListener()) != null) {
            goToSubListener.invoke(w0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$MakeupAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
