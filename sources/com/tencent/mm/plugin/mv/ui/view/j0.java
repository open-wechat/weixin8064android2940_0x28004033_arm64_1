package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143062d;

    public j0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143062d = musicMVCardChooseView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MusicMVCardChooseView.f142803u1;
        if (!this.f143062d.h()) {
            MusicMVCardChooseView musicMVCardChooseView = this.f143062d;
            if (musicMVCardChooseView.f142822r1) {
                MusicMVCardChooseView.j(musicMVCardChooseView, false, null, null, 6, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
