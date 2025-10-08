package x63;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.media.MediaFormat;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import rd5.t0;
import rd5.u0;
import w63.x;

/* loaded from: classes13.dex */
public class g extends t63.b {

    /* renamed from: b, reason: collision with root package name */
    public a f421049b;

    /* renamed from: c, reason: collision with root package name */
    public o f421050c;

    /* renamed from: d, reason: collision with root package name */
    public final String f421051d;

    /* renamed from: e, reason: collision with root package name */
    public final String f421052e;

    /* renamed from: f, reason: collision with root package name */
    public final int f421053f;

    /* renamed from: g, reason: collision with root package name */
    public final int f421054g;

    /* renamed from: h, reason: collision with root package name */
    public final int f421055h;

    /* renamed from: i, reason: collision with root package name */
    public final int f421056i;

    /* renamed from: j, reason: collision with root package name */
    public final int f421057j;

    /* renamed from: k, reason: collision with root package name */
    public final int f421058k;

    /* renamed from: l, reason: collision with root package name */
    public final int f421059l;

    /* renamed from: m, reason: collision with root package name */
    public final int f421060m;

    /* renamed from: n, reason: collision with root package name */
    public final long f421061n;

    /* renamed from: o, reason: collision with root package name */
    public final long f421062o;

    /* renamed from: p, reason: collision with root package name */
    public final int f421063p;

    /* renamed from: q, reason: collision with root package name */
    public int f421064q;

    /* renamed from: r, reason: collision with root package name */
    public int f421065r;

    /* renamed from: s, reason: collision with root package name */
    public final int f421066s;

    /* renamed from: t, reason: collision with root package name */
    public final int f421067t;

    /* renamed from: u, reason: collision with root package name */
    public fo.c f421068u;

    /* renamed from: v, reason: collision with root package name */
    public Point f421069v;

    /* renamed from: w, reason: collision with root package name */
    public int f421070w;

    /* renamed from: x, reason: collision with root package name */
    public Bitmap f421071x;

    /* renamed from: y, reason: collision with root package name */
    public byte[] f421072y;

