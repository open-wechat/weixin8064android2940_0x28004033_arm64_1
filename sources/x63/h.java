package x63;

import android.graphics.Point;
import android.os.SystemClock;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class h implements a {

    /* renamed from: a */
    public p f421073a;

    /* renamed from: b */
    public byte[] f421074b = null;

    /* renamed from: c */
    public boolean f421075c = false;

    /* renamed from: d */
    public int f421076d = 0;

    /* renamed from: e */
    public double f421077e;

    @Override // x63.a
    public Point a() {
        return new Point(MP4MuxerJNI.ffmpegGetVideoWidthLock(), MP4MuxerJNI.ffmpegGetVideoHeightLock());
    }

    @Override // x63.a
    public void b(p pVar) {
        this.f421073a = pVar;
    }

    @Override // x63.a
    public void c(int i16) {
        this.f421077e = i16;
    }

    @Override // x63.a
    public void d() {
        m2.j("MicroMsg.FFMpegTranscodeDecoder", "startDecodeBlockLoop", null);
        this.f421075c = true;
        this.f421076d = 0;
        while (this.f421075c) {
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            this.f421074b = MP4MuxerJNI.ffmpegGetNextVideoFrameDataLock(this.f421074b);
            SystemClock.elapsedRealtime();
            boolean zFfmpegCheckIfReachEndTimestampLock = MP4MuxerJNI.ffmpegCheckIfReachEndTimestampLock();
            int i16 = this.f421076d + 1;
            this.f421076d = i16;
            p pVar = this.f421073a;
            if (pVar != null) {
                byte[] bArr = this.f421074b;
                pVar.a(bArr, bArr == null || zFfmpegCheckIfReachEndTimestampLock, (long) (i16 * this.f421077e * 1000.0d));
            }
            if (this.f421074b == null || zFfmpegCheckIfReachEndTimestampLock) {
                m2.e("MicroMsg.FFMpegTranscodeDecoder", "ret buffer is null or reachEnd? %s", Boolean.valueOf(zFfmpegCheckIfReachEndTimestampLock));
                m2.j("MicroMsg.FFMpegTranscodeDecoder", "decode finish, frame count: %s", Integer.valueOf(this.f421076d));
                this.f421075c = false;
                return;
            }
        }
    }

    @Override // x63.a
    public int e() {
        return 2;
    }

    @Override // x63.a
    public int f(String str, long j16, long j17, int i16) {
        m2.j("MicroMsg.FFMpegTranscodeDecoder", "initDecoder, srcFilePath: %s, start: %s, end: %s, videoFps: %s", str, Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i16));
        this.f421077e = 1000.0d / i16;
        if (x8.K0(str)) {
            return -1;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iFfmpegOpenAndSeekFileLock = MP4MuxerJNI.ffmpegOpenAndSeekFileLock(str, j16 * 1000.0d, j17 * 1000.0d);
        m2.j("MicroMsg.FFMpegTranscodeDecoder", "ffmpegOpenAndSeekFile used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return iFfmpegOpenAndSeekFileLock;
    }
}
