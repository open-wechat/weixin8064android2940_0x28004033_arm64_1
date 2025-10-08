package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes7.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final z0 f271709a = new z0();

    public final synchronized void a(CancellationSignal cancellationSignal) {
        boolean z16;
        boolean z17;
        boolean z18;
        try {
            if (cancellationSignal == null) {
                m2.j("MicroMsg.ReportImageAndVideoService", "scanImageVideoDetail, cs null, return", null);
                return;
            }
            if (vs4.c.a()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (!(z16 || kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_image_video_detail_scan", "0", false, true)))) {
                m2.j("MicroMsg.ReportImageAndVideoService", "imageVideoDetailScanExpt false, return", null);
                return;
            }
            try {
                long jP = r4.G().p("LastCompressC2CImageTime", 0L);
                if (vs4.c.a()) {
                    z17 = true;
                } else {
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z17 = false;
                }
                if (z17 || System.currentTimeMillis() - jP >= 604800000) {
                    ((rd5.t0) rd5.t0.f344539d).h(new x0(cancellationSignal), "scanC2CImage");
                } else {
                    m2.j("MicroMsg.ReportImageAndVideoService", "Skip scanC2CImage", null);
                }
                long jP2 = r4.G().p("LastCompressC2CVideoTime", 0L);
                if (vs4.c.a()) {
                    z18 = true;
                } else {
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z18 = false;
                }
                if (z18 || System.currentTimeMillis() - jP2 >= 604800000) {
                    ((rd5.t0) rd5.t0.f344539d).h(new y0(cancellationSignal), "scanC2CVideo");
                } else {
                    m2.j("MicroMsg.ReportImageAndVideoService", "Skip scanC2CVideo", null);
                }
                if (System.currentTimeMillis() - r4.G().p("scanAppMessageThumbTime", 0L) < 604800000) {
                    m2.j("MicroMsg.ReportImageAndVideoService", "Skip scanAppMessageThumb", null);
                } else {
                    ((rd5.t0) rd5.t0.f344539d).h(new w0(cancellationSignal), "scanAppMessageThumb");
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.ReportImageAndVideoService", "scanImageVideoDetail error = " + th6.getMessage(), null);
                ql3.f.INSTANCE.c(21019, 0, 0, 34, th6.getMessage(), "scanImageVideoDetail-error");
            }
        } catch (Throwable th7) {
            throw th7;
        }
    }
}
