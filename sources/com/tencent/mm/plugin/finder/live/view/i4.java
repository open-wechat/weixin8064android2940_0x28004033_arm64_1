package com.tencent.mm.plugin.finder.live.view;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i4 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ View f110014d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulSuitViewV2 f110015e;

    public i4(View view, FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2) {
        this.f110014d = view;
        this.f110015e = finderLiveCameraOptBeautyPowerfulSuitViewV2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitViewV2$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 1) {
            float y16 = motionEvent.getY();
            View contentView = this.f110014d;
            kotlin.jvm.internal.o.f(contentView, "$contentView");
            if (y16 < ah0.v.s(contentView)[1]) {
                FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2 = this.f110015e;
                finderLiveCameraOptBeautyPowerfulSuitViewV2.setVisibility(8);
                di5.a onCloseClick = finderLiveCameraOptBeautyPowerfulSuitViewV2.getOnCloseClick();
                if (onCloseClick != null) {
                    onCloseClick.invoke();
                }
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitViewV2$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
