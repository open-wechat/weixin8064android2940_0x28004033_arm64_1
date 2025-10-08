package com.tencent.mm.plugin.finder.ui;

import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ScrollView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class t9 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderModifyNameUI f122112d;

    public t9(FinderModifyNameUI finderModifyNameUI) {
        this.f122112d = finderModifyNameUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderModifyNameUI$initView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FinderModifyNameUI finderModifyNameUI = this.f122112d;
        EditText editText = finderModifyNameUI.f120967r;
        if (editText == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        if (kotlin.jvm.internal.o.b(view, editText)) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                ScrollView scrollView = finderModifyNameUI.f120973x;
                if (scrollView == null) {
                    kotlin.jvm.internal.o.o("scrollView");
                    throw null;
                }
                scrollView.requestDisallowInterceptTouchEvent(true);
            } else if (actionMasked == 1 || actionMasked == 3) {
                ScrollView scrollView2 = finderModifyNameUI.f120973x;
                if (scrollView2 == null) {
                    kotlin.jvm.internal.o.o("scrollView");
                    throw null;
                }
                scrollView2.requestDisallowInterceptTouchEvent(false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/ui/FinderModifyNameUI$initView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
