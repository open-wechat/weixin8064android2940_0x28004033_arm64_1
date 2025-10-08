package com.tencent.mm.plugin.finder.live.widget;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a9 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ p9 f111229d;

    public a9(p9 p9Var) {
        this.f111229d = p9Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f111229d.f112806p.a(motionEvent);
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
