package nb4;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.plugin.vlog.model.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wk5.i0;

/* loaded from: classes13.dex */
public final class l extends b {
    public long A;

    /* renamed from: p, reason: collision with root package name */
    public Surface f309697p;

    /* renamed from: q, reason: collision with root package name */
    public SurfaceTexture f309698q;

    /* renamed from: r, reason: collision with root package name */
    public MediaExtractor f309699r;

    /* renamed from: s, reason: collision with root package name */
    public MediaCodec f309700s;

    /* renamed from: t, reason: collision with root package name */
    public MediaFormat f309701t;

    /* renamed from: u, reason: collision with root package name */
    public String f309702u;

    /* renamed from: v, reason: collision with root package name */
    public int f309703v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f309704w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f309705x;

    /* renamed from: y, reason: collision with root package name */
    public final MediaCodec.BufferInfo f309706y;

    /* renamed from: z, reason: collision with root package name */
    public int f309707z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, int i17, int i18, p1 material) {
        super(i16, i17, i18, material, false, 16, null);
        kotlin.jvm.internal.o.g(material, "material");
        this.f309702u = "";
        this.f309703v = -1;
        this.f309706y = new MediaCodec.BufferInfo();
        this.f309707z = -1;
        this.A = -1L;
    }

    @Override // nb4.b
    public void a(boolean z16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047 A[Catch: Exception -> 0x00b9, TryCatch #1 {Exception -> 0x00b9, blocks: (B:4:0x0017, B:6:0x001b, B:8:0x0024, B:10:0x002f, B:12:0x0033, B:13:0x003a, B:15:0x003e, B:16:0x0043, B:18:0x0047, B:20:0x0052, B:22:0x0056, B:24:0x005c, B:26:0x0073, B:28:0x0079, B:30:0x0081, B:32:0x0087, B:34:0x008f, B:36:0x0095, B:38:0x009d, B:39:0x00a1, B:41:0x00a6, B:43:0x00aa, B:44:0x00b0), top: B:73:0x0017 }] */
    @Override // nb4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(long r21, boolean r23) throws android.media.MediaCodec.CryptoException {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nb4.l.b(long, boolean):void");
    }

    @Override // nb4.b
    public void c() throws IOException {
        this.f309662o = true;
        this.f309698q = new SurfaceTexture(this.f309648a);
        this.f309697p = new Surface(this.f309698q);
        p0 p0Var = this.f309651d;
        int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(p0Var.f165638c);
        this.f309659l = mp4RotateVFS;
        if (mp4RotateVFS == 90) {
            this.f309659l = 1;
        } else if (mp4RotateVFS == 180) {
            this.f309659l = 2;
        } else if (mp4RotateVFS == 270) {
            this.f309659l = 3;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(p0Var.f165638c);
        int trackCount = mediaExtractor.getTrackCount();
        int i16 = 0;
        while (true) {
            if (i16 >= trackCount) {
                break;
            }
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i16);
            kotlin.jvm.internal.o.f(trackFormat, "getTrackFormat(...)");
            String string = trackFormat.getString("mime");
            kotlin.jvm.internal.o.d(string);
            if (i0.w(string, "video", false)) {
                this.f309653f = trackFormat.getInteger("width");
                this.f309654g = trackFormat.getInteger("height");
                String string2 = trackFormat.getString("mime");
                kotlin.jvm.internal.o.d(string2);
                this.f309702u = string2;
                this.f309701t = trackFormat;
                this.f309703v = i16;
                break;
            }
            i16++;
        }
        mediaExtractor.release();
        StringBuilder sb6 = new StringBuilder("prepare video, rotate = ");
        sb6.append(this.f309659l);
        sb6.append(", width = ");
        sb6.append(this.f309653f);
        sb6.append(", height = ");
        sb6.append(this.f309654g);
        sb6.append(", startTime = ");
        sb6.append(p0Var.f165636a);
        sb6.append(", endTime = ");
        sb6.append(p0Var.f165637b);
        sb6.append(", videoStartTime = ");
        kotlin.jvm.internal.o.e(p0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.VideoMaterial");
        sb6.append(((p1) p0Var).f165639d);
        sb6.append(", videoEndTime = ");
        sb6.append(((p1) p0Var).f165640e);
        m2.j("MicroMsg.VLogVideoPlayer", sb6.toString(), null);
    }

    @Override // nb4.b
    public void d(long j16) throws IOException {
        if (this.f309661n) {
            return;
        }
        this.f309661n = true;
        System.currentTimeMillis();
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.f309699r = mediaExtractor;
        mediaExtractor.setDataSource(this.f309651d.f165638c);
        MediaExtractor mediaExtractor2 = this.f309699r;
        if (mediaExtractor2 != null) {
            mediaExtractor2.selectTrack(this.f309703v);
        }
        MediaExtractor mediaExtractor3 = this.f309699r;
        if (mediaExtractor3 != null) {
            mediaExtractor3.seekTo(g(j16) * 1000, 0);
        }
        StringBuilder sb6 = new StringBuilder("[debug video] play seekTime :");
        sb6.append(g(j16));
        sb6.append(", real seekTime: ");
        MediaExtractor mediaExtractor4 = this.f309699r;
        sb6.append(mediaExtractor4 != null ? Long.valueOf(mediaExtractor4.getSampleTime()) : null);
        m2.j("MicroMsg.VLogVideoPlayer", sb6.toString(), null);
        if (this.f309701t != null) {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(this.f309702u);
            this.f309700s = mediaCodecCreateDecoderByType;
            if (mediaCodecCreateDecoderByType != null) {
                mediaCodecCreateDecoderByType.configure(this.f309701t, this.f309697p, (MediaCrypto) null, 0);
            }
            MediaCodec mediaCodec = this.f309700s;
            if (mediaCodec != null) {
                mediaCodec.start();
            }
        }
        this.A = -1L;
        this.f309707z = -1;
        this.f309704w = false;
        this.f309705x = false;
        System.currentTimeMillis();
    }

    @Override // nb4.b
    public void e() {
        this.f309661n = false;
        try {
            MediaExtractor mediaExtractor = this.f309699r;
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            MediaCodec mediaCodec = this.f309700s;
            if (mediaCodec != null) {
                mediaCodec.stop();
            }
            MediaCodec mediaCodec2 = this.f309700s;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
            }
            Surface surface = this.f309697p;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = this.f309698q;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.VLogVideoPlayer", e16, "release error", new Object[0]);
        }
        this.f309697p = null;
        this.f309698q = null;
        this.f309699r = null;
        this.f309700s = null;
        this.f309701t = null;
        this.f309662o = false;
    }

    @Override // nb4.b
    public void f() {
        this.f309661n = false;
        try {
            MediaCodec mediaCodec = this.f309700s;
            if (mediaCodec != null) {
                mediaCodec.stop();
            }
            MediaCodec mediaCodec2 = this.f309700s;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
            }
            this.f309700s = null;
            MediaExtractor mediaExtractor = this.f309699r;
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            this.f309699r = null;
        } catch (Exception e16) {
            m2.n("MicroMsg.VLogVideoPlayer", e16, "stop error", new Object[0]);
        }
    }

    public final long g(long j16) {
        p0 p0Var = this.f309651d;
        kotlin.jvm.internal.o.e(p0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.VideoMaterial");
        return ((p1) p0Var).f165639d + j16;
    }
}
