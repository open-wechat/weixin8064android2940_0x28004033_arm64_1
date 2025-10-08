package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public class AdRoundedCornerFrameLayout extends RoundedCornerFrameLayout {

    /* renamed from: g */
    public SnsInfo f161076g;

    /* renamed from: h */
    public int f161077h;

    /* renamed from: i */
    public boolean f161078i;

    public AdRoundedCornerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161076g = null;
        this.f161077h = 0;
        this.f161078i = false;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
        ViewConfiguration.get(context).getScaledTouchSlop();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
    }

    public void c(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("setSnsAdInfo", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
        this.f161076g = snsInfo;
        this.f161077h = i16;
        SnsMethodCalculate.markEndTimeMs("setSnsAdInfo", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
        if (motionEvent.getAction() == 0 && this.f161078i) {
            int width = getWidth();
            int height = getHeight();
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            SnsMethodCalculate.markStartTimeMs("reportClickCoordinate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
            m2.j("AdRoundedCornerFrameLayout", "onDown, w=" + width + ", h=" + height + ", x=" + x16 + ", y=" + y16, null);
            SnsInfo snsInfo = this.f161076g;
            int i16 = this.f161077h;
            if (snsInfo == null) {
                m2.e("AdRoundedCornerFrameLayout", "reportClickCoordinate, snsInfo==null, source=" + i16, null);
                SnsMethodCalculate.markEndTimeMs("reportClickCoordinate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
            } else {
                ((rd5.t0) rd5.t0.f344539d).g(new w0(this, width, height, x16, y16, i16, snsInfo));
                SnsMethodCalculate.markEndTimeMs("reportClickCoordinate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
        return zDispatchTouchEvent;
    }

    public void setIsReportTouchDownPositon(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsReportTouchDownPositon", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
        this.f161078i = z16;
        SnsMethodCalculate.markEndTimeMs("setIsReportTouchDownPositon", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
    }

    public AdRoundedCornerFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f161076g = null;
        this.f161077h = 0;
        this.f161078i = false;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
        ViewConfiguration.get(context).getScaledTouchSlop();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout");
    }
}
