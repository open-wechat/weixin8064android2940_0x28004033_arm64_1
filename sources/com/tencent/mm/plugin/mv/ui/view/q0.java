package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143105d;

    public q0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143105d = musicMVCardChooseView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initTitleArea$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMVCardChooseView.j(this.f143105d, true, null, null, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initTitleArea$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
