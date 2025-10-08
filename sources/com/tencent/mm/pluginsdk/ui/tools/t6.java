package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class t6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RedesignVideoPlayerSeekBarWithAnimation f181442d;

    public t6(RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation) {
        this.f181442d = redesignVideoPlayerSeekBarWithAnimation;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBarWithAnimation$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List list = RedesignVideoPlayerSeekBarWithAnimation.f180988l1;
        RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation = this.f181442d;
        redesignVideoPlayerSeekBarWithAnimation.getClass();
        List list2 = RedesignVideoPlayerSeekBarWithAnimation.f180988l1;
        int size = list2.size();
        if (size <= 0) {
            f5 playerUIReporter = redesignVideoPlayerSeekBarWithAnimation.getPlayerUIReporter();
            if (playerUIReporter != null) {
                float f16 = redesignVideoPlayerSeekBarWithAnimation.M;
                playerUIReporter.b(f16, f16);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RedesignVideoPlayerSeekBarWithAnimation", "on speedRatioTextView click, speed range is empty", null);
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBarWithAnimation$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        float fFloatValue = ((Number) list2.get((list2.indexOf(Float.valueOf(redesignVideoPlayerSeekBarWithAnimation.M)) + 1) % size)).floatValue();
        f5 playerUIReporter2 = redesignVideoPlayerSeekBarWithAnimation.getPlayerUIReporter();
        if (playerUIReporter2 != null) {
            playerUIReporter2.b(redesignVideoPlayerSeekBarWithAnimation.M, fFloatValue);
        }
        r6 r6Var = redesignVideoPlayerSeekBarWithAnimation.N;
        if (r6Var != null) {
            r6Var.a(fFloatValue);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/RedesignVideoPlayerSeekBarWithAnimation$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
