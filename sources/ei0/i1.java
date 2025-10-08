package ei0;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;

/* loaded from: classes13.dex */
public final class i1 {

    /* renamed from: p */
    public static final oh5.g f221423p;

    /* renamed from: q */
    public static final oh5.g f221424q;

    /* renamed from: a */
    public final v0 f221425a;

    /* renamed from: b */
    public Bitmap f221426b;

    /* renamed from: c */
    public final oh5.g f221427c;

    /* renamed from: d */
    public Surface f221428d;

    /* renamed from: e */
    public View f221429e;

    /* renamed from: f */
    public ri0.z0 f221430f;

    /* renamed from: g */
    public final e4 f221431g;

    /* renamed from: h */
    public final oh5.g f221432h;

    /* renamed from: i */
    public final Size f221433i;

    /* renamed from: j */
    public final Point f221434j;

    /* renamed from: k */
    public Size f221435k;

    /* renamed from: l */
    public Size f221436l;

    /* renamed from: m */
    public final Point f221437m;

    /* renamed from: n */
    public int f221438n;

    /* renamed from: o */
    public int f221439o;

    static {
        new z0(null);
        f221423p = oh5.h.a(y0.f221526d);
        f221424q = oh5.h.a(x0.f221523d);
    }

    public i1(v0 absLiveTRTCCore) {
        kotlin.jvm.internal.o.g(absLiveTRTCCore, "absLiveTRTCCore");
        this.f221425a = absLiveTRTCCore;
        this.f221427c = oh5.h.a(e1.f221394d);
        this.f221431g = new e4("liveScreenShareTimer", (d4) new g1(this), true);
        this.f221432h = oh5.h.a(c1.f221388d);
        this.f221433i = new Size(((Number) ((oh5.n) oh5.h.a(h1.f221410d)).getValue()).intValue(), ((Number) ((oh5.n) oh5.h.a(d1.f221391d)).getValue()).intValue());
        this.f221434j = new Point(0, 0);
        oh5.g gVar = f221423p;
        int iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
        oh5.g gVar2 = f221424q;
        this.f221435k = new Size(iIntValue, ((Number) ((oh5.n) gVar2).getValue()).intValue());
        this.f221436l = new Size(((Number) ((oh5.n) gVar).getValue()).intValue(), ((Number) ((oh5.n) gVar2).getValue()).intValue());
        this.f221437m = new Point(lk.a(a3.f181960a, 16), 0);
    }

    public final Point a() {
        return (Point) ((oh5.n) this.f221427c).getValue();
    }

    public final void b() {
        ri0.z0 z0Var = this.f221430f;
        if (z0Var != null) {
            z0Var.f346293e.removeCallbacksAndMessages(null);
            HandlerThread handlerThread = z0Var.f346294f;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            ri0.f1 f1Var = z0Var.f346295g;
            if (f1Var != null) {
                f1Var.n();
            }
            um0.h hVar = z0Var.f346300l;
            if (hVar != null) {
                um0.i.f374260a.s(hVar);
            }
            Surface surface = z0Var.f346299k;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = z0Var.f346296h;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
        this.f221430f = null;
        this.f221428d = null;
        this.f221429e = null;
        a().set(0, 0);
        this.f221431g.d();
        this.f221438n = 0;
        this.f221439o = 0;
    }

    public final void c(int i16, int i17) {
        if (i16 == this.f221435k.getWidth() && i17 == this.f221435k.getHeight()) {
            return;
        }
        m2.j("LiveTrtcCoreScreenShare", "updatePreviewSize from:" + this.f221435k + " to:" + i16 + '*' + i17, null);
        this.f221435k = new Size(i16, i17);
    }
}
