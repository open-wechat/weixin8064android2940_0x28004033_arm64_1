package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class g3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricView f143030d;

    public g3(MusicMvLyricView musicMvLyricView) {
        this.f143030d = musicMvLyricView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$prepareViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z2 eventListener = this.f143030d.getEventListener();
        if (eventListener != null) {
            ((com.tencent.mm.plugin.mv.ui.uic.j1) eventListener).f142399a.F3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$prepareViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
