package l65;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.tavkit.composition.TAVClip;
import com.tencent.tavkit.composition.model.TAVAudioConfiguration;
import com.tencent.tavkit.composition.resource.TAVResource;
import oh5.f0;

/* loaded from: classes13.dex */
public final class j {

    /* renamed from: v */
    public static final i f296185v = new i(null);

    /* renamed from: a */
    public final String f296186a;

    /* renamed from: b */
    public final int f296187b;

    /* renamed from: c */
    public long f296188c;

    /* renamed from: d */
    public long f296189d;

    /* renamed from: e */
    public long f296190e;

    /* renamed from: f */
    public long f296191f;

    /* renamed from: g */
    public long f296192g;

    /* renamed from: h */
    public float f296193h;

    /* renamed from: i */
    public float f296194i;

    /* renamed from: j */
    public long f296195j;

    /* renamed from: k */
    public int f296196k;

    /* renamed from: l */
    public int f296197l;

    /* renamed from: m */
    public int f296198m;

    /* renamed from: n */
    public Rect f296199n;

    /* renamed from: o */
    public Rect f296200o;

    /* renamed from: p */
    public boolean f296201p;

    /* renamed from: q */
    public o f296202q;

    /* renamed from: r */
    public long f296203r;

    /* renamed from: s */
    public long f296204s;

    /* renamed from: t */
    public final boolean f296205t;

    /* renamed from: u */
    public TAVClip f296206u;

    public j(String path, int i16) {
        Bitmap bitmap;
        f0 f0Var;
        kotlin.jvm.internal.o.g(path, "path");
        this.f296186a = path;
        this.f296187b = i16;
        this.f296193h = 1.0f;
        this.f296194i = 1.0f;
        this.f296199n = new Rect();
        this.f296200o = new Rect();
        this.f296201p = true;
        this.f296202q = new o(null, null, 0L, 7, null);
        this.f296205t = true;
        r65.b.c("CompositionTrack", "create VCLogCompositionTrack path:" + path + ", type:" + i16 + ", id:" + this.f296188c, new Object[0]);
        if (i16 == 1) {
            a();
            synchronized (m.f296207a) {
                bitmap = (Bitmap) m.f296210d.get(path);
            }
            if (bitmap != null) {
                this.f296196k = bitmap.getWidth();
                this.f296197l = bitmap.getHeight();
                r65.b.c("CompositionTrack", "initImageClipInfo sourceWidth:" + this.f296196k + ", sourceHeight:" + this.f296197l, new Object[0]);
            }
        } else if (i16 == 2 || i16 == 3) {
            q qVarD = m.f296207a.d(path);
            if (qVarD != null) {
                this.f296196k = qVarD.f296219a;
                this.f296197l = qVarD.f296220b;
                r65.b.c("CompositionTrack", "initVideoClipInfo, sourceWidth:" + this.f296196k + ", sourceHeight:" + this.f296197l, new Object[0]);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                r65.b.c("CompositionTrack", "initVideoClipInfo failed", new Object[0]);
            }
        }
        this.f296195j = a().getDuration().getTimeUs() / 1000;
        e(0L);
        d(this.f296195j);
        b(this.f296192g);
    }

    public final TAVResource a() {
        return m.f296207a.c(this);
    }

    public final void b(long j16) {
        if (j16 >= 0) {
            this.f296190e = j16;
        }
    }

    public final void c(long j16) {
        if (j16 >= 0) {
            this.f296189d = j16;
        }
    }

    public final void d(long j16) {
        if (j16 >= 0) {
            this.f296192g = j16;
        }
    }

    public final void e(long j16) {
        if (j16 >= 0) {
            this.f296191f = j16;
        }
    }

    public final void f(float f16) {
        this.f296194i = f16;
        if (this.f296187b != 2 || this.f296205t) {
            TAVClip tAVClip = this.f296206u;
            TAVAudioConfiguration audioConfiguration = tAVClip != null ? tAVClip.getAudioConfiguration() : null;
            if (audioConfiguration == null) {
                return;
            }
            audioConfiguration.setVolume(f16);
        }
    }

    public final void g() {
        b((long) (this.f296189d + ((this.f296192g - this.f296191f) / this.f296193h)));
    }
}
