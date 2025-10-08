package com.tencent.mm.pluginsdk.ui.chat;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s6 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public float f180216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f180217e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n7 f180218f;

    public s6(View view, n7 n7Var) {
        this.f180217e = view;
        this.f180218f = n7Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$fullScreenEdtLayout$2$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f180216d = motionEvent.getRawY();
        } else {
            float f16 = 0.0f;
            n7 n7Var = this.f180218f;
            View view2 = this.f180217e;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                float rawY = motionEvent.getRawY() - this.f180216d;
                int height = view2.getHeight() / 2;
                n7Var.f180121c.getSelectHelper().a();
                if (rawY > 0.0f) {
                    f16 = height;
                    if (rawY < f16) {
                        f16 = rawY;
                    }
                }
                view2.setTranslationY(f16);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                int height2 = view2.getHeight() / 8;
                float translationY = view2.getTranslationY();
                if (translationY > height2) {
                    n7Var.a();
                } else {
                    if (translationY < ((Number) ((oh5.n) n7Var.f180127i).getValue()).intValue() && view != null) {
                        view.performClick();
                    }
                    view2.animate().translationY(0.0f).start();
                }
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$fullScreenEdtLayout$2$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
