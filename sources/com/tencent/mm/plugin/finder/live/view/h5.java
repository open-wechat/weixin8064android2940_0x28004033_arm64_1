package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptMakeupView f109990d;

    public h5(FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView) {
        this.f109990d = finderLiveCameraOptMakeupView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a closeCallback = this.f109990d.getCloseCallback();
        if (closeCallback != null) {
            closeCallback.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
