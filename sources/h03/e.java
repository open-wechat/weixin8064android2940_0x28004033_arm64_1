package h03;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.wxmm.v2helper;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class e implements SensorEventListener {

    /* renamed from: d, reason: collision with root package name */
    public double f257244d;

    /* renamed from: e, reason: collision with root package name */
    public long f257245e = 200;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        a aVar;
        if (sensorEvent == null || sensorEvent.sensor.getType() != 3) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f257245e;
        float f16 = sensorEvent.values[0];
        if (f16 <= 0.0f) {
            f16 += (((((int) f16) * (-1)) / v2helper.VOIP_ENC_HEIGHT_LV1) + 1) * v2helper.VOIP_ENC_HEIGHT_LV1;
        }
        float f17 = f16 % v2helper.VOIP_ENC_HEIGHT_LV1;
        if (jCurrentTimeMillis > 200) {
            double d16 = f17;
            if (Math.abs(d16 - this.f257244d) > 3) {
                Iterator it = f.f257247b.iterator();
                while (it.hasNext()) {
                    LiteAppMapView liteAppMapView = ((r) ((d) it.next())).f257261a;
                    if (liteAppMapView.f135478h && !liteAppMapView.G && (aVar = liteAppMapView.F) != null) {
                        double d17 = aVar.f257235j ? aVar.f257233h : d16;
                        Marker marker = aVar.f257227b;
                        if (marker != null) {
                            marker.setRotation((float) d17);
                        }
                    }
                }
                this.f257244d = d16;
                this.f257245e = System.currentTimeMillis();
            }
        }
    }
}
