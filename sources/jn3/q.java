package jn3;

import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.tencent.mm.plugin.scanner.model.b1;
import com.tencent.mm.plugin.scanner.model.i1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public boolean f281509a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f281510b;

    /* renamed from: c, reason: collision with root package name */
    public o f281511c;

    /* renamed from: d, reason: collision with root package name */
    public n f281512d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f281513e;

    /* renamed from: f, reason: collision with root package name */
    public int f281514f;

    /* renamed from: g, reason: collision with root package name */
    public SensorManager f281515g;

    /* renamed from: h, reason: collision with root package name */
    public Sensor f281516h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f281517i;

    /* renamed from: j, reason: collision with root package name */
    public final p f281518j;

    /* renamed from: k, reason: collision with root package name */
    public float f281519k;

    /* renamed from: l, reason: collision with root package name */
    public float f281520l;

    /* renamed from: m, reason: collision with root package name */
    public float f281521m;

    /* renamed from: n, reason: collision with root package name */
    public float f281522n;

    /* renamed from: o, reason: collision with root package name */
    public float f281523o;

    /* renamed from: p, reason: collision with root package name */
    public float f281524p;

    /* renamed from: q, reason: collision with root package name */
    public double f281525q;

    /* renamed from: r, reason: collision with root package name */
    public long f281526r;

    /* renamed from: s, reason: collision with root package name */
    public long f281527s;

    /* renamed from: u, reason: collision with root package name */
    public static final q f281506u = new q();

    /* renamed from: t, reason: collision with root package name */
    public static int f281505t = hn3.a.f263434d;

    /* renamed from: v, reason: collision with root package name */
    public static volatile m f281507v = null;

    /* renamed from: w, reason: collision with root package name */
    public static volatile m f281508w = null;

    public q() {
        b1 b1Var = b1.f149490d;
        this.f281514f = 0;
        this.f281517i = false;
        this.f281518j = new p(this);
    }

    public static void e(i1 i1Var) {
        ((t0) t0.f344539d).h(i1Var, "ReIdAiScanImageDecodeQueue_decode_task");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(byte[] r17, android.graphics.Point r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jn3.q.a(byte[], android.graphics.Point, int, int, boolean):void");
    }

    public final void b(Point point, int i16, int i17, boolean z16, boolean z17) {
        if (this.f281510b) {
            m2.s("MicroMsg.ReIdAiScanImageDecodeQueue", "dealDecodeImage image is decoding", null);
            return;
        }
        if (f281507v == null) {
            m2.s("MicroMsg.ReIdAiScanImageDecodeQueue", "dealDecodeImage sPendingImage is null", null);
            return;
        }
        if (f281508w != null && f281507v.f281484a == f281508w.f281484a) {
            m2.s("MicroMsg.ReIdAiScanImageDecodeQueue", "dealDecodeImage image id is same, do not decode", null);
            return;
        }
        this.f281510b = true;
        n nVar = this.f281512d;
        if (nVar != null) {
            nVar.f281490e++;
        }
        if (z17) {
            e(new i(this, point, i16, i17, z16));
        } else {
            d(point, i16, i17, z16);
        }
    }

    public void c() {
        if (this.f281513e && hn3.a.f263440j) {
            if (this.f281515g == null) {
                this.f281515g = (SensorManager) a3.f181960a.getSystemService("sensor");
            }
            SensorManager sensorManager = this.f281515g;
            if (sensorManager != null && this.f281516h == null) {
                this.f281516h = sensorManager.getDefaultSensor(10);
            }
            if (this.f281515g == null || this.f281516h == null || this.f281517i) {
                return;
            }
            m2.j("MicroMsg.ReIdAiScanImageDecodeQueue", "startSensorShakeDetect", null);
            this.f281515g.registerListener(this.f281518j, this.f281516h, 3);
            this.f281517i = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0387 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.graphics.Point r24, int r25, int r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jn3.q.d(android.graphics.Point, int, int, boolean):void");
    }

    public final void f() {
        if (hn3.a.f263440j) {
            if (this.f281515g != null && this.f281517i) {
                m2.j("MicroMsg.ReIdAiScanImageDecodeQueue", "stopSensorShakeDetect", null);
                this.f281515g.unregisterListener(this.f281518j);
            }
            this.f281517i = false;
        }
    }
}
