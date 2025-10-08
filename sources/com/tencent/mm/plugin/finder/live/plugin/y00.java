package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y00 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ m10 f109065d;

    public y00(m10 m10Var) {
        this.f109065d = m10Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGiftPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f109065d.t1();
        boolean z16 = motionEvent.getAction() != 2;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGiftPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