    public g(String str, String str2, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f421059l = -1;
        this.f421061n = -1L;
        this.f421062o = -1L;
        this.f421063p = -1;
        this.f421069v = null;
        this.f421072y = null;
        if (x8.K0(str) || x8.K0(str2) || i16 <= 0 || i17 <= 0) {
            m2.e("MicroMsg.MMSightFFMpegX264Remuxer", "create MMSightFFMpegMediaCodecRemuxer error, filePath: %s, outputFilePath: %s, outputWidth: %s, outputHeight: %s, outputFps: %s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i19));
            return;
        }
        this.f421051d = str;
        this.f421052e = str2;
        this.f421055h = i16;
        this.f421056i = i17;
        this.f421057j = i18;
        this.f421063p = i19;
        this.f421066s = i26;
        this.f421067t = i27;
        int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(str);
        this.f421058k = mp4RotateVFS;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            this.f421053f = bVarC.f152632c;
            this.f421054g = bVarC.f152633d;
            this.f421059l = bVarC.f152630a;
            this.f421060m = bVarC.f152634e;
        }
        this.f421061n = 0L;
        this.f421062o = this.f421059l;
        m2.j("MicroMsg.MMSightFFMpegX264Remuxer", "create MMSightFFMpegX264Remuxer, filePath: %s, outputFilePath: %s, inputWidth: %s, inputHeight: %s, videoRotate: %s, outputWidth: %s, outputHeight: %s", str, str2, Integer.valueOf(this.f421053f), Integer.valueOf(this.f421054g), Integer.valueOf(mp4RotateVFS), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // t63.b
    public int a() {
        return 3;
    }

    @Override // t63.b
    public int b() throws ExecutionException, InterruptedException {
        int iF;
        int i16;
        int iRound = Math.round(this.f421059l / 1000.0f);
        if (this.f421061n >= 0) {
            if (this.f421062o >= 0) {
                iRound = Math.round((r9 - r3) / 1000.0f) + 1;
            }
        }
        this.f421070w = MP4MuxerJNI.initDataBufLock(iRound);
        if (com.tencent.mm.modelvideoh265toh264.j.h(this.f421051d)) {
            m2.j("MicroMsg.MMSightFFMpegX264Remuxer", "ish265, create mediacodec decoder", null);
            this.f421049b = new j();
        } else {
            this.f421049b = new h();
        }
        int i17 = this.f421059l;
        if (i17 <= 0) {
            long j16 = this.f421061n;
            if (j16 >= 0) {
                long j17 = this.f421062o;
                if (j17 >= 0) {
                    iF = this.f421049b.f(this.f421051d, j16, j17, this.f421060m);
                }
            }
            m2.e("MicroMsg.MMSightFFMpegX264Remuxer", "remux time error, videoDuration: %s, remuxStartTime: %s, remuxEndTime: %s", Integer.valueOf(i17), Long.valueOf(this.f421061n), Long.valueOf(this.f421062o));
            MP4MuxerJNI.releaseDataBufLock(this.f421070w);
            return -1;
        }
        iF = this.f421049b.f(this.f421051d, 0L, i17, this.f421060m);
        m2.j("MicroMsg.MMSightFFMpegX264Remuxer", "decoder init ret: %s", Integer.valueOf(iF));
        if (iF < 0) {
            MP4MuxerJNI.releaseDataBufLock(this.f421070w);
            return -1;
        }
        int i18 = this.f421063p;
        if (i18 > 0 && i18 < (i16 = this.f421060m)) {
            this.f421049b.c((int) Math.ceil(i16 / i18));
        }
        int i19 = this.f421063p;
        int iMin = i19 > 0 ? Math.min(i19, this.f421060m) : this.f421060m;
        this.f421049b.b(new f(this));
        int i26 = this.f421053f;
        int i27 = this.f421054g;
        int i28 = this.f421055h;
        int i29 = this.f421056i;
        int i36 = this.f421057j;
        int i37 = com.tencent.mm.plugin.sight.base.d.f152655b;
        int i38 = this.f421066s;
        int i39 = this.f421067t;
        o oVar = new o(i26, i27, i28, i29, i36, iMin, 2, i37, i38, i39);
        this.f421050c = oVar;
        oVar.f421123f = 0;
        MP4MuxerJNI.initH264EncoderLock(i28, i29, iMin, i36, i37, 8, 2, 23.0f, i38, i39);
        oVar.f421118a = new n(oVar, null);
        u0 u0Var = t0.f344539d;
        n nVar = new n(oVar, null);
        oVar.f421118a = nVar;
        ((t0) u0Var).p(nVar);
        m2.j("MicroMsg.MMSightRemuxX264Encoder", "initAndStartEncoder", null);
        try {
            this.f421049b.d();
            n nVar2 = this.f421050c.f421118a;
            if (nVar2 != null) {
                nVar2.f421116g = true;
                try {
                    Future future = nVar2.f210798d;
                    if (future != null && !future.isCancelled()) {
                        nVar2.f210798d.get();
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.MMSightRemuxX264Encoder", e16, "waitEncoderFinish, join error: %s", e16.getMessage());
                }
            }
            d();
            String str = this.f421052e;
            if (this.f421058k > 0) {
                str = str + "tempRotate.mp4";
            }
            long j18 = this.f421059l;
            if (j18 <= 0) {
                j18 = this.f421062o - this.f421061n;
            }
            int iMuxingForX264Lock = MP4MuxerJNI.muxingForX264Lock(this.f421064q, 1024, 2, this.f421065r, str, (this.f421050c.f421123f * 1000.0f) / j18, (int) j18, null, 0);
            m2.j("MicroMsg.MMSightFFMpegX264Remuxer", "muxing ret: %s", Integer.valueOf(iMuxingForX264Lock));
            int i46 = this.f421058k;
            if (i46 > 0) {
                SightVideoJNI.tagRotateVideoVFS(str, this.f421052e, i46);
                w6.h(str);
            }
            MP4MuxerJNI.releaseDataBufLock(this.f421070w);
            x.f389385d.c();
            return iMuxingForX264Lock;
        } catch (Exception e17) {
            m2.n("MicroMsg.MMSightFFMpegX264Remuxer", e17, "decode error: %s", e17.getMessage());
            return -1;
        }
    }

    @Override // t63.b
    public void c(Bitmap bitmap) {
        if (bitmap != null) {
            this.f421071x = bitmap;
        }
    }

    public final void d() {
        String string;
        MediaFormat mediaFormatE;
        fo.c cVar = new fo.c();
        this.f421068u = cVar;
        try {
            cVar.k(this.f421051d);
            String str = null;
            int i16 = 0;
            while (true) {
                if (i16 >= this.f421068u.d()) {
                    i16 = -1;
                    string = str;
                    mediaFormatE = null;
                    break;
                } else {
                    mediaFormatE = this.f421068u.e(i16);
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
            this.f421065r = mediaFormatE.getInteger("channel-count");
            this.f421064q = mediaFormatE.getInteger("sample-rate");
            this.f421068u.i(i16);
            long j16 = this.f421061n;
            if (j16 > 0) {
                this.f421068u.h(j16 * 1000, 0);
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mediaFormatE.getInteger("max-input-size"));
            while (true) {
                byteBufferAllocateDirect.clear();
                int iF = this.f421068u.f(byteBufferAllocateDirect, 0);
                if (iF <= 0) {
                    m2.j("MicroMsg.MMSightFFMpegX264Remuxer", "muxAudio size = %d. Saw eos.", Integer.valueOf(iF));
                    return;
                }
                if (this.f421068u.b() >= this.f421062o * 1000) {
                    return;
                }
                if (this.f421068u.c() != i16) {
                    m2.e("MicroMsg.MMSightFFMpegX264Remuxer", "track index not match! break", null);
                    return;
                } else {
                    byteBufferAllocateDirect.position(0);
                    MP4MuxerJNI.writeAACDataLock(this.f421070w, byteBufferAllocateDirect, iF);
                    this.f421068u.a();
                }
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.MMSightFFMpegX264Remuxer", e16, "muxAudio create extractor failed: %s", e16.getMessage());
        }
    }

    public g(String str, String str2, int i16, int i17, int i18, int i19, long j16, long j17, int i26, int i27) {
        this.f421059l = -1;
        this.f421061n = -1L;
        this.f421062o = -1L;
        this.f421063p = -1;
        this.f421069v = null;
        this.f421072y = null;
        if (!x8.K0(str) && !x8.K0(str2) && i16 > 0 && i17 > 0) {
            this.f421051d = str;
            this.f421052e = str2;
            this.f421055h = i16;
            this.f421056i = i17;
            this.f421057j = i18;
            this.f421063p = i19;
            this.f421066s = i26;
            this.f421067t = i27;
            int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(str);
            this.f421058k = mp4RotateVFS;
            com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
            if (bVarC != null) {
                this.f421053f = bVarC.f152632c;
                this.f421054g = bVarC.f152633d;
                this.f421060m = bVarC.f152634e;
            }
            this.f421061n = j16;
            this.f421062o = j17;
            m2.j("MicroMsg.MMSightFFMpegX264Remuxer", "create MMSightFFMpegX264Remuxer, filePath: %s, outputFilePath: %s, inputWidth: %s, inputHeight: %s, videoRotate: %s, outputWidth: %s, outputHeight: %s, startTimeMs: %s, endTimeMs: %s", str, str2, Integer.valueOf(this.f421053f), Integer.valueOf(this.f421054g), Integer.valueOf(mp4RotateVFS), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Long.valueOf(j17));
            return;
        }
        m2.e("MicroMsg.MMSightFFMpegX264Remuxer", "create MMSightFFMpegMediaCodecRemuxer error, filePath: %s, outputFilePath: %s, outputWidth: %s, outputHeight: %s, outputFps: %s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i19));
    }
}
