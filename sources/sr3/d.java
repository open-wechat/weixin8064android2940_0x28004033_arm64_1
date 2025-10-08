package sr3;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class d implements b {

    /* renamed from: a */
    public final Sensor f358378a;

    /* renamed from: b */
    public final SensorManager f358379b;

    /* renamed from: c */
    public boolean f358380c = false;

    /* renamed from: d */
    public volatile long f358381d = 0;

    /* renamed from: e */
    public float f358382e = 0.0f;

    /* renamed from: f */
    public float f358383f = 0.0f;

    /* renamed from: g */
    public final SensorEventListener f358384g = new c(this);

    /* renamed from: h */
    public WeakReference f358385h;

    public d(Context context, Sensor sensor) {
        this.f358379b = (SensorManager) context.getSystemService("sensor");
        this.f358378a = sensor;
    }

    @Override // sr3.b
    public void a(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setOnTwistDegreeChangeListener", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
        this.f358385h = new WeakReference(aVar);
        SnsMethodCalculate.markEndTimeMs("setOnTwistDegreeChangeListener", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
    }

    @Override // sr3.b
    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
        boolean z16 = this.f358380c;
        SnsMethodCalculate.markEndTimeMs("isSensorEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
        return z16;
    }

    @Override // sr3.b
    public void reset() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
        this.f358382e = 0.0f;
        this.f358383f = 0.0f;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
    }

    @Override // sr3.b
    public void setEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
        if (this.f358378a == null) {
            SnsMethodCalculate.markEndTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
            return;
        }
        try {
            if (!z16) {
                this.f358379b.unregisterListener(this.f358384g);
                this.f358380c = false;
            } else if (!this.f358380c) {
                this.f358381d = 0L;
                this.f358379b.registerListener(this.f358384g, this.f358378a, 1);
                this.f358380c = true;
            }
        } catch (Throwable th6) {
            m2.e("TwistGravityImpl", "setEnabled exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setEnabled", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGravityImpl");
    }
}
