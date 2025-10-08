package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMvCommentView f143166d;

    public x1(MusicMvCommentView musicMvCommentView) {
        this.f143166d = musicMvCommentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$prepareViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MusicMvCommentView.f142845i;
        MusicMvCommentView musicMvCommentView = this.f143166d;
        musicMvCommentView.b();
        if (musicMvCommentView.f142846d.size() > 0) {
            MusicMvCommentView.a(musicMvCommentView, Boolean.TRUE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$prepareViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
