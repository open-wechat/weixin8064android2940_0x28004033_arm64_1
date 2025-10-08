package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class t implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final DummyViewPager f156057d;

    /* renamed from: e, reason: collision with root package name */
    public float f156058e = Float.MIN_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public float f156059f = Float.MIN_VALUE;

    public t(DummyViewPager dummyViewPager) {
        this.f156057d = dummyViewPager;
    }

    public final boolean a(View view, MotionEvent motionEvent, float f16) {
        SnsMethodCalculate.markStartTimeMs("fakeDragVp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.VerticalVPOnTouchListener");
        DummyViewPager dummyViewPager = this.f156057d;
        dummyViewPager.getClass();
        SnsMethodCalculate.markStartTimeMs("isFakeDragging", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager");
        boolean z16 = dummyViewPager.S;
        SnsMethodCalculate.markEndTimeMs("isFakeDragging", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("fakeDragVp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.VerticalVPOnTouchListener");
            return false;
        }
        float scrollX = ((int) (dummyViewPager.getScrollX() - f16)) - dummyViewPager.getBaseScrollX();
        float scrollX2 = dummyViewPager.getScrollX() - dummyViewPager.getBaseScrollX();
        SnsMethodCalculate.markStartTimeMs("isDiffSign", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.VerticalVPOnTouchListener");
        boolean z17 = Math.abs(scrollX + scrollX2) < Math.abs(scrollX - scrollX2);
        SnsMethodCalculate.markEndTimeMs("isDiffSign", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.VerticalVPOnTouchListener");
        if (z17) {
            f16 = dummyViewPager.getScrollX() - dummyViewPager.getBaseScrollX();
        }
        dummyViewPager.m(f16);
        dummyViewPager.getScrollX();
        SnsMethodCalculate.markStartTimeMs("adjustDownMotion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.VerticalVPOnTouchListener");
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(0);
        view.dispatchTouchEvent(motionEventObtain);
        SnsMethodCalculate.markEndTimeMs("adjustDownMotion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.VerticalVPOnTouchListener");
        SnsMethodCalculate.markEndTimeMs("fakeDragVp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.VerticalVPOnTouchListener");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d2  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.t.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
