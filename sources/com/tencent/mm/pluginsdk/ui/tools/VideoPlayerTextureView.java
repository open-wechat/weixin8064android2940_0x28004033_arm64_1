package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.base.MMTextureView;
import java.util.Objects;

@Deprecated
/* loaded from: classes13.dex */
public class VideoPlayerTextureView extends MMTextureView implements w3 {
    public h63.b A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public SurfaceTexture F;
    public boolean G;
    public final h63.c H;
    public final TextureView.SurfaceTextureListener I;

    /* renamed from: J */
    public final j8 f181005J;

    /* renamed from: h */
    public final String f181006h;

    /* renamed from: i */
    public String f181007i;

    /* renamed from: m */
    public h63.j f181008m;

    /* renamed from: n */
    public int f181009n;

    /* renamed from: o */
    public int f181010o;

    /* renamed from: p */
    public int f181011p;

    /* renamed from: q */
    public boolean f181012q;

    /* renamed from: r */
    public boolean f181013r;

    /* renamed from: s */
    public boolean f181014s;

    /* renamed from: t */
    public Surface f181015t;

    /* renamed from: u */
    public long f181016u;

    /* renamed from: v */
    public boolean f181017v;

    /* renamed from: w */
    public r3 f181018w;

    /* renamed from: x */
    public v3 f181019x;

    /* renamed from: y */
    public t3 f181020y;

    /* renamed from: z */
    public u3 f181021z;

    public VideoPlayerTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void E() {
        h63.o oVar;
        if (this.f181008m == null || !this.f181012q || this.f181015t == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f181006h, "%d flush surface start ", Integer.valueOf(hashCode()));
        h63.n nVar = this.f181008m.f259375f;
        if (nVar == null || (oVar = nVar.f259396l) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerImpl", "%s player flush surface", nVar.a());
        oVar.t(10);
        nVar.b(nVar.f259386b, SystemClock.elapsedRealtime(), 0L);
    }

    public void F(SurfaceTexture surfaceTexture, int i16, int i17) {
        Object[] objArr = {Integer.valueOf(hashCode()), Integer.valueOf(surfaceTexture.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(this.D)};
        String str = this.f181006h;
        com.tencent.mm.sdk.platformtools.m2.j(str, "handleOnSurfaceTextureAvailable %d surface[%d] available [%d, %d] pauseByDestroyed[%b]", objArr);
        try {
            C();
            I(this.f181015t);
            try {
                if (this.G) {
                    if (this.F == null) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "first time to onSurfaceTextureAvailable", null);
                        this.F = surfaceTexture;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "video view onSurfaceTextureAvailable from detach to attach", null);
                        setSurfaceTexture(this.F);
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e(str, th6.toString(), null);
            }
            if (!this.G || this.F == null) {
                this.f181015t = new Surface(surfaceTexture);
            } else {
                this.f181015t = new Surface(this.F);
            }
            this.f181015t.hashCode();
            h63.j jVar = this.f181008m;
            if (jVar == null || !this.f181012q) {
                H();
            } else {
                jVar.b(this.f181015t);
                if (this.D) {
                    this.f181008m.n();
                } else {
                    this.E = true;
                    this.f181016u = 0L;
                    this.f181008m.k(true);
                    this.f181008m.n();
                }
                this.D = false;
            }
            J();
            u3 u3Var = this.f181021z;
            if (u3Var != null) {
                u3Var.l();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "onSurfaceTextureAvailable failed", new Object[0]);
        }
    }

    public void G(SurfaceTexture surfaceTexture) {
        h63.j jVar;
        if (this.E && this.f181016u > 0 && (jVar = this.f181008m) != null) {
            jVar.f();
            this.f181008m.k(this.f181013r);
            this.E = false;
        }
        if (this.f181016u > 0 && this.f181019x != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f181006h, "%d notify surface update", Integer.valueOf(hashCode()));
            this.f181019x.q();
            this.f181019x = null;
        }
        this.f181016u = System.currentTimeMillis();
    }

