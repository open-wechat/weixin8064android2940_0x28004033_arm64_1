package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public class DummyViewPager extends AdLandingViewPager implements Serializable {

    /* renamed from: y1, reason: collision with root package name */
    public int f156006y1;

    public DummyViewPager(Context context, AttributeSet attributeSet) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        super(context, attributeSet);
        ux3.a aVar = new ux3.a();
        SnsMethodCalculate.markStartTimeMs("setPageTransformer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager");
        boolean z16 = true != (this.f155973l1 != null);
        this.f155973l1 = aVar;
        setChildrenDrawingOrderEnabledCompat(true);
        this.f155981q1 = 1;
        if (z16) {
            w();
        }
        SnsMethodCalculate.markEndTimeMs("setPageTransformer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager");
        setOnPageChangeListener(new s(this));
    }

    public int getBaseScrollX() {
        SnsMethodCalculate.markStartTimeMs("getBaseScrollX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.DummyViewPager");
        int i16 = this.f156006y1;
        SnsMethodCalculate.markEndTimeMs("getBaseScrollX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.DummyViewPager");
        return i16;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.DummyViewPager");
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.DummyViewPager");
        return false;
    }

    public void setBaseScrollX(int i16) {
        SnsMethodCalculate.markStartTimeMs("setBaseScrollX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.DummyViewPager");
        this.f156006y1 = i16;
        SnsMethodCalculate.markEndTimeMs("setBaseScrollX", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.DummyViewPager");
    }
}
