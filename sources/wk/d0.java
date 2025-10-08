package wk;

import android.media.AudioRecord;
import android.os.HandlerThread;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public class d0 extends f0 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f392556d;

    /* renamed from: e, reason: collision with root package name */
    public final int f392557e;

    /* renamed from: f, reason: collision with root package name */
    public int f392558f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f392559g = 12800;

    /* renamed from: h, reason: collision with root package name */
    public boolean f392560h = false;

    /* renamed from: i, reason: collision with root package name */
    public HandlerThread f392561i;

    /* renamed from: j, reason: collision with root package name */
    public q3 f392562j;

    /* renamed from: k, reason: collision with root package name */
    public final AudioRecord f392563k;

    /* renamed from: l, reason: collision with root package name */
    public final b0 f392564l;

    /* renamed from: m, reason: collision with root package name */
    public sn.b f392565m;

    /* renamed from: n, reason: collision with root package name */
    public c f392566n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f392567o;

    /* renamed from: p, reason: collision with root package name */
    public final byte[] f392568p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f392569q;

    /* renamed from: r, reason: collision with root package name */
    public Future f392570r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f392571s;

    public d0(AudioRecord audioRecord, boolean z16, int i16, c cVar, boolean z17) {
        int i17 = wd5.i.f391268b;
        this.f392561i = wd5.f.a("RecordModeAsyncRead_record", 5);
        this.f392564l = new b0(this);
        this.f392565m = null;
        this.f392567o = new Object();
        this.f392568p = new byte[0];
        this.f392569q = new Object();
        this.f392570r = null;
        this.f392571s = false;
        this.f392563k = audioRecord;
        this.f392556d = z16;
        this.f392557e = i16;
        this.f392566n = cVar;
        this.f392571s = z17;
    }

    @Override // wk.f0
    public boolean a() {
        int i16;
        boolean z16;
        m2.j("MicroMsg.RecordModeAsyncRead", b3.NAME, null);
        synchronized (this.f392569q) {
            this.f392558f = 1;
        }
        m2.j("MicroMsg.RecordModeAsyncRead", "[startRecord] dumpRunningTask:%s", ((rd5.t0) rd5.t0.f344540e).f());
        this.f392561i.start();
        q3 q3Var = new q3(this.f392561i.getLooper());
        this.f392562j = q3Var;
        q3Var.post(this.f392564l);
        this.f392562j.setLogging(false);
        if (true == this.f392571s) {
            this.f392565m = new sn.b();
            this.f392559g = this.f392557e * 20;
            m2.j("MicroMsg.RecordModeAsyncRead", "audioBuffer init mAudioBufferSize: " + this.f392559g, null);
            sn.b bVar = this.f392565m;
            int i17 = this.f392559g;
            bVar.getClass();
            if (i17 <= 0) {
                i16 = -1;
            } else {
                bVar.f357561c = new byte[i17];
                bVar.f357559a = i17;
                i16 = 0;
            }
            if (i16 != 0) {
                m2.e("MicroMsg.RecordModeAsyncRead", "audioBuffer init failed, error code = " + i16, null);
                z16 = false;
            } else {
                z16 = true;
            }
            if (!z16) {
                m2.e("MicroMsg.RecordModeAsyncRead", "initAudioBuffer failed", null);
                return false;
            }
            if (this.f392570r != null) {
                m2.e("MicroMsg.RecordModeAsyncRead", "startRecord failed : last record is NOT stopped now", null);
                return false;
            }
            this.f392570r = ((rd5.t0) rd5.t0.f344539d).e(new a0(this), 60L, 20L);
        }
        return true;
    }

    @Override // wk.f0
    public void b() {
        m2.j("MicroMsg.RecordModeAsyncRead", j3.NAME, null);
        synchronized (this.f392569q) {
            this.f392558f = 3;
            this.f392564l.f392554d = new z(this);
        }
        synchronized (this.f392568p) {
            this.f392568p.notify();
        }
    }

    @Override // wk.f0
    public void c(boolean z16) {
        this.f392560h = z16;
    }
}