    public void H() {
        Object[] objArr = {Integer.valueOf(hashCode()), this.f181007i, this.f181015t};
        String str = this.f181006h;
        com.tencent.mm.sdk.platformtools.m2.j(str, "%d open video [%s] [%s]", objArr);
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            jVar.f259376g = null;
            jVar.o();
            this.f181008m.h();
            this.f181008m = null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f181007i) || this.f181015t == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "%d open video but path is null or mSurface is null", Integer.valueOf(hashCode()));
            return;
        }
        try {
            this.f181012q = false;
            this.f181008m = new h63.j(Looper.getMainLooper(), false, 0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181007i)) {
                this.f181008m.m(this.f181007i);
            }
            h63.j jVar2 = this.f181008m;
            h63.b bVar = this.A;
            if (bVar != null) {
                h63.n nVar = jVar2.f259375f;
                if (nVar != null) {
                    nVar.f259396l.f259354g = bVar;
                }
            } else {
                jVar2.getClass();
            }
            this.f181008m.l(this.B);
            this.f181008m.j(this.C);
            h63.j jVar3 = this.f181008m;
            jVar3.f259376g = this.H;
            Surface surface = this.f181015t;
            if (surface != null) {
                h63.n nVar2 = jVar3.f259375f;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerImpl", "%s set surface[%d] ", nVar2.a(), Integer.valueOf(surface.hashCode()));
                nVar2.f259396l.f259403w = surface;
            }
            this.f181008m.f259375f.f259396l.getClass();
            if (this.f181015t != null) {
                this.f181008m.g();
            } else if (this.f181017v) {
                this.f181008m.g();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "prepare async error %s", e16.getMessage());
            r3 r3Var = this.f181018w;
            if (r3Var != null) {
                r3Var.onError(-1, -1);
            }
        }
    }

    public void I(Surface surface) {
        Objects.toString(surface);
        if (surface != null) {
            surface.hashCode();
        }
        ((rd5.t0) rd5.t0.f344539d).g(new l7(this, surface));
    }

    public void J() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        if (layoutParams == null || layoutParams.getRule(13) == -1) {
            return;
        }
        layoutParams.addRule(13);
        setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void a(double d16, boolean z16) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(hashCode());
        objArr[1] = Double.valueOf(d16);
        objArr[2] = Boolean.valueOf(this.f181008m == null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f181006h, "%d seekTo:%f  play is null?[%b", objArr);
        this.f181014s = z16;
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            jVar.i((int) d16, true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean b(Context context, boolean z16) {
        return start();
    }

    public void f(double d16) {
        a(d16, true);
    }

    public void finalize() {
        Surface surface = this.f181015t;
        if (surface == null || !surface.isValid()) {
            return;
        }
        this.f181015t.release();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            return jVar.c();
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() {
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            return (int) jVar.f259375f.f259390f;
        }
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public double getLastProgresstime() {
        return 0.0d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public long getLastSurfaceUpdateTime() {
        return this.f181016u;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /* renamed from: getVideoPath */
    public String getF164603m() {
        return this.f181007i;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            return jVar.e();
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void onDetach() {
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        View.getDefaultSize(1, i16);
        View.getDefaultSize(1, i17);
        if (this.f181010o == 0 || this.f181009n == 0) {
            setMeasuredDimension(1, 1);
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        int i18 = this.f181010o;
        int i19 = this.f181009n;
        j8 j8Var = this.f181005J;
        j8Var.a(defaultSize, defaultSize2, i18, i19);
        int i26 = j8Var.f181289g;
        int i27 = j8Var.f181290h;
        int i28 = this.f181011p;
        if (i28 == 90 || i28 == 270) {
            Matrix matrix = new Matrix();
            matrix.set(getMatrix());
            float f16 = i26;
            float f17 = f16 / 2.0f;
            float f18 = i27;
            float f19 = f18 / 2.0f;
            float f26 = f18 / f16;
            if (getScaleX() != 1.0f || getScaleY() != 1.0f) {
                matrix.setScale(getScaleX(), getScaleY(), f17, f19);
            }
            matrix.postRotate(this.f181011p, f17, f19);
            matrix.postScale(1.0f / f26, f26, f17, f19);
            setTransform(matrix);
        }
        setMeasuredDimension(i26, i27);
    }

    public void pause() {
        h63.j jVar = this.f181008m;
        if (jVar != null && jVar.e()) {
            this.f181008m.f();
        }
        this.D = false;
        this.f181014s = false;
    }

    public void setForceScaleFullScreen(boolean z16) {
        this.f181005J.f181283a = z16;
    }

    public void setIOnlineCache(h63.b bVar) {
        this.A = bVar;
    }

    public void setIsOnlineVideoType(boolean z16) {
        this.C = z16;
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            jVar.j(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setLoop(boolean z16) {
    }

    public void setMute(boolean z16) {
        this.f181013r = z16;
        try {
            if (this.f181008m != null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f181006h, "%d set mute [%b]", Integer.valueOf(hashCode()), Boolean.valueOf(z16));
                this.f181008m.k(z16);
            }
        } catch (Exception unused) {
        }
    }

    public void setNeedOperateSurfaceTexture(boolean z16) {
        this.G = z16;
    }

    public void setNeedResetExtractor(boolean z16) {
        this.B = z16;
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            jVar.l(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnInfoCallback(s3 s3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSeekCompleteCallback(t3 t3Var) {
        this.f181020y = t3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSurfaceCallback(u3 u3Var) {
        this.f181021z = u3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOneTimeVideoTextureUpdateCallback(v3 v3Var) {
        this.f181019x = v3Var;
    }

    public void setOpenWithNoneSurface(boolean z16) {
        this.f181017v = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
    }

    public void setScaleType(com.tencent.mm.pluginsdk.ui.k1 k1Var) {
        if (this.f181005J.d(k1Var)) {
            requestLayout();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setThumb(Bitmap bitmap) {
    }

    public void setUseMp4Extrator(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoCallback(r3 r3Var) {
        this.f181018w = r3Var;
    }

    public void setVideoPath(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f181006h, "%d set video path [%s]", Integer.valueOf(hashCode()), str);
        this.f181007i = str;
        H();
        requestLayout();
    }

    public boolean start() {
        h63.j jVar = this.f181008m;
        String str = this.f181006h;
        if (jVar == null || !this.f181012q) {
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(hashCode());
            objArr[1] = Boolean.valueOf(this.f181008m == null);
            objArr[2] = Boolean.valueOf(this.f181012q);
            com.tencent.mm.sdk.platformtools.m2.s(str, "%d player is null[%b] or it prepared [%b]", objArr);
            return false;
        }
        Object[] objArr2 = new Object[4];
        objArr2[0] = Integer.valueOf(hashCode());
        objArr2[1] = Boolean.valueOf(this.E);
        objArr2[2] = Boolean.valueOf(this.D);
        objArr2[3] = Boolean.valueOf(this.f181015t != null);
        com.tencent.mm.sdk.platformtools.m2.j(str, "%d player start pauseWhenUpdated[%b] pauseByDestroyed[%b] surface[%b]", objArr2);
        if (this.f181015t == null) {
            this.D = true;
            return true;
        }
        if (!this.E) {
            this.f181008m.n();
            return true;
        }
        this.D = true;
        this.E = false;
        setMute(this.f181013r);
        return true;
    }

    public void stop() {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(this.f181006h, "%d player stop [%s]", numValueOf, new com.tencent.mm.sdk.platformtools.c4());
        h63.j jVar = this.f181008m;
        if (jVar != null) {
            jVar.f259376g = null;
            jVar.o();
            this.f181008m.h();
            this.f181008m = null;
        }
        this.f181011p = 0;
        this.f181009n = 0;
        this.f181010o = 0;
        this.f181005J.c();
        this.f181012q = false;
        this.f181007i = null;
        this.f181016u = 0L;
    }

    public VideoPlayerTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f181006h = "MicroMsg.VideoPlayerTextureView@" + hashCode();
        this.f181011p = 0;
        this.f181012q = false;
        this.f181014s = true;
        this.f181016u = 0L;
        this.f181017v = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.G = false;
        this.H = new j7(this);
        k7 k7Var = new k7(this);
        this.I = k7Var;
        this.f181005J = new j8();
        this.f181010o = 0;
        this.f181009n = 0;
        setSurfaceTextureListener(k7Var);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }
}
