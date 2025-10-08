package com.tencent.mm.plugin.music.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FloatBallMusicViewNew f141916d;

    public e(FloatBallMusicViewNew floatBallMusicViewNew) {
        this.f141916d = floatBallMusicViewNew;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/FloatBallMusicViewNew$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f141916d.f141860g;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/music/ui/FloatBallMusicViewNew$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
