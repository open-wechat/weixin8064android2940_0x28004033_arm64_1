package com.tencent.mm.plugin.sns.ui.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class a1 implements GestureDetector.OnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAdTouchProgressView f161073d;

    public a1(SnsAdTouchProgressView snsAdTouchProgressView) {
        this.f161073d = snsAdTouchProgressView;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/widget/SnsAdTouchProgressView$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdTouchProgressView", w71.m.NAME, null);
        SnsAdTouchProgressView snsAdTouchProgressView = this.f161073d;
        snsAdTouchProgressView.getParent().requestDisallowInterceptTouchEvent(true);
        snsAdTouchProgressView.f160995g = true;
        b1 b1Var = snsAdTouchProgressView.f160999n;
        if (b1Var != null) {
            b1Var.onStart();
        }
        int i16 = snsAdTouchProgressView.f160998m - snsAdTouchProgressView.f160997i;
        if (i16 < 0) {
            i16 = 0;
        }
        snsAdTouchProgressView.f160996h.postDelayed(new z0(this), i16);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/widget/SnsAdTouchProgressView$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        SnsMethodCalculate.markEndTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/widget/SnsAdTouchProgressView$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        SnsAdTouchProgressView snsAdTouchProgressView = this.f161073d;
        b1 b1Var = snsAdTouchProgressView.f160999n;
        if (b1Var != null) {
            b1Var.onClick(snsAdTouchProgressView);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/widget/SnsAdTouchProgressView$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1");
        return true;
    }
}
