package com.tencent.mm.ui.contact;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q8 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f194194d;

    public q8(ImageView imageView) {
        this.f194194d = imageView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/RecentForwardConverter$onBindViewHolder$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        ImageView imageView = this.f194194d;
        if (action == 0) {
            imageView.setVisibility(0);
        } else if (action == 1 || action == 3) {
            imageView.setVisibility(8);
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/RecentForwardConverter$onBindViewHolder$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
