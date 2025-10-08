package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e5 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocationWidget f158453d;

    public e5(LocationWidget locationWidget) {
        this.f158453d = locationWidget;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        SnsMethodCalculate.markStartTimeMs("onGetLocation", "com.tencent.mm.plugin.sns.ui.LocationWidget$3");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("onGetLocation", "com.tencent.mm.plugin.sns.ui.LocationWidget$3");
            return true;
        }
        int i17 = LocationWidget.f156596J;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        this.f158453d.getClass();
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        ((i50.u) ((j50.x) bv4.n0.c(j50.x.class))).aa(2003, f16, f17, 0);
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("onGetLocation", "com.tencent.mm.plugin.sns.ui.LocationWidget$3");
        return false;
    }
}
