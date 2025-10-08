package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.widget.AbsoluteLayout;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class tr extends com.tencent.mm.plugin.sns.ui.widget.x2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f160661a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160662b;

    public tr(SnsTimeLineUI snsTimeLineUI) {
        this.f160662b = snsTimeLineUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.x2, com.tencent.mm.plugin.sns.ui.widget.v2
    public void a() {
        SnsMethodCalculate.markStartTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
        this.f160661a = true;
        SnsMethodCalculate.markEndTimeMs(w71.o.NAME, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.x2, com.tencent.mm.plugin.sns.ui.widget.v2
    public void b(boolean z16, int i16, int i17) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
        if (!z16 || !this.f160661a) {
            SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
            return;
        }
        SnsTimeLineUI snsTimeLineUI = this.f160662b;
        SnsTimeLineUI.h7(snsTimeLineUI);
        Boolean bool = SnsTimeLineUI.f157682v2;
        if (bool.booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "mUIAction.header.getTop %s originalHeaderTop %s distanceY %s", Integer.valueOf(SnsTimeLineUI.e7(snsTimeLineUI).f157766p.getTop()), Integer.valueOf(SnsTimeLineUI.P6(snsTimeLineUI).f160614r), Integer.valueOf(i16));
        }
        if ((i16 > 0 || SnsTimeLineUI.i7(snsTimeLineUI)) && ((SnsTimeLineUI.e7(snsTimeLineUI).f157766p.getTop() >= SnsTimeLineUI.P6(snsTimeLineUI).f160614r || i16 > 0) && !SnsTimeLineUI.e7(snsTimeLineUI).p())) {
            ss ssVarP6 = SnsTimeLineUI.P6(snsTimeLineUI);
            float f16 = i16;
            ssVarP6.getClass();
            SnsMethodCalculate.markStartTimeMs("setDistanceY", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            SnsTimeLineUI snsTimeLineUI2 = ssVarP6.A;
            ListView listView = ssVarP6.f160615s;
            if (listView != null) {
                if (listView.getFirstVisiblePosition() != 0) {
                    SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    snsTimeLineUI2.F7(8);
                    SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                } else if (SnsTimeLineUI.e7(snsTimeLineUI2).f157766p.getTop() >= SnsTimeLineUI.P6(snsTimeLineUI2).f160614r) {
                    SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    snsTimeLineUI2.F7(0);
                    SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                }
            }
            bool.booleanValue();
            if (SnsTimeLineUI.V6(snsTimeLineUI2).getVisibility() != 0) {
                SnsMethodCalculate.markEndTimeMs("setDistanceY", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            } else {
                SnsTimeLineUI.V6(snsTimeLineUI2).clearAnimation();
                ssVarP6.a();
                float f17 = ssVarP6.f160607h;
                float f18 = -f17;
                if (f16 <= f18) {
                    f16 = f18;
                }
                if (f16 < f17) {
                    f17 = f16;
                }
                if (f17 < 0.0f) {
                    ssVarP6.f160609m -= f17 * 2.0f;
                } else {
                    ssVarP6.f160609m -= f17 / 2.0f;
                }
                float f19 = ssVarP6.f160609m;
                float f26 = ssVarP6.f160606g;
                if (f19 < f26) {
                    ssVarP6.f160609m = f26;
                    f19 = f26;
                }
                float f27 = ssVarP6.f160605f;
                if (f19 > f27) {
                    ssVarP6.f160609m = f27;
                    f19 = f27;
                }
                bool.booleanValue();
                float f28 = f19 == ssVarP6.f160605f ? f17 * 2.0f : f17 * 5.0f;
                SnsTimeLineUI.V6(snsTimeLineUI2).setScaleType(y45.i2.MATRIX);
                SnsTimeLineUI.V6(snsTimeLineUI2).getImageMatrix().postRotate(f28, ssVarP6.f160603d, ssVarP6.f160604e);
                SnsTimeLineUI.V6(snsTimeLineUI2).setImageResource(R.raw.friendactivity_refresh);
                AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) SnsTimeLineUI.V6(snsTimeLineUI2).getLayoutParams();
                layoutParams.y = (int) f19;
                SnsTimeLineUI.V6(snsTimeLineUI2).setLayoutParams(layoutParams);
                SnsTimeLineUI.V6(snsTimeLineUI2).invalidate();
                SnsMethodCalculate.markEndTimeMs("setDistanceY", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            }
        }
        SnsTimeLineUI.O6(snsTimeLineUI).g();
        snsTimeLineUI.d1();
        SnsTimeLineUI.O6(snsTimeLineUI).f159699n.d();
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.x2, com.tencent.mm.plugin.sns.ui.widget.v2
    public void d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
        boolean z17 = false;
        this.f160661a = false;
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
            return;
        }
        SnsTimeLineUI snsTimeLineUI = this.f160662b;
        if (SnsTimeLineUI.e7(snsTimeLineUI).o()) {
            if (!SnsTimeLineUI.e7(snsTimeLineUI).p()) {
                SnsTimeLineUI.P6(snsTimeLineUI).d();
            }
            boolean z18 = !SnsTimeLineUI.i7(snsTimeLineUI);
            SnsMethodCalculate.markStartTimeMs("access$3602", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            snsTimeLineUI.f157708u1 = z18;
            SnsMethodCalculate.markEndTimeMs("access$3602", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            ss ssVarP6 = SnsTimeLineUI.P6(snsTimeLineUI);
            ssVarP6.getClass();
            SnsMethodCalculate.markStartTimeMs("isPullToMax", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            if (((AbsoluteLayout.LayoutParams) SnsTimeLineUI.V6(ssVarP6.A).getLayoutParams()) != null && r7.y == ssVarP6.f160605f) {
                z17 = true;
            }
            SnsMethodCalculate.markEndTimeMs("isPullToMax", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            if (z17) {
                SnsUIAction snsUIActionE7 = SnsTimeLineUI.e7(snsTimeLineUI);
                snsUIActionE7.getClass();
                SnsMethodCalculate.markStartTimeMs("topLoadData", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                snsUIActionE7.f157774x.h();
                SnsMethodCalculate.markEndTimeMs("topLoadData", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            }
        }
        if (SnsTimeLineUI.e7(snsTimeLineUI).n()) {
            SnsTimeLineUI.e7(snsTimeLineUI).h();
        }
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$55");
    }
}
