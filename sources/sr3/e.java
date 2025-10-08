package sr3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;
import android.os.Message;
import aw3.t;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class e implements SensorEventListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f358386d;

    public e(f fVar) {
        this.f358386d = fVar;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
        SnsMethodCalculate.markStartTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl$1");
        SnsMethodCalculate.markEndTimeMs("onAccuracyChanged", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl$1");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        a aVar;
        SnsMethodCalculate.markStartTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl$1");
        if (sensorEvent.sensor.getType() == 4) {
            long jFloor = (long) Math.floor(sensorEvent.values[2] * 1000000.0f);
            f fVar = this.f358386d;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            long j16 = fVar.f358392f;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            if (j16 == 0 && jFloor != 0) {
                f fVar2 = this.f358386d;
                SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                fVar2.f358392f = jFloor;
                SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            }
            f fVar3 = this.f358386d;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            long j17 = fVar3.f358392f;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            if (j17 == jFloor) {
                SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl$1");
                return;
            }
            f fVar4 = this.f358386d;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            long j18 = fVar4.f358391e;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            if (j18 != 0) {
                long j19 = sensorEvent.timestamp;
                f fVar5 = this.f358386d;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                long j26 = fVar5.f358391e;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                float f16 = (j19 - j26) * 1.0E-9f;
                f fVar6 = this.f358386d;
                long j27 = sensorEvent.timestamp;
                SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                fVar6.f358391e = j27;
                SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                float fAbs = Math.abs(sensorEvent.values[2]);
                f fVar7 = this.f358386d;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                WeakReference weakReference = fVar7.f358394h;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                if (weakReference != null) {
                    f fVar8 = this.f358386d;
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                    WeakReference weakReference2 = fVar8.f358394h;
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                    aVar = (a) weakReference2.get();
                } else {
                    aVar = null;
                }
                if (fAbs >= 5.0f) {
                    if (aVar != null) {
                        SnsMethodCalculate.markStartTimeMs("onLargeAcceleration", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$3");
                        TwistCoverView twistCoverView = ((t) aVar).f10184a;
                        int i16 = TwistCoverView.C;
                        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                        Handler handler = twistCoverView.f154146y;
                        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                        Message.obtain(handler, 3).sendToTarget();
                        SnsMethodCalculate.markEndTimeMs("onLargeAcceleration", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$3");
                    } else {
                        m2.e("TwistGyrosImpl", "listener is null, release sensor", null);
                        this.f358386d.setEnabled(false);
                    }
                    SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl$1");
                    return;
                }
                f fVar9 = this.f358386d;
                double d16 = sensorEvent.values[2] * f16;
                SnsMethodCalculate.markStartTimeMs("access$318", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                fVar9.f358390d += d16;
                SnsMethodCalculate.markEndTimeMs("access$318", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                f fVar10 = this.f358386d;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                double d17 = fVar10.f358390d;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                float degrees = (float) Math.toDegrees(d17);
                if (aVar != null) {
                    ((t) aVar).a(0.0f, degrees);
                } else {
                    m2.e("TwistGyrosImpl", "listener is null, release sensor", null);
                    this.f358386d.setEnabled(false);
                }
            } else {
                f fVar11 = this.f358386d;
                long j28 = sensorEvent.timestamp;
                SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
                fVar11.f358391e = j28;
                SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSensorChanged", "com.tencent.mm.plugin.sns.ad.helper.twist.TwistGyrosImpl$1");
    }
}
