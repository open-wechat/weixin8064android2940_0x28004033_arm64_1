package o71;

import android.content.Context;
import com.google.android.exoplayer2.Format;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.io.IOException;

/* loaded from: classes15.dex */
public class n implements t8.i, t8.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f317039d;

    public n(x xVar, k kVar) {
        this.f317039d = xVar;
    }

    @Override // t8.i
    public void B(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18) {
    }

    @Override // t8.i
    public void a(int i16, Format format, int i17, Object obj, long j16) {
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "[TRACE_ADAPTIVE] onDownstreamFormatChanged, trackType:%s, trackFormat:%s, mediaTimeMs:%s", Integer.valueOf(i16), format, Long.valueOf(j16));
        this.f317039d.C(format.f25704d);
    }

    @Override // t8.i
    public void c(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
    }

    @Override // t8.i
    public void n(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26, IOException iOException, boolean z16) {
        x xVar = this.f317039d;
        xVar.A.n(nVar, i16, i17, format, i18, obj, j16, j17, j18, j19, j26, iOException, z16);
        m2.n("MicroMsg.SameLayer.ExoMediaPlayer", iOException, "onLoadError1, IOException, dataSpec:%s, trackType:%s, trackFormat:%s, mediaStartTimeMs:%s, mediaEndTimeMs:%s, elapsedRealtimeMs:%s, loadDurationMs:%s, bytesLoaded:%s, wasCanceled:%s", nVar, Integer.valueOf(i17), format, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j26), Boolean.valueOf(z16));
        int i19 = xVar.U + 1;
        xVar.U = i19;
        if (6 <= i19) {
            Context context = xVar.f317048q;
            q71.a aVar = z.f317062a;
            if (!w4.s(context)) {
                xVar.D(TXLiteAVCode.ERR_BGM_INVALID_URL, -2);
            }
        }
        xVar.P();
    }

    @Override // t8.i
    public void o() {
        this.f317039d.A.getClass();
    }

    @Override // t8.v
    public void onLoadError(IOException iOException) {
        x xVar = this.f317039d;
        xVar.A.onLoadError(iOException);
        int i16 = xVar.U + 1;
        xVar.U = i16;
        if (6 <= i16) {
            Context context = xVar.f317048q;
            q71.a aVar = z.f317062a;
            if (!w4.s(context)) {
                xVar.D(TXLiteAVCode.ERR_BGM_INVALID_URL, -2);
            }
        }
        xVar.Q();
    }

    @Override // t8.i
    public void u(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
    }
}
