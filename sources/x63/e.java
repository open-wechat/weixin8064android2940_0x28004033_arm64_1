package x63;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.media.MediaFormat;
import android.os.HandlerThread;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.nio.ByteBuffer;
import v63.x;

/* loaded from: classes13.dex */
public class e extends t63.b {

    /* renamed from: b, reason: collision with root package name */
    public a f421024b;

    /* renamed from: c, reason: collision with root package name */
    public l f421025c;

    /* renamed from: d, reason: collision with root package name */
    public final String f421026d;

    /* renamed from: e, reason: collision with root package name */
    public final String f421027e;

    /* renamed from: f, reason: collision with root package name */
    public final int f421028f;

    /* renamed from: g, reason: collision with root package name */
    public final int f421029g;

    /* renamed from: h, reason: collision with root package name */
    public final int f421030h;

    /* renamed from: i, reason: collision with root package name */
    public final int f421031i;

    /* renamed from: j, reason: collision with root package name */
    public final int f421032j;

    /* renamed from: k, reason: collision with root package name */
    public final int f421033k;

    /* renamed from: l, reason: collision with root package name */
    public final int f421034l;

    /* renamed from: m, reason: collision with root package name */
    public final int f421035m;

    /* renamed from: n, reason: collision with root package name */
    public final long f421036n;

    /* renamed from: o, reason: collision with root package name */
    public final long f421037o;

    /* renamed from: p, reason: collision with root package name */
    public final int f421038p;

    /* renamed from: q, reason: collision with root package name */
    public int f421039q;

    /* renamed from: r, reason: collision with root package name */
    public int f421040r;

    /* renamed from: s, reason: collision with root package name */
    public fo.c f421041s;

    /* renamed from: t, reason: collision with root package name */
    public Point f421042t;

    /* renamed from: u, reason: collision with root package name */
    public int f421043u;

    /* renamed from: v, reason: collision with root package name */
    public HandlerThread f421044v;

    /* renamed from: w, reason: collision with root package name */
    public d f421045w;

    /* renamed from: x, reason: collision with root package name */
    public Bitmap f421046x;

    /* renamed from: y, reason: collision with root package name */
    public byte[] f421047y;

