package com.tencent.mm.plugin.aa.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class y2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68670d;

    public y2(LaunchAAUI launchAAUI) {
        this.f68670d = launchAAUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/LaunchAAUI$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        LaunchAAUI launchAAUI = this.f68670d;
        launchAAUI.f68330q.setCursorVisible(true);
        MMEditText mMEditText = (MMEditText) view;
        launchAAUI.getClass();
        if (mMEditText.getLineCount() > mMEditText.getMaxLines()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            if (motionEvent.getAction() == 1) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/aa/ui/LaunchAAUI$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
