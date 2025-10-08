package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view;

import android.content.Context;
import android.text.Spannable;
import android.util.AttributeSet;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.baseview.Chart;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import ox3.c;
import px3.a;

/* loaded from: classes4.dex */
public class RadarChart extends Chart {

    /* renamed from: d, reason: collision with root package name */
    public final Context f155266d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f155267e;

    /* renamed from: f, reason: collision with root package name */
    public c f155268f;

    /* renamed from: g, reason: collision with root package name */
    public RadarGrid f155269g;

    /* renamed from: h, reason: collision with root package name */
    public RadarDataLayer[] f155270h;

    /* renamed from: i, reason: collision with root package name */
    public a f155271i;

    /* renamed from: m, reason: collision with root package name */
    public int f155272m;

    /* renamed from: n, reason: collision with root package name */
    public int f155273n;

    /* renamed from: o, reason: collision with root package name */
    public int f155274o;

    /* renamed from: p, reason: collision with root package name */
    public Spannable[] f155275p;

    /* renamed from: q, reason: collision with root package name */
    public final float f155276q;

    public RadarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f155268f = new c();
        this.f155272m = 3;
        this.f155273n = 0;
        this.f155274o = 4;
        this.f155276q = 1.0f;
        this.f155266d = context;
    }

    public c getGridStyle() {
        SnsMethodCalculate.markStartTimeMs("getGridStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        RadarGrid radarGrid = this.f155269g;
        if (radarGrid == null) {
            c cVar = this.f155268f;
            SnsMethodCalculate.markEndTimeMs("getGridStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
            return cVar;
        }
        this.f155268f = radarGrid.getGridStyle();
        c gridStyle = this.f155269g.getGridStyle();
        SnsMethodCalculate.markEndTimeMs("getGridStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        return gridStyle;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        int childCount = getChildCount();
        for (int i26 = 0; i26 < childCount; i26++) {
            getChildAt(i26).layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0074 A[LOOP:2: B:14:0x002e->B:28:0x0074, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0077 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setData(ox3.a... r13) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart.setData(ox3.a[]):void");
    }

    public void setGridStyle(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setGridStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        this.f155268f = cVar;
        RadarGrid radarGrid = this.f155269g;
        if (radarGrid != null) {
            radarGrid.setGridStyle(cVar);
        }
        SnsMethodCalculate.markEndTimeMs("setGridStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
    }

    public void setLatitudeNum(int i16) {
        SnsMethodCalculate.markStartTimeMs("setLatitudeNum", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        this.f155274o = i16;
        SnsMethodCalculate.markEndTimeMs("setLatitudeNum", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
    }

    public RadarChart(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f155268f = new c();
        this.f155272m = 3;
        this.f155273n = 0;
        this.f155274o = 4;
        this.f155276q = 1.0f;
        this.f155266d = context;
    }
}
