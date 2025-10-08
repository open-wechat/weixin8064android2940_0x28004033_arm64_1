package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143088d;

    public n0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143088d = musicMVCardChooseView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initFinderBtnArea$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMVCardChooseView musicMVCardChooseView = this.f143088d;
        MusicMVCardChooseView.b(musicMVCardChooseView, 1);
        MusicMVCardChooseView.a(musicMVCardChooseView, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initFinderBtnArea$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