    public e(String str, String str2, int i16, int i17, int i18, int i19) {
        this.f421034l = -1;
        this.f421036n = -1L;
        this.f421037o = -1L;
        this.f421038p = -1;
        this.f421042t = null;
        this.f421047y = null;
        if (x8.K0(str) || x8.K0(str2) || i16 <= 0 || i17 <= 0) {
            m2.e("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "create MMSightFFMpegMediaCodecRemuxer error, filePath: %s, outputFilePath: %s, outputWidth: %s, outputHeight: %s, outputFps: %s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i19));
            return;
        }
        this.f421026d = str;
        this.f421027e = str2;
        this.f421030h = i16;
        this.f421031i = i17;
        this.f421032j = i18;
        this.f421038p = i19;
        int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(str);
        this.f421033k = mp4RotateVFS;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            this.f421028f = bVarC.f152632c;
            this.f421029g = bVarC.f152633d;
            this.f421034l = bVarC.f152630a;
            this.f421035m = bVarC.f152634e;
        }
        this.f421036n = 0L;
        this.f421037o = this.f421034l;
        m2.j("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "create MMSightFFMpegMediaCodecRemuxer, filePath: %s, outputFilePath: %s, inputWidth: %s, inputHeight: %s, videoRotate: %s, outputWidth: %s, outputHeight: %s", str, str2, Integer.valueOf(this.f421028f), Integer.valueOf(this.f421029g), Integer.valueOf(mp4RotateVFS), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // t63.b
    public int a() {
        return 1;
    }

    @Override // t63.b
    public int b() throws InterruptedException {
        long j16;
        long j17;
        int iF;
        String str;
        int i16 = this.f421034l;
        int iRound = Math.round(i16 / 1000.0f);
        long j18 = this.f421036n;
        long j19 = this.f421037o;
        if (j18 >= 0 && j19 >= 0) {
            iRound = Math.round((j19 - j18) / 1000.0f) + 1;
        }
        this.f421043u = MP4MuxerJNI.initDataBufLock(iRound);
        if (com.tencent.mm.modelvideoh265toh264.j.h(this.f421026d)) {
            m2.j("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "ish265, create mediacodec decoder", null);
            this.f421024b = new j();
        } else {
            this.f421024b = new h();
        }
        if (i16 <= 0) {
            j16 = j18;
            long j26 = this.f421036n;
            j17 = j19;
            if (j26 >= 0) {
                long j27 = this.f421037o;
                if (j27 >= 0) {
                    iF = this.f421024b.f(this.f421026d, j26, j27, this.f421035m);
                }
            }
            m2.e("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "remux time error, videoDuration: %s, remuxStartTime: %s, remuxEndTime: %s", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17));
            MP4MuxerJNI.releaseDataBufLock(this.f421043u);
            return -1;
        }
        j16 = j18;
        iF = this.f421024b.f(this.f421026d, 0L, i16, this.f421035m);
        j17 = j19;
        m2.j("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "decoder init ret: %s", Integer.valueOf(iF));
        if (iF < 0) {
            MP4MuxerJNI.releaseDataBufLock(this.f421043u);
            return -1;
        }
        int i17 = this.f421038p;
        int iMin = this.f421035m;
        if (i17 > 0 && i17 < iMin) {
            this.f421024b.c((int) Math.ceil(iMin / i17));
        }
        if (i17 > 0) {
            iMin = Math.min(i17, iMin);
        }
        this.f421025c = new l(this.f421028f, this.f421029g, this.f421030h, this.f421031i, this.f421032j, 1, iMin);
        this.f421024b.b(new b(this));
        l lVar = this.f421025c;
        lVar.f421093b = new c(this);
        try {
            int i18 = this.f421043u;
            lVar.getClass();
            try {
                lVar.f421092a = i18;
                lVar.b();
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "init error: %s, try to re-init again", e16.getMessage());
                try {
                    lVar.b();
                } catch (Exception e17) {
                    m2.e("MicroMsg.MMSightRemuxMediaCodecEncoder", "re-init again error: %s", e17.getMessage());
                    x.f();
                }
            }
            l lVar2 = this.f421025c;
            lVar2.getClass();
            m2.j("MicroMsg.MMSightRemuxMediaCodecEncoder", "Start", null);
            lVar2.f421107p = true;
            this.f421024b.d();
            this.f421044v.quitSafely();
            this.f421044v.join();
            this.f421045w = null;
            d();
            int i19 = this.f421033k;
            String str2 = this.f421027e;
            if (i19 > 0) {
                str = str2 + "tempRotate.mp4";
            } else {
                str = str2;
            }
            long j28 = i16;
            if (j28 <= 0) {
                j28 = j17 - j16;
            }
            int iMuxingLock = MP4MuxerJNI.muxingLock(this.f421043u, this.f421039q, 1024, 2, this.f421040r, str, (this.f421025c.f421097f * 1000.0f) / j28, null, 0);
            m2.j("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "muxing ret: %s", Integer.valueOf(iMuxingLock));
            if (i19 > 0) {
                SightVideoJNI.tagRotateVideoVFS(str, str2, i19);
                w6.h(str);
            }
            MP4MuxerJNI.releaseDataBufLock(this.f421043u);
            w63.x.f389385d.c();
            return iMuxingLock;
        } catch (Exception e18) {
            m2.n("MicroMsg.MMSightFFMpegMediaCodecRemuxer", e18, "decode error: %s", e18.getMessage());
            return -1;
        }
    }

    @Override // t63.b
    public void c(Bitmap bitmap) {
        if (bitmap != null) {
            this.f421046x = bitmap;
        }
    }

    public final void d() {
        String string;
        MediaFormat mediaFormatE;
        fo.c cVar = new fo.c();
        this.f421041s = cVar;
        try {
            cVar.k(this.f421026d);
            String str = null;
            int i16 = 0;
            while (true) {
                if (i16 >= this.f421041s.d()) {
                    i16 = -1;
                    string = str;
                    mediaFormatE = null;
                    break;
                } else {
                    mediaFormatE = this.f421041s.e(i16);
                    string = mediaFormatE.getString("mime");
                    if (string.startsWith("audio/")) {
                        break;
                    }
                    i16++;
                    str = string;
                }
            }
            if (i16 < 0 || mediaFormatE == null || x8.K0(string)) {
                return;
            }
            this.f421040r = mediaFormatE.getInteger("channel-count");
            this.f421039q = mediaFormatE.getInteger("sample-rate");
            this.f421041s.i(i16);
            long j16 = this.f421036n;
            if (j16 > 0) {
                this.f421041s.h(j16 * 1000, 0);
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mediaFormatE.getInteger("max-input-size"));
            while (true) {
                byteBufferAllocateDirect.clear();
                int iF = this.f421041s.f(byteBufferAllocateDirect, 0);
                if (iF <= 0) {
                    m2.j("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "muxAudio size = %d. Saw eos.", Integer.valueOf(iF));
                    return;
                }
                if (this.f421041s.b() >= this.f421037o * 1000) {
                    return;
                }
                if (this.f421041s.c() != i16) {
                    m2.e("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "track index not match! break", null);
                    return;
                } else {
                    byteBufferAllocateDirect.position(0);
                    MP4MuxerJNI.writeAACDataLock(this.f421043u, byteBufferAllocateDirect, iF);
                    this.f421041s.a();
                }
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.MMSightFFMpegMediaCodecRemuxer", e16, "muxAudio create extractor failed: %s", e16.getMessage());
        }
    }

    public e(String str, String str2, int i16, int i17, int i18, int i19, long j16, long j17) {
        this.f421034l = -1;
        this.f421036n = -1L;
        this.f421037o = -1L;
        this.f421038p = -1;
        this.f421042t = null;
        this.f421047y = null;
        if (!x8.K0(str) && !x8.K0(str2) && i16 > 0 && i17 > 0) {
            this.f421026d = str;
            this.f421027e = str2;
            this.f421030h = i16;
            this.f421031i = i17;
            this.f421032j = i18;
            this.f421038p = i19;
            int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(str);
            this.f421033k = mp4RotateVFS;
            com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
            if (bVarC != null) {
                this.f421028f = bVarC.f152632c;
                this.f421029g = bVarC.f152633d;
                this.f421035m = bVarC.f152634e;
            }
            this.f421036n = j16;
            this.f421037o = j17;
            m2.j("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "create MMSightFFMpegMediaCodecRemuxer, filePath: %s, outputFilePath: %s, inputWidth: %s, inputHeight: %s, videoRotate: %s, outputWidth: %s, outputHeight: %s, startTimeMs: %s, endTimeMs: %s", str, str2, Integer.valueOf(this.f421028f), Integer.valueOf(this.f421029g), Integer.valueOf(mp4RotateVFS), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Long.valueOf(j17));
            return;
        }
        m2.e("MicroMsg.MMSightFFMpegMediaCodecRemuxer", "create MMSightFFMpegMediaCodecRemuxer error, filePath: %s, outputFilePath: %s, outputWidth: %s, outputHeight: %s, outputFps: %s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i19));
    }
}
