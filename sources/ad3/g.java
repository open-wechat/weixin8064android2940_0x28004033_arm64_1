package ad3;

import android.hardware.SensorEvent;
import java.util.Arrays;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f2545a;

    /* renamed from: b, reason: collision with root package name */
    public long f2546b;

    public g(SensorEvent sensorEvent) {
        this.f2545a = new float[3];
        this.f2546b = 0L;
        a(sensorEvent);
    }

    public void a(SensorEvent sensorEvent) {
        float[] fArr;
        float[] fArr2 = this.f2545a;
        if (sensorEvent == null || (fArr = sensorEvent.values) == null) {
            Arrays.fill(fArr2, Float.NaN);
            this.f2546b = 0L;
            return;
        }
        if (fArr.length > 0) {
            fArr2[0] = fArr[0];
        }
        if (fArr.length > 1) {
            fArr2[1] = fArr[1];
        }
        if (fArr.length > 2) {
            fArr2[2] = fArr[2];
        }
        this.f2546b = sensorEvent.timestamp / 1000000;
    }

    public g() {
        float[] fArr = new float[3];
        this.f2545a = fArr;
        this.f2546b = 0L;
        Arrays.fill(fArr, Float.NaN);
        this.f2546b = 0L;
    }
}
