package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w40 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ a50 f108798d;

    public w40(a50 a50Var) {
        this.f108798d = a50Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLivePromoteBubbleStatusPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        a50 a50Var = this.f108798d;
        com.tencent.mm.sdk.platformtools.m2.j(a50Var.f105923q, "[onTouch] touch to dimiss", null);
        a50Var.K0(8);
        boolean z16 = motionEvent.getAction() != 2;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePromoteBubbleStatusPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
