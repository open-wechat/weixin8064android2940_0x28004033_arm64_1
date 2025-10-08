package com.tencent.mm.plugin.finder.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class s2 implements View.OnTouchListener {

    /* renamed from: d */
    public boolean f124973d = false;

    /* renamed from: e */
    public final /* synthetic */ ViewParent f124974e;

    /* renamed from: f */
    public final /* synthetic */ w2 f124975f;

    public s2(w2 w2Var, ViewParent viewParent) {
        this.f124975f = w2Var;
        this.f124974e = viewParent;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBottomSheet$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f124974e.getParent().requestDisallowInterceptTouchEvent(true);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f124973d = true;
        } else if (action == 1) {
            if (this.f124973d) {
                this.f124975f.h();
            }
            this.f124973d = false;
        } else if (action == 3) {
            this.f124973d = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/view/FinderBottomSheet$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
