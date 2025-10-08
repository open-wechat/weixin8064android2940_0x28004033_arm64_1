package com.tencent.mm.ui.widget.dialog;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f198343d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewParent f198344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f198345f;

    public a2(v1 v1Var, ViewParent viewParent) {
        this.f198345f = v1Var;
        this.f198344e = viewParent;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMCustomHalfBottomDialog$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f198344e.getParent().requestDisallowInterceptTouchEvent(true);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f198343d = true;
        } else if (action == 1) {
            if (this.f198343d) {
                this.f198345f.o();
            }
            this.f198343d = false;
        } else if (action == 3) {
            this.f198343d = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/dialog/MMCustomHalfBottomDialog$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
