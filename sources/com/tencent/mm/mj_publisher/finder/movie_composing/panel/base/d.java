package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseComposingPanel f65147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f65148e;

    public d(BaseComposingPanel baseComposingPanel, Rect rect) {
        this.f65147d = baseComposingPanel;
        this.f65148e = rect;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zIsShown;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/BaseComposingPanel$initOutside$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        BaseComposingPanel baseComposingPanel = this.f65147d;
        LinearLayout linearLayout = baseComposingPanel.f65130o;
        Rect rect = this.f65148e;
        linearLayout.getHitRect(rect);
        if (rect.contains((int) x16, (int) y16)) {
            zIsShown = baseComposingPanel.isShown();
        } else if (baseComposingPanel.n(motionEvent)) {
            zIsShown = false;
        } else {
            if (baseComposingPanel.m() && motionEvent.getAction() == 1) {
                q.a(baseComposingPanel, false, false, 3, null);
            }
            zIsShown = true;
        }
        ie0.a.i(zIsShown, this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/BaseComposingPanel$initOutside$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zIsShown;
    }
}
