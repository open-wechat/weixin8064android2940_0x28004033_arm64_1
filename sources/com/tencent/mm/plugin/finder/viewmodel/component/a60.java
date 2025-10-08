package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a60 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ b60 f125715d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f125716e;

    public a60(b60 b60Var, kotlin.jvm.internal.h0 h0Var) {
        this.f125715d = b60Var;
        this.f125716e = h0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        b60 b60Var;
        View view2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedGuideUIC$checkShow$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0 && (view2 = (b60Var = this.f125715d).f125818d) != null) {
            view2.animate().cancel();
            view2.animate().setStartDelay(0L).setDuration(300L).alpha(0.0f).setListener(new z50(view2, this.f125716e, b60Var)).start();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedGuideUIC$checkShow$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
