package com.tencent.mm.plugin.topstory.ui.home;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryTipsPopupWindow;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class q1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f165089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f165090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TopStoryTipsPopupWindow f165091f;

    public q1(y1 y1Var, Rect rect, TopStoryTipsPopupWindow topStoryTipsPopupWindow) {
        this.f165089d = y1Var;
        this.f165090e = rect;
        this.f165091f = topStoryTipsPopupWindow;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/home/TopStoryTabBubbleUIC$doShowTips$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 4) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            Rect rect = this.f165090e;
            boolean zContains = rect.contains(rawX, rawY);
            y1 y1Var = this.f165089d;
            y1Var.f165133e = zContains;
            motionEvent.getRawX();
            motionEvent.getRawY();
            Objects.toString(rect);
            boolean z16 = y1Var.f165133e;
            this.f165091f.dismiss();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/topstory/ui/home/TopStoryTabBubbleUIC$doShowTips$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
