package com.tencent.mm.ui.widget.snackbar;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes9.dex */
public class m implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f199069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnackContainer f199070e;

    public m(SnackContainer snackContainer, n nVar) {
        this.f199070e = snackContainer;
        this.f199069d = nVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/snackbar/SnackContainer$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 4) {
            SnackContainer snackContainer = this.f199070e;
            snackContainer.removeCallbacks(snackContainer.f199049f);
            h hVar = this.f199069d.f199075e;
            if (hVar != null) {
                j.f199065a = false;
                hVar.onHide();
            }
            snackContainer.startAnimation(snackContainer.f199048e);
            Queue queue = snackContainer.f199047d;
            if (!queue.isEmpty()) {
                ((LinkedList) queue).clear();
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/snackbar/SnackContainer$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
