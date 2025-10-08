package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class sk implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ ll f108293d;

    public sk(ll llVar) {
        this.f108293d = llVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            ll llVar = this.f108293d;
            View view2 = llVar.f107353q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideSingleGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideSingleGift", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = llVar.f107353q;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideSingleGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin", "hideSingleGift", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ViewPropertyAnimator viewPropertyAnimator = llVar.f107354r;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GIFT_HIDE_TIP_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
            kn knVar = (kn) llVar.W0(kn.class);
            if (knVar != null) {
                knVar.P1(true);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPlayPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
