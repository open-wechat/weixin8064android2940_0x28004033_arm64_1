package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RedesignVideoPlayerSeekBarWithAlphaAnimation f181400d;

    public q6(RedesignVideoPlayerSeekBarWithAlphaAnimation redesignVideoPlayerSeekBarWithAlphaAnimation) {
        this.f181400d = redesignVideoPlayerSeekBarWithAlphaAnimation;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBarWithAlphaAnimation$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImageView playBtn = this.f181400d.getPlayBtn();
        if (playBtn != null) {
            playBtn.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBarWithAlphaAnimation$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
