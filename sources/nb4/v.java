package nb4;

import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f309740d;

    public v(x xVar) {
        this.f309740d = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        im0.g mVar;
        int i16;
        StringBuilder sb6 = new StringBuilder();
        x xVar = this.f309740d;
        sb6.append(xVar.hashCode());
        sb6.append(' ');
        p0 p0Var = xVar.f309651d;
        sb6.append(p0Var.f165638c);
        sb6.append(" start do check crop rect");
        m2.j("MicroMsg.VLogVideoPlayer", sb6.toString(), null);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        km0.a aVar = new km0.a(p0Var.f165638c);
        om0.v vVar = new om0.v(aVar, false, 2, null);
        u uVar = new u(xVar, jElapsedRealtime, aVar);
        vVar.f320810c = uVar;
        try {
            boolean zC = eo.h.c(23);
            km0.a aVar2 = vVar.f320808a;
            try {
                if (zC) {
                    MediaFormat mediaFormat = aVar2.f291470e;
                    if (mediaFormat != null) {
                        j16 = jElapsedRealtime;
                        i16 = (int) mediaFormat.getLong("durationUs");
                    } else {
                        j16 = jElapsedRealtime;
                        i16 = 0;
                    }
                    if (i16 <= 0) {
                        MediaFormat mediaFormat2 = aVar2.f291471f;
                        i16 = mediaFormat2 != null ? (int) mediaFormat2.getLong("durationUs") : 0;
                    }
                    mVar = new im0.o(0L, i16 / 1000, vVar.f320808a, null, 0, false, new om0.s(vVar));
                } else {
                    j16 = jElapsedRealtime;
                    MediaFormat mediaFormat3 = aVar2.f291470e;
                    int i17 = mediaFormat3 != null ? (int) mediaFormat3.getLong("durationUs") : 0;
                    if (i17 <= 0) {
                        MediaFormat mediaFormat4 = aVar2.f291471f;
                        i17 = mediaFormat4 != null ? (int) mediaFormat4.getLong("durationUs") : 0;
                    }
                    mVar = new im0.m(0L, i17 / 1000, vVar.f320808a, null, 0, false, new om0.t(vVar));
                }
                vVar.f320809b = mVar;
            } catch (Exception e16) {
                e = e16;
                m2.n(vVar.f320814g, e, "start check init decoder error", new Object[0]);
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxCheckCropRectFailed", null);
                g0.INSTANCE.B(986L, 78L, 1L);
                uVar.invoke(null, vVar);
                vVar.f320815h = ah0.v.m("MediaCodecCheckVideoCropRect_decode", false, new om0.u(vVar));
                m2.j("MicroMsg.VLogVideoPlayer", xVar.hashCode() + " checkCropRect finish cost " + (SystemClock.elapsedRealtime() - j16) + "ms", null);
            }
        } catch (Exception e17) {
            e = e17;
            j16 = jElapsedRealtime;
        }
        vVar.f320815h = ah0.v.m("MediaCodecCheckVideoCropRect_decode", false, new om0.u(vVar));
        m2.j("MicroMsg.VLogVideoPlayer", xVar.hashCode() + " checkCropRect finish cost " + (SystemClock.elapsedRealtime() - j16) + "ms", null);
    }
}
