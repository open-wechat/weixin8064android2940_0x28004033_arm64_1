package com.tencent.mm.plugin.fav.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b9 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ r9 f94962d;

    public b9(r9 r9Var) {
        this.f94962d = r9Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$initSearchAdapter$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            r9 r9Var = this.f94962d;
            r9Var.f95725p[0] = (int) motionEvent.getRawX();
            r9Var.f95725p[1] = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$initSearchAdapter$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
