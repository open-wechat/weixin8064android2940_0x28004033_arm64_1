package com.tencent.mm.plugin.sns.ad.widget.shakead;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import js3.d;
import pw3.l0;
import wv3.b0;
import wv3.z;

/* loaded from: classes4.dex */
public class ShakeRandomEncoreView extends LinearLayout implements x {

    /* renamed from: d, reason: collision with root package name */
    public Context f154062d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f154063e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f154064f;

    /* renamed from: g, reason: collision with root package name */
    public d f154065g;

    /* renamed from: h, reason: collision with root package name */
    public b0 f154066h;

    /* renamed from: i, reason: collision with root package name */
    public wv3.x f154067i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f154068m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f154069n;

    public ShakeRandomEncoreView(Context context) {
        super(context);
        this.f154068m = false;
        this.f154069n = false;
        a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        setOrientation(0);
        setGravity(16);
        this.f154062d = context;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        LayoutInflater.from(context).inflate(R.layout.cq9, this);
        this.f154063e = (ImageView) findViewById(R.id.dga);
        TextView textView = (TextView) findViewById(R.id.dgb);
        this.f154064f = textView;
        l0.o0(textView, R.dimen.a_h);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        if (context instanceof y) {
            ((y) context).getLifecycle().a(this);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
    }

    public void b() {
        d dVar;
        SnsMethodCalculate.markStartTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        if (this.f154068m || this.f154069n) {
            m2.s("ShakeRandomEncoreView", "startListenShake, isUIPaused=" + this.f154069n + ", isDestroyed=" + this.f154068m, null);
            SnsMethodCalculate.markEndTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
            return;
        }
        b0 b0Var = this.f154066h;
        if (b0Var == null) {
            m2.s("ShakeRandomEncoreView", "startListenShake, shakeSensor==null", null);
            SnsMethodCalculate.markEndTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
            return;
        }
        if (!b0Var.c()) {
            m2.e("ShakeRandomEncoreView", "sensor not support", null);
            g0.INSTANCE.y(1572, 4);
            SnsMethodCalculate.markEndTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
            return;
        }
        g0.INSTANCE.y(1572, 3);
        if (!this.f154066h.b() && (dVar = this.f154065g) != null) {
            int i16 = dVar.f283942d;
            int i17 = dVar.f283943e;
            if (i16 < 8) {
                i16 = 8;
            }
            if (i17 < 10) {
                i17 = 10;
            }
            m2.j("ShakeRandomEncoreView", "startListenShake\uff0c min=" + i16 + ", max=" + i17, null);
            this.f154066h.d(new z(this, i16, i17));
        }
        SnsMethodCalculate.markEndTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("stopListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        b0 b0Var = this.f154066h;
        if (b0Var != null) {
            if (b0Var.b()) {
                m2.j("ShakeRandomEncoreView", "stopListenShake", null);
            }
            this.f154066h.e();
        }
        SnsMethodCalculate.markEndTimeMs("stopListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        super.onDetachedFromWindow();
        m2.j("ShakeRandomEncoreView", "onDetachedFromWindow", null);
        this.f154068m = true;
        c();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
    }

    @androidx.lifecycle.l0(m.ON_PAUSE)
    public void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        m2.j("ShakeRandomEncoreView", "onUIPause", null);
        this.f154069n = true;
        c();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
    }

    @androidx.lifecycle.l0(m.ON_RESUME)
    public void onUIResume() {
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        m2.j("ShakeRandomEncoreView", "onUIResume", null);
        this.f154069n = false;
        b();
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
    }

    public void setOnShakeListener(wv3.x xVar) {
        SnsMethodCalculate.markStartTimeMs("setOnShakeListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        this.f154067i = xVar;
        SnsMethodCalculate.markEndTimeMs("setOnShakeListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
    }

    public ShakeRandomEncoreView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f154068m = false;
        this.f154069n = false;
        a(context);
    }
}
