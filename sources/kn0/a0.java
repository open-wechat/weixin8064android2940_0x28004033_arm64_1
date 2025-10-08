package kn0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f291598d;

    public a0(c0 c0Var) {
        this.f291598d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f291598d.f291600a) {
            boolean z16 = c0.z(this.f291598d);
            m2.j("MicroMsg.Media.X264MP4MuxRecorder", "stopImpl result: %s", Boolean.valueOf(z16));
            if (z16) {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264CaptureSuccess", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 39L, 1L);
                c0 c0Var = this.f291598d;
                c0.A(c0Var, s63.d.p(c0Var.f291602c));
                try {
                    com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(this.f291598d.f291602c, true);
                    if (bVarC != null) {
                        int i16 = bVarC.f152631b;
                        int i17 = bVarC.f152634e;
                        m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264CaptureResult, bitrate:" + i16 + ", fps:" + i17, null);
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.B(985L, 38L, (long) i16);
                        g0Var.B(985L, 41L, (long) i17);
                    }
                } catch (Exception unused) {
                }
                if (this.f291598d.C != null) {
                    m2.j("MicroMsg.Media.X264MP4MuxRecorder", "call stopCallback", null);
                    x3.h(this.f291598d.C);
                }
            } else {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264CaptureFailed", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(985L, 37L, 1L);
                this.f291598d.f291617r.c();
                if (this.f291598d.B != null) {
                    x3.h(new z(this));
                }
            }
            long j16 = um0.p.f374275b;
            if (j16 > 0) {
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markX264WaitStop, waitTime:" + jElapsedRealtime, null);
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.B(985L, 34L, jElapsedRealtime);
                g0Var2.B(985L, 35L, 1L);
                um0.p.f374275b = -1L;
            }
        }
    }
}
