package com.tencent.matrix.trace.view;

import com.tencent.matrix.trace.view.FloatFrameView;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f34481a;

    /* renamed from: b, reason: collision with root package name */
    public final int f34482b;

    /* renamed from: c, reason: collision with root package name */
    public final int f34483c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatFrameView.LineChartView f34484d;

    public a(FloatFrameView.LineChartView lineChartView, int i16, int i17) {
        this.f34484d = lineChartView;
        this.f34481a = new float[]{lineChartView.f34479y, 0.0f, (((60 - i16) * lineChartView.f34480z) / 60.0f) + (lineChartView.getWidth() - lineChartView.f34480z), 0.0f};
        this.f34482b = i16;
        this.f34483c = i17;
    }
}
