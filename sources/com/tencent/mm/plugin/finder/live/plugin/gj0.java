package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gj0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ lj0 f106765d;

    public gj0(lj0 lj0Var) {
        this.f106765d = lj0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveWishBannerPlugin$initPlugin$3$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 1) {
            this.f106765d.f107337p.performClick();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWishBannerPlugin$initPlugin$3$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
