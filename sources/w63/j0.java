package w63;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class j0 extends de5.b {

    /* renamed from: e */
    public int f389257e;

    /* renamed from: g */
    public float f389259g;

    /* renamed from: h */
    public int f389260h;

    /* renamed from: p */
    public final Object f389265p;

    /* renamed from: q */
    public Runnable f389266q;

    /* renamed from: r */
    public final /* synthetic */ k0 f389267r;

    /* renamed from: f */
    public volatile int f389258f = 0;

    /* renamed from: i */
    public boolean f389261i = false;

    /* renamed from: m */
    public boolean f389262m = false;

    /* renamed from: n */
    public boolean f389263n = false;

    /* renamed from: o */
    public boolean f389264o = false;

    public j0(k0 k0Var) {
        this.f389267r = k0Var;
        Object obj = new Object();
        this.f389265p = obj;
        this.f389266q = null;
        synchronized (obj) {
            try {
                String strS = w6.s(k0Var.f389275g);
                k0Var.f389286r = (strS.endsWith("/") ? strS : strS.concat("/")) + "tempRotate.mp4";
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightFFMpegRecorder", "retrieve file name error: %s", e16.getMessage());
            }
        }
    }

    @Override // de5.g
    public String getKey() {
        return "MicroMsg.MMSightFFMpegRecorder";
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        k0 k0Var = this.f389267r;
        if (k0Var.f389290v == -1) {
            k0Var.f389290v = Process.myTid();
            Process.setThreadPriority(Process.myTid(), -2);
            m2.j("MicroMsg.MMSightFFMpegRecorder", "encodeTid: %s", Integer.valueOf(this.f389267r.f389290v));
        }
        synchronized (this.f389265p) {
            while (!this.f389262m) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int iTriggerEncode = SightVideoJNI.triggerEncode(this.f389257e, Math.max(0, this.f389258f), false);
                m2.j("MicroMsg.MMSightFFMpegRecorder", "ing: trgger encode use %dms, Encode index[%d, %d), threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(this.f389258f), Integer.valueOf(iTriggerEncode), Long.valueOf(Thread.currentThread().getId()));
                if (Math.abs(iTriggerEncode - this.f389258f) <= 5) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused) {
                        m2.e("MicroMsg.MMSightFFMpegRecorder", "thread sleep error", null);
                    }
                }
                this.f389258f = iTriggerEncode;
            }
            boolean z17 = x8.f182599a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!this.f389263n) {
                this.f389258f = SightVideoJNI.triggerEncode(this.f389257e, this.f389258f, true);
            }
            m2.j("MicroMsg.MMSightFFMpegRecorder", "end: trgger encode use %dms, curEncode index %d, markCancel %B, threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Integer.valueOf(this.f389258f), Boolean.valueOf(this.f389263n), Long.valueOf(Thread.currentThread().getId()));
            if (!this.f389263n) {
                int iMax = Math.max(1000, this.f389260h);
                k0 k0Var2 = this.f389267r;
                int i16 = k0Var2.f389278j;
                int i17 = i16 > 0 ? i16 : iMax;
                float f16 = this.f389259g;
                float f17 = k0Var2.f389279k;
                float f18 = f17 > 0.0f ? f17 : f16;
                com.tencent.mm.plugin.sight.base.h hVar = new com.tencent.mm.plugin.sight.base.h(this.f389257e);
                k0 k0Var3 = this.f389267r;
                k0Var2.f389273e = new l0(hVar, k0Var3.f389275g, f18, k0Var3.f389282n, i17, k0Var3.A.f66761o, false, true, false);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                k0 k0Var4 = this.f389267r;
                n nVar = k0Var4.f389273e;
                k0Var4.getClass();
                boolean zA = ((l0) nVar).a(false);
                m2.j("MicroMsg.MMSightFFMpegRecorder", "mux used %sms, success: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3), Boolean.valueOf(zA));
                if (!zA) {
                    m2.e("MicroMsg.MMSightFFMpegRecorder", "mux failed!", null);
                    SightVideoJNI.releaseBigSightDataBufferLock(this.f389257e);
                    x3.h(new g0(this));
                    m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markFFMpegCaptureMuxError", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 30L, 1L, false);
                    return;
                }
                k0 k0Var5 = this.f389267r;
                boolean z18 = k0Var5.F;
                if ((z18 && k0Var5.f389291w) || ((!k0Var5.f389291w && !z18) || ((z18 && Math.abs(k0Var5.f389285q - k0Var5.G) == 0) || this.f389267r.G == 180))) {
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    k0 k0Var6 = this.f389267r;
                    boolean z19 = k0Var6.f389291w;
                    int i18 = (z19 || k0Var6.F) ? z19 ? k0Var6.G : 180 : k0Var6.f389285q;
                    if (k0Var6.G == 180 && !z19 && (i18 = i18 + 180) > 360) {
                        i18 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
                    }
                    if (i18 > 0) {
                        SightVideoJNI.tagRotateVideoVFS(k0Var6.f389275g, k0Var6.f389286r, i18);
                        m2.j("MicroMsg.MMSightFFMpegRecorder", "tagRotateVideo used %sms, cameraOrientation: %s, isLandscape: %s, deviceDegree: %s, rotateDegree: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime4), Integer.valueOf(this.f389267r.f389285q), Boolean.valueOf(this.f389267r.F), Integer.valueOf(this.f389267r.G), Integer.valueOf(i18));
                        k0 k0Var7 = this.f389267r;
                        String str = k0Var7.f389286r;
                        try {
                            w6.c(str, k0Var7.f389275g);
                            ot4.d.b(new i0(this, str), "BigSightFFMpegRecorder_tagRotate_after_process");
                            m2.j("MicroMsg.MMSightFFMpegRecorder", "tag rotate used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime4));
                        } catch (Exception unused2) {
                            m2.e("MicroMsg.MMSightFFMpegRecorder", "stop, copy file error", null);
                            SightVideoJNI.releaseBigSightDataBufferLock(this.f389257e);
                            x3.h(new h0(this));
                            return;
                        }
                    }
                }
            }
            SightVideoJNI.releaseBigSightDataBufferLock(this.f389257e);
            m2.j("MicroMsg.MMSightFFMpegRecorder", "all finish, callback: %s", this.f389266q);
            this.f389267r.reset();
            x3.h(this.f389266q);
            this.f389264o = true;
            k0 k0Var8 = this.f389267r;
            k0Var8.f389290v = -1;
            k0Var8.f389289u = -1;
        }
    }
}
