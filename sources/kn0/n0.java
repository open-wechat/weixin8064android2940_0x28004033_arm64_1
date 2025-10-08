package kn0;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import org.chromium.net.NetError;
import rd5.t0;

/* loaded from: classes13.dex */
public class n0 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public int f291647e;

    /* renamed from: g, reason: collision with root package name */
    public float f291649g;

    /* renamed from: h, reason: collision with root package name */
    public int f291650h;

    /* renamed from: p, reason: collision with root package name */
    public final Object f291655p;

    /* renamed from: q, reason: collision with root package name */
    public Runnable f291656q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ o0 f291657r;

    /* renamed from: f, reason: collision with root package name */
    public volatile int f291648f = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f291651i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f291652m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f291653n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f291654o = false;

    public n0(o0 o0Var) {
        this.f291657r = o0Var;
        Object obj = new Object();
        this.f291655p = obj;
        this.f291656q = null;
        synchronized (obj) {
            try {
                String strS = w6.s(o0Var.f291666g);
                o0Var.f291677r = (strS.endsWith("/") ? strS : strS.concat("/")) + "tempRotate.mp4";
            } catch (Exception e16) {
                m2.e("MicroMsg.X264YUVMP4MuxRecorder", "retrieve file name error: %s", e16.getMessage());
            }
        }
    }

    @Override // de5.g
    public String getKey() {
        return "SightCustomAsyncMediaRecorder_encode";
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        o0 o0Var = this.f291657r;
        if (o0Var.f291681v == -1) {
            o0Var.f291681v = Process.myTid();
            Process.setThreadPriority(Process.myTid(), -2);
            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "encodeTid: %s", Integer.valueOf(this.f291657r.f291681v));
        }
        synchronized (this.f291655p) {
            while (!this.f291652m) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int iTriggerEncode = SightVideoJNI.triggerEncode(this.f291647e, Math.max(0, this.f291648f), false);
                m2.j("MicroMsg.X264YUVMP4MuxRecorder", "ing: trgger encode use %dms, Encode index[%d, %d), threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(this.f291648f), Integer.valueOf(iTriggerEncode), Long.valueOf(Thread.currentThread().getId()));
                if (Math.abs(iTriggerEncode - this.f291648f) <= 5) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused) {
                        m2.e("MicroMsg.X264YUVMP4MuxRecorder", "thread sleep error", null);
                    }
                }
                this.f291648f = iTriggerEncode;
            }
            boolean z17 = x8.f182599a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!this.f291653n) {
                this.f291648f = SightVideoJNI.triggerEncode(this.f291647e, this.f291648f, true);
            }
            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "end: trgger encode use %dms, curEncode index %d, markCancel %B, threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Integer.valueOf(this.f291648f), Boolean.valueOf(this.f291653n), Long.valueOf(Thread.currentThread().getId()));
            if (!this.f291653n) {
                int iMax = Math.max(1000, this.f291650h);
                o0 o0Var2 = this.f291657r;
                int i16 = o0Var2.f291669j;
                int i17 = i16 > 0 ? i16 : iMax;
                float f16 = this.f291649g;
                float f17 = o0Var2.f291670k;
                float f18 = f17 > 0.0f ? f17 : f16;
                com.tencent.mm.plugin.sight.base.h hVar = o0Var2.D;
                String str = o0Var2.f291666g;
                int i18 = o0Var2.f291673n;
                VideoTransPara videoTransPara = o0Var2.B;
                o0Var2.f291664e = new w63.l0(hVar, str, f18, i18, i17, videoTransPara.f66761o, o0Var2.M, true, videoTransPara.K == 1);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                o0 o0Var3 = this.f291657r;
                boolean zA = ((w63.l0) o0Var3.f291664e).a(o0Var3.N);
                m2.j("MicroMsg.X264YUVMP4MuxRecorder", "mux used %sms, success: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3), Boolean.valueOf(zA));
                if (!zA) {
                    m2.e("MicroMsg.X264YUVMP4MuxRecorder", "mux failed!", null);
                    SightVideoJNI.releaseBigSightDataBufferLock(this.f291647e);
                    x3.h(new k0(this));
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264CaptureFailed", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 37L, 1L);
                    return;
                }
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264CaptureSuccess", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 39L, 1L);
                o0 o0Var4 = this.f291657r;
                boolean z18 = o0Var4.G;
                if ((z18 && o0Var4.f291682w) || ((!o0Var4.f291682w && !z18) || ((z18 && Math.abs(o0Var4.f291676q - o0Var4.H) == 0) || this.f291657r.H == 180))) {
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    o0 o0Var5 = this.f291657r;
                    boolean z19 = o0Var5.f291682w;
                    int i19 = (z19 || o0Var5.G) ? z19 ? o0Var5.H : 180 : o0Var5.f291676q;
                    if (o0Var5.H == 180 && !z19 && (i19 = i19 + 180) > 360) {
                        i19 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
                    }
                    if (i19 > 0) {
                        SightVideoJNI.tagRotateVideoVFS(o0Var5.f291666g, o0Var5.f291677r, i19);
                        m2.j("MicroMsg.X264YUVMP4MuxRecorder", "tagRotateVideo used %sms, cameraOrientation: %s, isLandscape: %s, deviceDegree: %s, rotateDegree: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime4), Integer.valueOf(this.f291657r.f291676q), Boolean.valueOf(this.f291657r.G), Integer.valueOf(this.f291657r.H), Integer.valueOf(i19));
                        o0 o0Var6 = this.f291657r;
                        String str2 = o0Var6.f291677r;
                        try {
                            w6.c(str2, o0Var6.f291666g);
                            ((t0) t0.f344539d).g(new m0(this, str2));
                            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "tag rotate used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime4));
                            try {
                                com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(this.f291657r.f291666g, true);
                                if (bVarC != null) {
                                    int i26 = bVarC.f152631b;
                                    int i27 = bVarC.f152634e;
                                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264CaptureResult, bitrate:" + i26 + ", fps:" + i27, null);
                                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                    g0Var.B(985L, 38L, (long) i26);
                                    g0Var.B(985L, 41L, (long) i27);
                                }
                            } catch (Exception unused2) {
                            }
                        } catch (Exception unused3) {
                            m2.e("MicroMsg.X264YUVMP4MuxRecorder", "stop, copy file error", null);
                            SightVideoJNI.releaseBigSightDataBufferLock(this.f291647e);
                            x3.h(new l0(this));
                            return;
                        }
                    }
                }
            }
            SightVideoJNI.releaseBigSightDataBufferLock(this.f291647e);
            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "all finish, callback: %s", this.f291656q);
            this.f291657r.reset();
            x3.h(this.f291656q);
            this.f291654o = true;
            o0 o0Var7 = this.f291657r;
            o0Var7.f291681v = -1;
            o0Var7.f291680u = -1;
        }
    }
}
