package com.tencent.mm.plugin.aa.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class p4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68557d;

    public p4(LaunchAAUI launchAAUI) {
        this.f68557d = launchAAUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/LaunchAAUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        LaunchAAUI launchAAUI = this.f68557d;
        launchAAUI.hideTenpayKB();
        launchAAUI.hideVKB();
        if (launchAAUI.f68330q.findFocus() != null) {
            launchAAUI.f68330q.setCursorVisible(false);
            launchAAUI.f68330q.clearFocus();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/aa/ui/LaunchAAUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
