package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.AbsoluteLayout;
import android.widget.ListView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ss extends Animation {
    public final /* synthetic */ SnsTimeLineUI A;

    /* renamed from: d, reason: collision with root package name */
    public float f160603d;

    /* renamed from: e, reason: collision with root package name */
    public float f160604e;

    /* renamed from: g, reason: collision with root package name */
    public float f160606g;

    /* renamed from: o, reason: collision with root package name */
    public float f160611o;

    /* renamed from: p, reason: collision with root package name */
    public float f160612p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f160613q;

    /* renamed from: r, reason: collision with root package name */
    public int f160614r;

    /* renamed from: s, reason: collision with root package name */
    public final ListView f160615s;

    /* renamed from: f, reason: collision with root package name */
    public float f160605f = -1.0f;

    /* renamed from: h, reason: collision with root package name */
    public float f160607h = 50.0f;

    /* renamed from: i, reason: collision with root package name */
    public final float f160608i = 10.0f;

    /* renamed from: m, reason: collision with root package name */
    public float f160609m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    public float f160610n = 0.0f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f160616t = false;

    /* renamed from: u, reason: collision with root package name */
    public int f160617u = 0;

    /* renamed from: v, reason: collision with root package name */
    public float f160618v = 0.0f;

    /* renamed from: w, reason: collision with root package name */
    public float f160619w = 0.0f;

    /* renamed from: x, reason: collision with root package name */
    public final int f160620x = 600;

    /* renamed from: y, reason: collision with root package name */
    public float f160621y = 0.0f;

    /* renamed from: z, reason: collision with root package name */
    public float f160622z = 0.0f;

    public ss(SnsTimeLineUI snsTimeLineUI, ListView listView) {
        this.A = snsTimeLineUI;
        this.f160615s = listView;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        if (this.f160605f == -1.0f || this.f160604e < 0.1d) {
            SnsTimeLineUI snsTimeLineUI = this.A;
            this.f160605f = com.tencent.mm.sdk.platformtools.j.d(snsTimeLineUI, 70.0f);
            this.f160607h = com.tencent.mm.sdk.platformtools.j.d(snsTimeLineUI, 16.0f);
            this.f160603d = SnsTimeLineUI.V6(snsTimeLineUI).getWidth() / 2;
            this.f160604e = SnsTimeLineUI.V6(snsTimeLineUI).getHeight() / 2;
            float f16 = (-SnsTimeLineUI.V6(snsTimeLineUI).getHeight()) * 2;
            this.f160610n = f16;
            if (f16 == 0.0f) {
                this.f160610n = -com.tencent.mm.sdk.platformtools.j.d(snsTimeLineUI, 40.0f);
            }
            this.f160606g = this.f160610n;
            Boolean bool = SnsTimeLineUI.f157682v2;
            bool.booleanValue();
            this.f160609m = this.f160606g;
            if (!this.f160616t) {
                if (bool.booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RefreshAnim", "initState", null);
                }
                this.f160617u = ((AbsoluteLayout.LayoutParams) SnsTimeLineUI.V6(snsTimeLineUI).getLayoutParams()).y;
                this.f160618v = this.f160605f;
                this.f160619w = this.f160609m;
            }
            this.f160616t = true;
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("applyTransformation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        Boolean bool = SnsTimeLineUI.f157682v2;
        boolean zBooleanValue = bool.booleanValue();
        SnsTimeLineUI snsTimeLineUI = this.A;
        if (zBooleanValue) {
            SnsTimeLineUI.V6(snsTimeLineUI).getVisibility();
        }
        if (SnsTimeLineUI.V6(snsTimeLineUI).getVisibility() != 0) {
            SnsMethodCalculate.markEndTimeMs("applyTransformation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            return;
        }
        float duration = (f16 - this.f160611o) * getDuration();
        if (duration < 2.0f) {
            bool.booleanValue();
            SnsMethodCalculate.markEndTimeMs("applyTransformation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            return;
        }
        this.f160611o = f16;
        SnsTimeLineUI.V6(snsTimeLineUI).setImageResource(R.raw.friendactivity_refresh);
        SnsTimeLineUI.V6(snsTimeLineUI).setScaleType(y45.i2.MATRIX);
        if (getDuration() * f16 >= getDuration() - this.f160620x || this.f160613q) {
            AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) SnsTimeLineUI.V6(snsTimeLineUI).getLayoutParams();
            int i16 = layoutParams.y;
            float f17 = i16;
            float f18 = this.f160610n;
            if (f17 <= f18) {
                SnsMethodCalculate.markEndTimeMs("applyTransformation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
                return;
            }
            if (this.f160621y == 0.0f) {
                this.f160621y = (-f18) + i16;
                this.f160622z = i16;
                this.f160612p = f16;
            }
            float f19 = this.f160612p;
            float f26 = (f16 - f19) / (1.0f - f19);
            float f27 = this.f160621y * f26;
            float f28 = this.f160622z - f27;
            if (bool.booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RefreshAnim", "animcheck interpolatedTime y %s duration %s factor %s residualTime %s pass %s ", Float.valueOf(f28), Long.valueOf(getDuration()), Float.valueOf(f26), Float.valueOf(f27), Float.valueOf(this.f160612p * getDuration()));
            }
            if (layoutParams.y > f28) {
                layoutParams.y = (int) f28;
            }
            this.f160609m = layoutParams.y;
            SnsTimeLineUI.V6(snsTimeLineUI).setLayoutParams(layoutParams);
        } else {
            bool.booleanValue();
            SnsTimeLineUI.V6(snsTimeLineUI).getImageMatrix().postRotate(duration / 2.5f, this.f160603d, this.f160604e);
        }
        SnsTimeLineUI.V6(snsTimeLineUI).invalidate();
        SnsMethodCalculate.markEndTimeMs("applyTransformation", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("playLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        boolean zBooleanValue = SnsTimeLineUI.f157682v2.booleanValue();
        SnsTimeLineUI snsTimeLineUI = this.A;
        if (zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RefreshAnim", "play end vis: %d, sumY %f MAX_Y %f", Integer.valueOf(SnsTimeLineUI.V6(snsTimeLineUI).getVisibility()), Float.valueOf(this.f160609m), Float.valueOf(this.f160605f));
        }
        if (SnsTimeLineUI.V6(snsTimeLineUI).getVisibility() != 0) {
            SnsMethodCalculate.markEndTimeMs("playLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            return;
        }
        a();
        if (this.f160609m < this.f160605f - this.f160608i) {
            SnsMethodCalculate.markEndTimeMs("playLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            return;
        }
        SnsTimeLineUI.V6(snsTimeLineUI).clearAnimation();
        e(this.f160620x + 100);
        SnsTimeLineUI.V6(snsTimeLineUI).startAnimation(this);
        this.f160613q = false;
        SnsMethodCalculate.markEndTimeMs("playLoadEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("playLoading", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        SnsTimeLineUI.f157682v2.booleanValue();
        SnsTimeLineUI snsTimeLineUI = this.A;
        if (SnsTimeLineUI.V6(snsTimeLineUI).getVisibility() != 0) {
            SnsMethodCalculate.markEndTimeMs("playLoading", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            return;
        }
        a();
        this.f160609m = this.f160605f + 20.0f;
        AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) SnsTimeLineUI.V6(snsTimeLineUI).getLayoutParams();
        layoutParams.y = (int) this.f160605f;
        SnsTimeLineUI.V6(snsTimeLineUI).setLayoutParams(layoutParams);
        d();
        SnsMethodCalculate.markEndTimeMs("playLoading", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("setAcitonUp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        Boolean bool = SnsTimeLineUI.f157682v2;
        bool.booleanValue();
        SnsTimeLineUI snsTimeLineUI = this.A;
        if (SnsTimeLineUI.V6(snsTimeLineUI).getVisibility() != 0) {
            SnsMethodCalculate.markEndTimeMs("setAcitonUp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
            return;
        }
        a();
        SnsTimeLineUI.V6(snsTimeLineUI).clearAnimation();
        if (bool.booleanValue()) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.c4.b(true);
        }
        SnsTimeLineUI.V6(snsTimeLineUI).startAnimation(this);
        if (this.f160609m >= this.f160605f - this.f160608i) {
            e(20000L);
            this.f160613q = false;
        } else {
            e(this.f160620x + 100);
            this.f160613q = true;
        }
        SnsMethodCalculate.markEndTimeMs("setAcitonUp", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
    }

    public final void e(long j16) {
        SnsMethodCalculate.markStartTimeMs("setDurationTime", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        if (SnsTimeLineUI.f157682v2.booleanValue()) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.c4.b(true);
        }
        setDuration(j16);
        SnsMethodCalculate.markEndTimeMs("setDurationTime", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
    }

    @Override // android.view.animation.Animation
    public void initialize(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("initialize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        super.initialize(i16, i17, i18, i19);
        if (SnsTimeLineUI.f157682v2.booleanValue()) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RefreshAnim", "anim initialize %s", com.tencent.mm.sdk.platformtools.c4.b(true));
        }
        this.f160611o = 0.0f;
        this.f160612p = 0.0f;
        this.f160621y = 0.0f;
        this.f160622z = 0.0f;
        SnsMethodCalculate.markEndTimeMs("initialize", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
    }
}
