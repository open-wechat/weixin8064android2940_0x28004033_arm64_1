package sr3;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class f implements b {

    /* renamed from: a */
    public final Sensor f358387a;

    /* renamed from: b */
    public final SensorManager f358388b;

    /* renamed from: c */
    public boolean f358389c = false;

    /* renamed from: d */
    public volatile double f358390d = 0.0d;

    /* renamed from: e */
    public volatile long f358391e = 0;

    /* renamed from: f */
    public volatile long f358392f = 0;

    /* renamed from: g */
    public final SensorEventListener f358393g = new e(this);

    /* renamed from: h */
    public WeakReference f358394h;

    public f(Context context, Sensor sensor) {
        this.f358388b = (SensorManager) context.getSystemService("sensor");
        this.f358387a = sensor;
    }

    @Override // sr3.b
    public void a(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setOnTwistDegreeChangeListener", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
        this.f358394h = new WeakReference(aVar);
        SnsMethodCalculate.markEndTimeMs("setOnTwistDegreeChangeListener", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
    }

    @Override // sr3.b
    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
        boolean z16 = this.f358389c;
        SnsMethodCalculate.markEndTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
        return z16;
    }

    @Override // sr3.b
    public void reset() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
        this.f358391e = 0L;
        this.f358390d = 0.0d;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
    }

    @Override // sr3.b
    public void setEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
        if (this.f358387a == null) {
            SnsMethodCalculate.markEndTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            return;
        }
        try {
            if (!z16) {
                this.f358388b.unregisterListener(this.f358393g);
                this.f358389c = false;
            } else if (!this.f358389c) {
                this.f358392f = 0L;
                this.f358388b.registerListener(this.f358393g, this.f358387a, 1);
                this.f358389c = true;
            }
        } catch (Throwable th6) {
            m2.e("TwistGyrosImpl", "setEnabled exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
    }
}
