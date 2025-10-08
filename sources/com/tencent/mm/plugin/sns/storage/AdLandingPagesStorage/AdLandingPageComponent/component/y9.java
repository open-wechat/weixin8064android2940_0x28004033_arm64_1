package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class y9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z9 f156133d;

    public y9(z9 z9Var) {
        this.f156133d = z9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ForegroundColorSpan foregroundColorSpan;
        String str;
        String str2;
        StringBuilder sb6;
        String str3;
        Iterator it;
        AbsoluteSizeSpan absoluteSizeSpan;
        String str4 = "run";
        String str5 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp$1$1";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp$1$1");
        z9 z9Var = this.f156133d;
        ca caVar = z9Var.f156150d;
        int i16 = ca.f155389w;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        Bitmap bitmap = caVar.f155391t;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        Bitmap bitmap2 = z9Var.f156150d.f155392u;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        String str6 = "access$300";
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        SnsMethodCalculate.markStartTimeMs("drawChart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        nx3.x0 x0Var = (nx3.x0) caVar.w();
        RadarChart radarChart = caVar.f155390s;
        radarChart.getClass();
        SnsMethodCalculate.markStartTimeMs("clearData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        radarChart.f155273n = 0;
        radarChart.f155275p = null;
        radarChart.f155267e = null;
        SnsMethodCalculate.markEndTimeMs("clearData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        caVar.f155390s.setLatitudeNum(5);
        ox3.c cVar = new ox3.c();
        SnsMethodCalculate.markStartTimeMs("setGridChartType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323059a = 0;
        SnsMethodCalculate.markEndTimeMs("setGridChartType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        int color = Color.parseColor(x0Var.H);
        SnsMethodCalculate.markStartTimeMs(j61.q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323060b = 1442840575 & color;
        SnsMethodCalculate.markEndTimeMs(j61.q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        int i17 = ca.f155389w;
        SnsMethodCalculate.markStartTimeMs("setGridBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323061c = i17;
        SnsMethodCalculate.markEndTimeMs("setGridBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setGridBorderStrokeWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323065g = 1.0f;
        SnsMethodCalculate.markEndTimeMs("setGridBorderStrokeWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setBackgroundImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323075q = bitmap2;
        SnsMethodCalculate.markEndTimeMs("setBackgroundImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setGridLatitudeColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323062d = i17;
        SnsMethodCalculate.markEndTimeMs("setGridLatitudeColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setGridLongitudeColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323063e = i17;
        SnsMethodCalculate.markEndTimeMs("setGridLongitudeColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        Context context = caVar.f155306d;
        float fB = is4.a.b(context, 1);
        SnsMethodCalculate.markStartTimeMs("setGridStrokeWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323064f = fB;
        SnsMethodCalculate.markEndTimeMs("setGridStrokeWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setGridLabelColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323066h = -1;
        SnsMethodCalculate.markEndTimeMs("setGridLabelColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setGridLabelPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323068j = 30.0f;
        SnsMethodCalculate.markEndTimeMs("setGridLabelPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setGridLabelSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323067i = 40.0f;
        SnsMethodCalculate.markEndTimeMs("setGridLabelSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setBorderImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323071m = bitmap;
        SnsMethodCalculate.markEndTimeMs("setBorderImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        float f16 = x0Var.G;
        SnsMethodCalculate.markStartTimeMs("setBorderImgWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323072n = f16;
        SnsMethodCalculate.markEndTimeMs("setBorderImgWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        int color2 = Color.parseColor("#7feae9e2");
        SnsMethodCalculate.markStartTimeMs("setGridDotColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323073o = color2;
        SnsMethodCalculate.markEndTimeMs("setGridDotColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        int iB = is4.a.b(context, 1);
        SnsMethodCalculate.markStartTimeMs("setGridDotRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        cVar.f323074p = iB;
        SnsMethodCalculate.markEndTimeMs("setGridDotRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        caVar.f155390s.setGridStyle(cVar);
        ox3.b bVar = new ox3.b();
        SnsMethodCalculate.markStartTimeMs("setLayerBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        bVar.f323053a = i17;
        SnsMethodCalculate.markEndTimeMs("setLayerBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setLayerBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        bVar.f323054b = 1.0f;
        SnsMethodCalculate.markEndTimeMs("setLayerBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setLayerFillColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        bVar.f323055c = color & Integer.MAX_VALUE;
        SnsMethodCalculate.markEndTimeMs("setLayerFillColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        SnsMethodCalculate.markStartTimeMs("setLayerFillAlpha", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        bVar.f323056d = 127;
        SnsMethodCalculate.markEndTimeMs("setLayerFillAlpha", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        int color3 = Color.parseColor("#00fcff");
        SnsMethodCalculate.markStartTimeMs("setLayerDotColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        bVar.f323057e = color3;
        SnsMethodCalculate.markEndTimeMs("setLayerDotColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        int iB2 = is4.a.b(context, 2);
        SnsMethodCalculate.markStartTimeMs("setLayerDotRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        bVar.f323058f = iB2;
        SnsMethodCalculate.markEndTimeMs("setLayerDotRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(x0Var.I);
        ForegroundColorSpan foregroundColorSpan3 = new ForegroundColorSpan(x0Var.K);
        AbsoluteSizeSpan absoluteSizeSpan2 = new AbsoluteSizeSpan(x0Var.f315240J);
        AbsoluteSizeSpan absoluteSizeSpan3 = new AbsoluteSizeSpan(x0Var.L);
        ox3.a aVar = new ox3.a(bVar);
        StringBuilder sb7 = new StringBuilder();
        Iterator it5 = ((ArrayList) x0Var.N).iterator();
        while (it5.hasNext()) {
            nx3.w0 w0Var = (nx3.w0) it5.next();
            if (w0Var != null) {
                it = it5;
                sb7.delete(0, sb7.length());
                sb7.append(w0Var.f315236a);
                sb7.append(":");
                sb7.append(w0Var.f315237b);
                SpannableString spannableString = new SpannableString(sb7.toString());
                int length = w0Var.f315236a.length() + 1;
                Object[] objArr = {foregroundColorSpan2, absoluteSizeSpan2};
                foregroundColorSpan = foregroundColorSpan2;
                SnsMethodCalculate.markStartTimeMs("setSapn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
                str = str4;
                absoluteSizeSpan = absoluteSizeSpan2;
                int i18 = 0;
                while (i18 < 2) {
                    spannableString.setSpan(objArr[i18], 0, length, 18);
                    i18++;
                    str6 = str6;
                    str5 = str5;
                }
                str2 = str5;
                str3 = str6;
                int i19 = 0;
                SnsMethodCalculate.markEndTimeMs("setSapn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
                int length2 = w0Var.f315236a.length() + 1;
                int length3 = sb7.length();
                Object[] objArr2 = {foregroundColorSpan3, absoluteSizeSpan3};
                SnsMethodCalculate.markStartTimeMs("setSapn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
                while (i19 < 2) {
                    spannableString.setSpan(objArr2[i19], length2, length3, 18);
                    i19++;
                    sb7 = sb7;
                }
                sb6 = sb7;
                SnsMethodCalculate.markEndTimeMs("setSapn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
                aVar.put(spannableString, Float.valueOf(w0Var.f315238c));
            } else {
                foregroundColorSpan = foregroundColorSpan2;
                str = str4;
                str2 = str5;
                sb6 = sb7;
                str3 = str6;
                it = it5;
                absoluteSizeSpan = absoluteSizeSpan2;
            }
            str6 = str3;
            it5 = it;
            foregroundColorSpan2 = foregroundColorSpan;
            absoluteSizeSpan2 = absoluteSizeSpan;
            str4 = str;
            str5 = str2;
            sb7 = sb6;
        }
        String str7 = str4;
        String str8 = str5;
        String str9 = str6;
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        try {
            caVar.f155390s.setData((ox3.a[]) arrayList.toArray(new ox3.a[arrayList.size()]));
        } catch (Exception e16) {
            Log.getStackTraceString(e16);
        }
        RadarChart radarChart2 = caVar.f155390s;
        radarChart2.getClass();
        SnsMethodCalculate.markStartTimeMs("simultaneousLayersAllowed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        radarChart2.f155272m = 2;
        SnsMethodCalculate.markEndTimeMs("simultaneousLayersAllowed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarChart");
        SnsMethodCalculate.markEndTimeMs("drawChart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        SnsMethodCalculate.markEndTimeMs(str9, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdlandingRadarChartComp");
        SnsMethodCalculate.markEndTimeMs(str7, str8);
    }
}
