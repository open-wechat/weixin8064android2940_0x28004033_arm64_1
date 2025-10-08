package h63;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public class o extends h {
    public boolean A;
    public long B;
    public float C;
    public long D;

    /* renamed from: w */
    public Surface f259403w;

    /* renamed from: x */
    public boolean f259404x;

    /* renamed from: y */
    public int f259405y;

    /* renamed from: z */
    public int f259406z;

    public o(g gVar, q3 q3Var) {
        super(gVar, q3Var);
        this.f259404x = false;
        this.A = false;
        this.B = 0L;
        this.C = 1.0f;
        this.D = -1L;
    }

    @Override // h63.h
    public f b(String str) {
        return null;
    }

    @Override // h63.h
    public void g(MediaFormat mediaFormat, String str, int i16) {
        int mp4RotateVFS;
        boolean z16;
        super.g(mediaFormat, str, i16);
        this.f259406z = mediaFormat.getInteger("height");
        this.f259405y = mediaFormat.getInteger("width");
        if (mediaFormat.containsKey("rotation-degrees")) {
            mp4RotateVFS = mediaFormat.getInteger("rotation-degrees");
            z16 = true;
        } else {
            mp4RotateVFS = ((ISightJNIService) n0.c(ISightJNIService.class)).getMp4RotateVFS(this.f259351d);
            m2.s("MicroMsg.VideoTrackDataSource", "%s it don't contains rotation key. degrees [%d]", i(), Integer.valueOf(mp4RotateVFS));
            z16 = false;
        }
        if (Math.abs(mp4RotateVFS) == 90 || Math.abs(mp4RotateVFS) == 270) {
            int i17 = this.f259405y;
            this.f259405y = this.f259406z;
            this.f259406z = i17;
        }
        int i18 = z16 ? 0 : mp4RotateVFS;
        this.f259350c.obtainMessage(4, this.f259405y, this.f259406z, Integer.valueOf(i18)).sendToTarget();
        m2.j("MicroMsg.VideoTrackDataSource", "%s video size[%d, %d] degrees[%d]", i(), Integer.valueOf(this.f259405y), Integer.valueOf(this.f259406z), Integer.valueOf(i18));
    }

    @Override // h63.h
    public boolean h(i1 i1Var) {
        int i16;
        if (i1Var == null) {
            return false;
        }
        if (this.f259403w == null) {
            m2.s("MicroMsg.VideoTrackDataSource", "%s decoder configure surface but surface is null.", i());
            this.f259404x = false;
        } else {
            this.f259404x = true;
        }
        m2.j("MicroMsg.VideoTrackDataSource", "%s handleDecoderBeforeStart", i());
        m2.j("MicroMsg.VideoTrackDataSource", "%s before prepare init decoder, surface valid: %s", i(), Boolean.valueOf(this.f259403w.isValid()));
        fo.c cVar = this.f259361n;
        i1Var.a((cVar == null || (i16 = this.f259359l) <= -1) ? this.f259356i : cVar.e(i16), this.f259403w, null, 0);
        this.B = 0L;
        return false;
    }

    @Override // h63.h
    public boolean n(long j16, long j17, i1 i1Var, ByteBuffer byteBuffer, int i16, MediaCodec.BufferInfo bufferInfo) throws InterruptedException {
        i();
        long j18 = bufferInfo.presentationTimeUs;
        if (this.f259348a == 10) {
            m2.j("MicroMsg.VideoTrackDataSource", "%s video track flush surface", i());
            i1Var.s(i16, true);
            t(4);
            return true;
        }
        if (this.f259348a == 6) {
            long j19 = j16 - (bufferInfo.presentationTimeUs / 1000);
            i();
            if (j19 <= 30) {
                m2.j("MicroMsg.VideoTrackDataSource", "%s precision seek done to surface", i());
                i1Var.s(i16, true);
                if (this.A) {
                    t(7);
                    this.A = false;
                }
                this.A = true;
            } else {
                i1Var.s(i16, false);
            }
            return true;
        }
        int i17 = this.f259348a;
        if (!(i17 == 3 || i17 == 5 || i17 == 7)) {
            m2.j("MicroMsg.VideoTrackDataSource", "%s it no need process buffer now state %d", i(), Integer.valueOf(this.f259348a));
            return false;
        }
        long j26 = bufferInfo.presentationTimeUs / 1000;
        long jElapsedRealtime = (long) (((j26 / this.C) - j16) - (SystemClock.elapsedRealtime() - j17));
        i();
        if (jElapsedRealtime < -30) {
            i();
            i1Var.s(i16, false);
            this.f259349b.f259340h = 0L;
            return true;
        }
        if (jElapsedRealtime >= 30) {
            i();
            return false;
        }
        this.f259349b.f259337e = bufferInfo.presentationTimeUs;
        if (jElapsedRealtime > 11) {
            try {
                Thread.sleep(jElapsedRealtime - 10);
            } catch (Exception unused) {
            }
        }
        int i18 = this.f259348a;
        if (!(i18 == 3 || i18 == 5 || i18 == 7)) {
            m2.j("MicroMsg.VideoTrackDataSource", "%s it no need process buffer now state %d", i(), Integer.valueOf(this.f259348a));
            return false;
        }
        if (Math.abs(j26 - this.B) > 1000 || this.B <= 0) {
            m2.j("MicroMsg.VideoTrackDataSource", "%s finish to process index[%d] time[%d] to surface", i(), Integer.valueOf(i16), Long.valueOf(j26));
            this.B = j26;
        }
        i1Var.s(i16, true);
        return true;
    }

    @Override // h63.h
    public boolean r(int i16, long j16) {
        i();
        g gVar = this.f259349b;
        boolean z16 = gVar.f259341i;
        if (!gVar.f259341i || i16 != 1 || this.D == j16) {
            return false;
        }
        boolean zA = a(j16, -1L);
        this.D = j16;
        return zA;
    }

    @Override // h63.h
    public String u() {
        return "video";
    }

    public final void v() {
        m2.j("MicroMsg.VideoTrackDataSource", "%s change surface below 23", i());
        if (this.f259362o != null) {
            p();
            g gVar = this.f259349b;
            a(gVar.f259337e, -1L);
            try {
                m2.j("MicroMsg.TrackDataSource", "%s start to prepare decoder mime[%s]", i(), this.f259357j);
                i1 i1VarC = i1.c(this.f259357j);
                this.f259362o = i1VarC;
                h(i1VarC);
                this.f259362o.x();
            } catch (Exception e16) {
                m2.n("MicroMsg.TrackDataSource", e16, "%s prepare decoder init decoder error ", i());
                gVar.d("video");
            }
        }
    }
}
