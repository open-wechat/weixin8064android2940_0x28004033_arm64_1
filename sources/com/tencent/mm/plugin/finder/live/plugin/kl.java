package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class kl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ll f107192d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl(ll llVar) {
        super(0);
        this.f107192d = llVar;
    }

    @Override // di5.a
    public Object invoke() {
        ll llVar = this.f107192d;
        if (llVar.f107352p.getVisibility() == 0 && llVar.f107352p.f()) {
            View view = llVar.f107353q;
            if (view.getVisibility() != 0) {
                View view2 = llVar.f107353q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin$tryShowHideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin$tryShowHideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = llVar.f107353q;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin$tryShowHideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin$tryShowHideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ViewPropertyAnimator duration = view.animate().alpha(1.0f).setDuration(200L);
                llVar.f107354r = duration;
                if (duration != null) {
                    duration.start();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
