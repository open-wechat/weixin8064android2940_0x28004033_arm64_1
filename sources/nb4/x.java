package nb4;

import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.plugin.vlog.model.p1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import rd5.t0;
import wk5.i0;

/* loaded from: classes13.dex */
public final class x extends b {

    /* renamed from: p, reason: collision with root package name */
    public SurfaceTexture f309742p;

    /* renamed from: q, reason: collision with root package name */
    public Surface f309743q;

    /* renamed from: r, reason: collision with root package name */
    public h63.j f309744r;

    /* renamed from: s, reason: collision with root package name */
    public long f309745s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f309746t;

    /* renamed from: u, reason: collision with root package name */
    public final Object f309747u;

    /* renamed from: v, reason: collision with root package name */
    public volatile boolean f309748v;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f309749w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f309750x;

    /* renamed from: y, reason: collision with root package name */
    public final h63.c f309751y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(int i16, int i17, int i18, p1 material, boolean z16) {
        super(i16, i17, i18, material, z16);
        kotlin.jvm.internal.o.g(material, "material");
        this.f309746t = new Object();
        this.f309747u = new Object();
        this.f309751y = new w(this);
    }

    @Override // nb4.b
    public void a(boolean z16) {
        h63.j jVar;
        if (this.f309652e != z16 && (jVar = this.f309744r) != null) {
            jVar.k(z16);
        }
        this.f309652e = z16;
    }

    @Override // nb4.b
    public void b(long j16, boolean z16) {
        this.f309748v = true;
        h63.j jVar = this.f309744r;
        if ((jVar == null || jVar.e()) ? false : true) {
            m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " playing start now", null);
            g();
        }
        if (z16) {
            try {
                SurfaceTexture surfaceTexture = this.f309742p;
                if (surfaceTexture != null) {
                    surfaceTexture.updateTexImage();
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.VLogVideoPlayer", e16, hashCode() + " updateTexImage error", new Object[0]);
            }
        }
    }

