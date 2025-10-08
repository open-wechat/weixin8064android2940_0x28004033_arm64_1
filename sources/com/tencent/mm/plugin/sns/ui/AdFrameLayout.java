package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMFrameLayout;

/* loaded from: classes4.dex */
public class AdFrameLayout extends MMFrameLayout {

    /* renamed from: e */
    public b f156456e;

    /* renamed from: f */
    public c f156457f;

    /* renamed from: g */
    public FrameLayout f156458g;

    public AdFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        SnsMethodCalculate.markStartTimeMs("addView", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.addView(view);
        SnsMethodCalculate.markEndTimeMs("addView", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c cVar;
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        if (motionEvent.getAction() == 0 && (cVar = this.f156457f) != null) {
            com.tencent.mm.plugin.sns.ui.item.a aVar = (com.tencent.mm.plugin.sns.ui.item.a) cVar;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onDispatchEvent", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$10");
            String snsId = aVar.f159413a.getSnsId();
            BaseTimeLineItem.BaseViewHolder baseViewHolder = aVar.f159414b;
            ViewGroup viewGroup = baseViewHolder.f159401x0;
            AsyncTextView asyncTextView = baseViewHolder.f159374k;
            TextView textView = baseViewHolder.D;
            nr3.i iVar = nr3.i.f313677a;
            SnsMethodCalculate.markStartTimeMs("recordAdClickCoordinate", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
            if (snsId == null || viewGroup == null || asyncTextView == null || textView == null) {
                SnsMethodCalculate.markEndTimeMs("recordAdClickCoordinate", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
            } else {
                viewGroup.getContext();
                com.tencent.mm.sdk.platformtools.m2.j("AdClickCoordinateHelper", "AdFrameLayout dispatch event, snsId = " + snsId + ", eventX = " + motionEvent.getX() + ", eventY = " + motionEvent.getY() + ", eventRawX = " + motionEvent.getRawX() + ", eventRawY = " + motionEvent.getRawY(), null);
                wq4.p2 p2Var = new wq4.p2();
                p2Var.f406985d = motionEvent.getX();
                p2Var.f406986e = motionEvent.getY();
                p2Var.f406987f = motionEvent.getRawX();
                p2Var.f406988g = motionEvent.getRawY();
                p2Var.f406991m = nr3.i.f313678b;
                p2Var.f406992n = nr3.i.f313679c;
                p2Var.f406989h = (float) viewGroup.getWidth();
                nr3.i iVar2 = nr3.i.f313677a;
                p2Var.f406990i = (iVar2.a(textView) + ((float) textView.getHeight())) - iVar2.a(asyncTextView);
                nr3.i.f313680d.put(snsId, p2Var);
                SnsMethodCalculate.markEndTimeMs("recordAdClickCoordinate", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
            }
            SnsMethodCalculate.markEndTimeMs("onDispatchEvent", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$10");
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("draw", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.draw(canvas);
        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    public FrameLayout getAdFullFrameAnimContainer() {
        SnsMethodCalculate.markStartTimeMs("getAdFullFrameAnimContainer", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        if (this.f156458g == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.f156458g = frameLayout;
            addView(frameLayout);
        }
        FrameLayout frameLayout2 = this.f156458g;
        SnsMethodCalculate.markEndTimeMs("getAdFullFrameAnimContainer", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        return frameLayout2;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.onConfigurationChanged(configuration);
        b bVar = this.f156456e;
        if (bVar != null) {
            su3.d0 d0Var = (su3.d0) bVar;
            d0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("notifyConfigurationChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
            com.tencent.mm.sdk.platformtools.m2.j("SlideFullCardBreakFrameLogic", "notifyConfigurationChanged, calcProductCompBreakFrameLayoutParams", null);
            d0Var.f359085e.h();
            SnsMethodCalculate.markEndTimeMs("notifyConfigurationChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.onDetachedFromWindow();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    @Override // com.tencent.mm.ui.base.MMFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        System.currentTimeMillis();
        super.onLayout(z16, i16, i17, i18, i19);
        FrameLayout frameLayout = this.f156458g;
        if (frameLayout != null) {
            frameLayout.layout(0, 0, getWidth(), getHeight());
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.onMeasure(i16, i17);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.onSizeChanged(i16, i17, i18, i19);
        SnsMethodCalculate.markEndTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        SnsMethodCalculate.markStartTimeMs("removeView", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.removeView(view);
        SnsMethodCalculate.markEndTimeMs("removeView", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        SnsMethodCalculate.markStartTimeMs("requestLayout", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        super.requestLayout();
        SnsMethodCalculate.markEndTimeMs("requestLayout", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    public void setNotifyConfigurationChangedCallback(b bVar) {
        SnsMethodCalculate.markStartTimeMs("setNotifyConfigurationChangedCallback", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        this.f156456e = bVar;
        SnsMethodCalculate.markEndTimeMs("setNotifyConfigurationChangedCallback", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }

    public void setOnDispatchTouchEventListener(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setOnDispatchTouchEventListener", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
        this.f156457f = cVar;
        SnsMethodCalculate.markEndTimeMs("setOnDispatchTouchEventListener", "com.tencent.mm.plugin.sns.ui.AdFrameLayout");
    }
}
