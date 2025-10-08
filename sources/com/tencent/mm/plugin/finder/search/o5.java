package com.tencent.mm.plugin.finder.search;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o5 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ t5 f118364d;

    public o5(t5 t5Var) {
        this.f118364d = t5Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/RingtoneSearchSuggestionManager$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f118364d.f118443d.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/search/RingtoneSearchSuggestionManager$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
