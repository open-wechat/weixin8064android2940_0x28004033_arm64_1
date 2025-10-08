package com.tencent.mm.plugin.sns.ad.widget.countdown;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import bv3.e0;
import bv3.f0;
import bv3.y0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import nv3.a;
import nv3.d;
import nv3.e;
import pw3.p;

/* loaded from: classes4.dex */
public class CountDownTimerLayout extends LinearLayout implements x, d {

    /* renamed from: d, reason: collision with root package name */
    public TextView f153744d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f153745e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f153746f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f153747g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f153748h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f153749i;

    /* renamed from: m, reason: collision with root package name */
    public long f153750m;

    /* renamed from: n, reason: collision with root package name */
    public a f153751n;

    public CountDownTimerLayout(Context context) {
        super(context);
        this.f153749i = true;
        this.f153750m = -1L;
        b(context);
    }

    private void setDateTime(e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("setDateTime", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        if (e0Var == null) {
            m2.s("SnsAd.CountDownTimerLayout", "the date time is null!!", null);
            SnsMethodCalculate.markEndTimeMs("setDateTime", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
            return;
        }
        if (e0Var.f18254a > 0) {
            y0.o(this.f153745e, true);
            y0.o(this.f153744d, true);
            c(this.f153745e, String.valueOf(e0Var.f18254a));
        } else {
            y0.o(this.f153745e, false);
            y0.o(this.f153744d, false);
        }
        c(this.f153746f, f0.a(e0Var.f18255b));
        c(this.f153747g, f0.a(e0Var.f18256c));
        c(this.f153748h, f0.a(e0Var.f18257d));
        SnsMethodCalculate.markEndTimeMs("setDateTime", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    @Override // nv3.d
    public void a(long j16, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("onCountDownTimeChanged", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        try {
            this.f153750m = j16;
            SnsMethodCalculate.markStartTimeMs("isAlive", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
            boolean zIsAttachedToWindow = isAttachedToWindow();
            SnsMethodCalculate.markEndTimeMs("isAlive", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
            if (zIsAttachedToWindow && this.f153749i) {
                setDateTime(e0Var);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onCountDownTimeChanged", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    public void b(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        try {
            LayoutInflater.from(getContext()).inflate(R.layout.cqg, this);
            this.f153751n = new a(this);
            this.f153744d = (TextView) findViewById(R.id.n26);
            this.f153745e = (TextView) findViewById(R.id.f43199n25);
            this.f153746f = (TextView) findViewById(R.id.n27);
            this.f153747g = (TextView) findViewById(R.id.n28);
            this.f153748h = (TextView) findViewById(R.id.n29);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    public final void c(TextView textView, String str) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        if (textView != null) {
            textView.setText(str);
        }
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    @l0(m.ON_STOP)
    public final void doPause(y yVar) {
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        try {
            this.f153749i = false;
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    @l0(m.ON_RESUME)
    public final void doResume(y yVar) {
        SnsMethodCalculate.markStartTimeMs("doResume", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        try {
            this.f153749i = true;
            SnsMethodCalculate.markStartTimeMs("resumeDateTime", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
            if (this.f153749i) {
                SnsMethodCalculate.markStartTimeMs("isAlive", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
                boolean zIsAttachedToWindow = isAttachedToWindow();
                SnsMethodCalculate.markEndTimeMs("isAlive", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
                if (zIsAttachedToWindow) {
                    long j16 = this.f153750m;
                    if (j16 >= 0) {
                        SnsMethodCalculate.markStartTimeMs("toDateTime", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
                        e0 e0VarD = f0.d(j16, null);
                        SnsMethodCalculate.markEndTimeMs("toDateTime", "com.tencent.mm.plugin.sns.ad.utils.DateTimeUtil");
                        setDateTime(e0VarD);
                    }
                    SnsMethodCalculate.markEndTimeMs("resumeDateTime", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
                } else {
                    SnsMethodCalculate.markEndTimeMs("resumeDateTime", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("resumeDateTime", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doResume", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    @Override // nv3.d
    public e getCountDownVM() {
        SnsMethodCalculate.markStartTimeMs("getCountDownVM", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        SnsMethodCalculate.markEndTimeMs("getCountDownVM", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        super.onAttachedToWindow();
        try {
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                ((FragmentActivity) context).getLifecycle().a(this);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
        super.onDetachedFromWindow();
        try {
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                ((FragmentActivity) context).getLifecycle().c(this);
            }
            e countDownVM = getCountDownVM();
            a aVar = this.f153751n;
            if (aVar != null) {
                aVar.b(countDownVM);
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.CountDownTimerLayout", "onDetachedFromWindow, exp=" + th6, null);
            p.c("CountDownTimerLayout, stopCountDown", new RuntimeException("stopCountDown"));
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.countdown.CountDownTimerLayout");
    }

    public CountDownTimerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153749i = true;
        this.f153750m = -1L;
        b(context);
    }

    public CountDownTimerLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153749i = true;
        this.f153750m = -1L;
        b(context);
    }

    public CountDownTimerLayout(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f153749i = true;
        this.f153750m = -1L;
        b(context);
    }
}
