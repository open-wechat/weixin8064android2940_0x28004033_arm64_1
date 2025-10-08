package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143070d;

    public l0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143070d = musicMVCardChooseView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initEditView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMVCardChooseView musicMVCardChooseView = this.f143070d;
        b0 b0Var = musicMVCardChooseView.G;
        musicMVCardChooseView.n();
        if (musicMVCardChooseView.h()) {
            musicMVCardChooseView.o();
        } else {
            MusicMVCardChooseView musicMVCardChooseView2 = this.f143070d;
            MusicMVCardChooseView.j(musicMVCardChooseView2, false, null, new k0(musicMVCardChooseView2), 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initEditView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
