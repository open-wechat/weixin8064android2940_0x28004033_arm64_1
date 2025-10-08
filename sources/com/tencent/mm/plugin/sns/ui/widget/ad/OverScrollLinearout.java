package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.n2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class OverScrollLinearout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public c1 f161079d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f161080e;

    /* renamed from: f, reason: collision with root package name */
    public Scroller f161081f;

    /* renamed from: g, reason: collision with root package name */
    public int f161082g;

    /* renamed from: h, reason: collision with root package name */
    public int f161083h;

    /* renamed from: i, reason: collision with root package name */
    public int f161084i;

    public OverScrollLinearout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        this.f161081f = new Scroller(context);
        this.f161082g = ViewConfiguration.get(context).getScaledTouchSlop();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        int action = motionEvent.getAction();
        int y16 = (int) motionEvent.getY();
        int rawY = (int) motionEvent.getRawY();
        boolean z16 = false;
        if (action == 0) {
            this.f161080e = false;
            this.f161083h = y16;
            this.f161084i = rawY;
            c1 c1Var = this.f161079d;
            if (c1Var != null) {
                SnsMethodCalculate.markStartTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
                int i16 = ContentFragment.P;
                SnsMethodCalculate.markStartTimeMs("access$1802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                ((tx3.d) c1Var).f368012a.M = false;
                SnsMethodCalculate.markEndTimeMs("access$1802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                SnsMethodCalculate.markEndTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
            }
        } else if (action == 2) {
            c1 c1Var2 = this.f161079d;
            if (c1Var2 != null) {
                SnsMethodCalculate.markStartTimeMs("canPullOverUp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
                ContentFragment contentFragment = ((tx3.d) c1Var2).f368012a;
                int iV = contentFragment.V();
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                LinearLayoutManager linearLayoutManager = contentFragment.f156018q;
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                int iY = linearLayoutManager.y();
                boolean zCanScrollVertically = contentFragment.Y().canScrollVertically(1);
                a2 a2VarY = ContentFragment.O(contentFragment).y();
                SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                boolean z17 = contentFragment.f156014m;
                SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                if (!z17 || zCanScrollVertically || iY != ContentFragment.O(contentFragment).getItemCount() - 1 || (iV <= 0 && !(a2VarY instanceof n2))) {
                    SnsMethodCalculate.markEndTimeMs("canPullOverUp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
                } else {
                    SnsMethodCalculate.markEndTimeMs("canPullOverUp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
                    z16 = true;
                }
                if (z16 && this.f161084i - rawY >= this.f161082g) {
                    this.f161080e = true;
                }
            }
        } else if (action == 1 || action == 3) {
            SnsMethodCalculate.markStartTimeMs("smoothScrollBack", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
            this.f161081f.forceFinished(true);
            int scrollY = getScrollY();
            if (scrollY != 0) {
                this.f161081f.startScroll(0, scrollY, 0, -scrollY, 300);
                invalidate();
            }
            SnsMethodCalculate.markEndTimeMs("smoothScrollBack", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        return zDispatchTouchEvent;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        super.onDraw(canvas);
        if (this.f161081f.computeScrollOffset()) {
            scrollTo(0, this.f161081f.getCurrY());
            invalidate();
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        boolean z16 = this.f161080e;
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        return z16;
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onScrollChanged", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        super.onScrollChanged(i16, i17, i18, i19);
        SnsMethodCalculate.markStartTimeMs("postScrollEventOnAnimation", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        postOnAnimation(new b1(this, i16, i17, i18, i19));
        SnsMethodCalculate.markEndTimeMs("postScrollEventOnAnimation", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        SnsMethodCalculate.markEndTimeMs("onScrollChanged", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        int y16 = (int) motionEvent.getY();
        c1 c1Var = this.f161079d;
        if (c1Var != null) {
            float f16 = this.f161083h - y16;
            SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
            int i16 = (int) (f16 * 0.8d);
            ContentFragment contentFragment = ((tx3.d) c1Var).f368012a;
            if (ContentFragment.P(contentFragment) == null || ContentFragment.P(contentFragment).f368031c == null || ContentFragment.P(contentFragment).f368031c.getScrollY() + i16 <= 0) {
                SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
            } else {
                int iV = contentFragment.V();
                if (iV > 0) {
                    int scrollY = ContentFragment.P(contentFragment).f368031c.getScrollY();
                    if (scrollY < iV) {
                        ContentFragment.P(contentFragment).f368031c.scrollBy(0, Math.min(i16, iV - scrollY));
                    }
                    SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
                } else {
                    a2 a2VarY = ContentFragment.O(contentFragment).y();
                    if (a2VarY instanceof n2) {
                        n2 n2Var = (n2) a2VarY;
                        int scrollY2 = ContentFragment.P(contentFragment).f368031c.getScrollY() + i16;
                        n2Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("getMaxScrollUpDis", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
                        SnsMethodCalculate.markEndTimeMs("getMaxScrollUpDis", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
                        if (scrollY2 < n2Var.f155636w) {
                            ContentFragment.P(contentFragment).f368031c.scrollBy(0, i16);
                        } else {
                            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                            boolean z16 = contentFragment.M;
                            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                            if (!z16) {
                                SnsMethodCalculate.markStartTimeMs("access$1802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                                contentFragment.M = true;
                                SnsMethodCalculate.markEndTimeMs("access$1802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                                n2Var.L();
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$11");
                    }
                }
            }
        }
        this.f161083h = y16;
        boolean z17 = this.f161080e;
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        return z17;
    }

    public void setOnScrollActionListener(c1 c1Var) {
        SnsMethodCalculate.markStartTimeMs("setOnScrollActionListener", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        this.f161079d = c1Var;
        SnsMethodCalculate.markEndTimeMs("setOnScrollActionListener", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
    }

    public OverScrollLinearout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
        this.f161081f = new Scroller(context);
        this.f161082g = ViewConfiguration.get(context).getScaledTouchSlop();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout");
    }
}