    @Override // nb4.b
    public void c() throws IOException {
        boolean z16;
        String str;
        String str2;
        String str3;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p0 p0Var = this.f309651d;
        if (x8.K0(p0Var.f165638c) || !w6.k(p0Var.f165638c)) {
            m2.e("MicroMsg.VLogVideoPlayer", hashCode() + " prepare file not exist or is null", null);
        }
        this.f309662o = true;
        a aVarA = k.f309695a.a(p0Var.f165638c);
        if (aVarA != null) {
            m2.j("MicroMsg.VLogVideoPlayer", "prepare get info from cache", null);
            this.f309659l = aVarA.f309643c;
            this.f309653f = aVarA.f309641a;
            this.f309654g = aVarA.f309642b;
            this.f309655h = aVarA.f309644d;
            this.f309656i = aVarA.f309645e;
            this.f309657j = aVarA.f309646f;
            this.f309658k = aVarA.f309647g;
            z16 = true;
        } else {
            z16 = false;
        }
        String str4 = "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.VideoMaterial";
        String str5 = ", videoStartTime = ";
        String str6 = ", endTime = ";
        if (z16) {
            m2.j("MicroMsg.VLogVideoPlayer", "prepare finish get from cache", null);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(hashCode());
            sb6.append(" prepare video, rotate = ");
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
            sb6.append(", cost:");
            sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb6.append("ms");
            m2.j("MicroMsg.VLogVideoPlayer", sb6.toString(), null);
            return;
        }
        try {
            m2.o("MicroMsg.VLogVideoPlayer", hashCode() + " start prepare " + p0Var.f165638c, new Object[0]);
            this.f309659l = -1;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(p0Var.f165638c);
            int trackCount = mediaExtractor.getTrackCount();
            int i16 = 0;
            while (true) {
                if (i16 >= trackCount) {
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                }
                int i17 = trackCount;
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i16);
                str = str4;
                kotlin.jvm.internal.o.f(trackFormat, "getTrackFormat(...)");
                String string = trackFormat.getString("mime");
                kotlin.jvm.internal.o.d(string);
                str2 = str5;
                str3 = str6;
                if (i0.w(string, "video", false)) {
                    this.f309653f = trackFormat.getInteger("width");
                    this.f309654g = trackFormat.getInteger("height");
                    if (eo.h.c(23) && trackFormat.containsKey("rotation-degrees")) {
                        this.f309659l = trackFormat.getInteger("rotation-degrees");
                    }
                } else {
                    i16++;
                    trackCount = i17;
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                }
            }
            mediaExtractor.release();
            m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " prepare video get width/height cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime2) + "ms, try-get rotate:" + this.f309659l, null);
            if (this.f309659l < 0) {
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                this.f309659l = SightVideoJNI.getMp4RotateVFS(p0Var.f165638c);
                m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " prepare video get rotate cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime3) + "ms", null);
            }
            int i18 = this.f309659l;
            if (i18 == 90) {
                this.f309659l = 1;
            } else if (i18 == 180) {
                this.f309659l = 2;
            } else if (i18 == 270) {
                this.f309659l = 3;
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append(hashCode());
            sb7.append(" prepare video, rotate = ");
            sb7.append(this.f309659l);
            sb7.append(", width = ");
            sb7.append(this.f309653f);
            sb7.append(", height = ");
            sb7.append(this.f309654g);
            sb7.append(", startTime = ");
            sb7.append(p0Var.f165636a);
            sb7.append(str3);
            sb7.append(p0Var.f165637b);
            sb7.append(str2);
            kotlin.jvm.internal.o.e(p0Var, str);
            sb7.append(((p1) p0Var).f165639d);
            sb7.append(", videoEndTime = ");
            sb7.append(((p1) p0Var).f165640e);
            sb7.append(", cost:");
            sb7.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb7.append("ms");
            m2.j("MicroMsg.VLogVideoPlayer", sb7.toString(), null);
            k.b(k.f309695a, p0Var.f165638c, this.f309653f, this.f309654g, this.f309659l, 0, 0, 0, 0, 240, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.VLogVideoPlayer", e16, hashCode() + " prepare error", new Object[0]);
        }
    }

    @Override // nb4.b
    public void d(long j16) {
        Surface surface;
        int i16;
        boolean z16;
        if (this.f309661n) {
            m2.j("MicroMsg.VLogVideoPlayer", "play already ready", null);
            return;
        }
        boolean z17 = true;
        this.f309661n = true;
        boolean z18 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.VLogVideoPlayer", "%d play set video path [%s], texture:" + this.f309648a + ", seekTime:" + j16 + ", rotate:" + this.f309659l, Integer.valueOf(hashCode()), this.f309651d.f165638c);
        if (x8.K0(this.f309651d.f165638c) || !w6.k(this.f309651d.f165638c)) {
            m2.s("MicroMsg.VLogVideoPlayer", "%d open video but path is null or mSurface is null", Integer.valueOf(hashCode()));
            return;
        }
        m2.j("MicroMsg.VLogVideoPlayer", "%d open video [%s]", Integer.valueOf(hashCode()), this.f309651d.f165638c);
        if (!this.f309750x) {
            m2.j("MicroMsg.VLogVideoPlayer", hashCode() + ' ' + this.f309651d.f165638c + " before check crop rect, width: " + this.f309653f + ", height: " + this.f309654g, null);
            int i17 = this.f309653f;
            if (i17 == 0 || (i16 = this.f309654g) == 0) {
                m2.j("MicroMsg.VLogVideoPlayer", hashCode() + ' ' + this.f309651d.f165638c + " width and height is zero! Don't check!", null);
                this.f309750x = false;
            } else if (i17 % 16 == 0 && i16 % 16 == 0) {
                this.f309750x = true;
            } else {
                a aVarA = k.f309695a.a(this.f309651d.f165638c);
                if (aVarA == null || aVarA.f309644d < 0 || aVarA.f309645e < 0 || this.f309657j < 0 || aVarA.f309647g < 0) {
                    z16 = false;
                } else {
                    m2.j("MicroMsg.VLogVideoPlayer", "checkCropRect get from cache", null);
                    this.f309659l = aVarA.f309643c;
                    this.f309653f = aVarA.f309641a;
                    this.f309654g = aVarA.f309642b;
                    this.f309655h = aVarA.f309644d;
                    this.f309656i = aVarA.f309645e;
                    this.f309657j = aVarA.f309646f;
                    this.f309658k = aVarA.f309647g;
                    m2.j("MicroMsg.VLogVideoPlayer", hashCode() + ' ' + this.f309651d.f165638c + " finish check crop rect:[" + this.f309655h + ", " + this.f309656i + ", " + this.f309657j + ", " + this.f309658k + "], width:" + this.f309653f + ", height:" + this.f309654g, null);
                    z16 = true;
                }
                if (!z16) {
                    ((t0) t0.f344539d).h(new v(this), "VLogVideoPlayer_checkCropRect");
                    this.f309750x = true;
                }
            }
        }
        try {
            this.f309742p = new SurfaceTexture(this.f309648a);
            this.f309743q = new Surface(this.f309742p);
            this.f309749w = false;
            h63.j jVar = new h63.j(Looper.getMainLooper(), false, 0);
            this.f309744r = jVar;
            jVar.m(this.f309651d.f165638c);
            h63.j jVar2 = this.f309744r;
            if (jVar2 != null) {
                jVar2.f259376g = this.f309751y;
            }
            if (jVar2 != null && (surface = this.f309743q) != null) {
                h63.n nVar = jVar2.f259375f;
                m2.j("MicroMsg.VideoPlayerImpl", "%s set surface[%d] ", nVar.a(), Integer.valueOf(surface.hashCode()));
                nVar.f259396l.f259403w = surface;
            }
            h63.j jVar3 = this.f309744r;
            if (jVar3 != null) {
                jVar3.k(this.f309652e);
            }
            h63.j jVar4 = this.f309744r;
            if (jVar4 != null) {
                jVar4.l(false);
            }
            h63.j jVar5 = this.f309744r;
            if (jVar5 != null) {
                jVar5.j(false);
            }
            h63.j jVar6 = this.f309744r;
            if (jVar6 != null) {
                jVar6.g();
            }
            this.f309745s = j16;
            m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " prepare player, wait", null);
            synchronized (this.f309746t) {
                try {
                    this.f309746t.wait();
                } catch (Exception e16) {
                    m2.n("MicroMsg.VLogVideoPlayer", e16, hashCode() + " wait prepare lock error", new Object[0]);
                }
            }
            p0 p0Var = this.f309651d;
            kotlin.jvm.internal.o.e(p0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.VideoMaterial");
            int i18 = (int) (j16 + ((p1) p0Var).f165639d);
            if (i18 > 0) {
                h63.j jVar7 = this.f309744r;
                if (jVar7 != null) {
                    h63.n nVar2 = jVar7.f259375f;
                    m2.j("MicroMsg.VideoPlayerImpl", "%s seek to mSeekSec %d", nVar2.a(), Integer.valueOf(i18));
                    m2.m("MicroMsg.VideoPlayerImpl", "seek stack", new Object[0]);
                    if (nVar2.f259394j < 2) {
                        m2.s("MicroMsg.VideoPlayerImpl", "%s player is not ready[%d], how to seek[%d]?", nVar2.a(), Integer.valueOf(nVar2.f259394j), Integer.valueOf(i18));
                    } else {
                        h63.o oVar = nVar2.f259396l;
                        oVar.l();
                        h63.a aVar = nVar2.f259398n;
                        if (aVar != null) {
                            aVar.l();
                        }
                        nVar2.d(5);
                        if (i18 >= nVar2.f259390f) {
                            nVar2.f259388d.obtainMessage(9).sendToTarget();
                        } else {
                            oVar.f();
                            nVar2.f259393i.f259335c = oVar.s(i18);
                            oVar.t(5);
                            nVar2.e(5);
                            nVar2.c();
                        }
                    }
                }
                synchronized (this.f309747u) {
                    try {
                        m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " player seek wait:" + i18, null);
                        this.f309747u.wait(100L);
                    } catch (Exception e17) {
                        m2.n("MicroMsg.VLogVideoPlayer", e17, hashCode() + " wait seekLock error", new Object[0]);
                    }
                }
                m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " player seek wait finish", null);
            } else {
                m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " real seek time:" + i18 + ", not need to seek", null);
                this.f309748v = true;
                h63.j jVar8 = this.f309744r;
                if (jVar8 == null || jVar8.e()) {
                    z17 = false;
                }
                if (z17) {
                    m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " play directly start", null);
                    g();
                }
            }
            m2.j("MicroMsg.VLogVideoPlayer", hashCode() + " play finish cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
        } catch (Exception e18) {
            m2.n("MicroMsg.VLogVideoPlayer", e18, hashCode() + " prepare async error %s", e18.getMessage());
        }
    }

    @Override // nb4.b
    public void e() {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.VLogVideoPlayer", "%d player release [%s]", numValueOf, new c4());
        this.f309661n = false;
        h63.j jVar = this.f309744r;
        if (jVar != null) {
            jVar.f259376g = null;
        }
        if (jVar != null) {
            jVar.o();
        }
        h63.j jVar2 = this.f309744r;
        if (jVar2 != null) {
            jVar2.h();
        }
        this.f309744r = null;
        this.f309749w = false;
        Surface surface = this.f309743q;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.f309742p;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.f309742p = null;
        this.f309743q = null;
        this.f309662o = false;
    }

    @Override // nb4.b
    public void f() {
        this.f309661n = false;
        h63.j jVar = this.f309744r;
        if (jVar != null) {
            jVar.f259376g = null;
        }
        if (jVar != null) {
            jVar.o();
        }
        h63.j jVar2 = this.f309744r;
        if (jVar2 != null) {
            jVar2.h();
        }
        this.f309744r = null;
        this.f309749w = false;
        Surface surface = this.f309743q;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.f309742p;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.f309742p = null;
        this.f309743q = null;
    }

    public final boolean g() {
        if (this.f309744r == null || !this.f309749w) {
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(hashCode());
            objArr[1] = Boolean.valueOf(this.f309744r == null);
            objArr[2] = Boolean.valueOf(this.f309749w);
            m2.s("MicroMsg.VLogVideoPlayer", "%d player is null[%b] or it prepared [%b]", objArr);
            return false;
        }
        String str = "%d player start surface[%b], seekTime:" + this.f309745s;
        Object[] objArr2 = new Object[2];
        objArr2[0] = Integer.valueOf(hashCode());
        objArr2[1] = Boolean.valueOf(this.f309743q != null);
        m2.j("MicroMsg.VLogVideoPlayer", str, objArr2);
        h63.j jVar = this.f309744r;
        if (jVar != null) {
            jVar.n();
        }
        return true;
    }
}
