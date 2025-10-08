package ad3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes14.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final Sensor f2540a;

    /* renamed from: b, reason: collision with root package name */
    public final g f2541b = new g();

    /* renamed from: c, reason: collision with root package name */
    public boolean f2542c = false;

    /* renamed from: d, reason: collision with root package name */
    public final List f2543d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public long f2544e = 0;

    public f(Sensor sensor) {
        this.f2540a = sensor;
    }

    public void a(SensorEvent sensorEvent) {
        boolean z16;
        if (sensorEvent == null || sensorEvent.values == null || sensorEvent.timestamp <= 0) {
            z16 = true;
        } else if (this.f2542c) {
            z16 = false;
        } else {
            this.f2542c = true;
            z16 = true;
        }
        if (z16) {
            return;
        }
        long j16 = sensorEvent.timestamp / 1000000;
        long j17 = this.f2544e;
        long j18 = j16 - j17;
        if (j18 < 15) {
            return;
        }
        if (j18 == 20) {
            b(new g(sensorEvent));
            return;
        }
        g gVar = this.f2541b;
        long j19 = gVar.f2546b;
        if (!(0 != j19)) {
            if (j18 > 25) {
                b(new g(sensorEvent));
                return;
            } else {
                gVar.a(sensorEvent);
                return;
            }
        }
        long j26 = j17 + 20;
        if (Math.abs(j26 - j19) < Math.abs(j26 - j16)) {
            b(gVar);
        } else {
            b(new g(sensorEvent));
        }
    }

    public final void b(g gVar) {
        com.tencent.mm.normsg.h hVar = new com.tencent.mm.normsg.h();
        hVar.a(gVar.f2545a[0]);
        float[] fArr = gVar.f2545a;
        hVar.b(fArr[1]);
        hVar.c(fArr[2]);
        hVar.d(gVar.f2546b);
        ((ArrayList) this.f2543d).add(hVar);
        this.f2544e = gVar.f2546b;
        g gVar2 = this.f2541b;
        Arrays.fill(gVar2.f2545a, Float.NaN);
        gVar2.f2546b = 0L;
    }
}
