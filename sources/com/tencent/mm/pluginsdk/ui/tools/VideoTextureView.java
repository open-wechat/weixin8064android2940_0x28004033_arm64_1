package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.opengl.GLES20;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.tencent.mm.ui.base.MMTextureView;
import java.io.IOException;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes13.dex */
public class VideoTextureView extends MMTextureView implements w3 {
    public static final /* synthetic */ int R = 0;
    public boolean A;
    public final MediaPlayer.OnVideoSizeChangedListener B;
    public final MediaPlayer.OnPreparedListener C;
    public final MediaPlayer.OnSeekCompleteListener D;
    public final MediaPlayer.OnBufferingUpdateListener E;
    public final MediaPlayer.OnInfoListener F;
    public final MediaPlayer.OnCompletionListener G;
    public final MediaPlayer.OnErrorListener H;
    public long I;

    /* renamed from: J */
    public boolean f181040J;
    public boolean K;
    public boolean L;
    public final TextureView.SurfaceTextureListener M;
    public boolean N;
    public final j8 P;
    public float Q;

    /* renamed from: h */
    public String f181041h;

    /* renamed from: i */
    public int f181042i;

    /* renamed from: m */
    public Surface f181043m;

    /* renamed from: n */
    public MediaPlayer f181044n;

    /* renamed from: o */
    public boolean f181045o;

    /* renamed from: p */
    public int f181046p;

    /* renamed from: q */
    public int f181047q;

    /* renamed from: r */
    public boolean f181048r;

    /* renamed from: s */
    public r3 f181049s;

    /* renamed from: t */
    public v3 f181050t;

    /* renamed from: u */
    public t3 f181051u;

    /* renamed from: v */
    public s3 f181052v;

    /* renamed from: w */
    public u3 f181053w;

    /* renamed from: x */
    public long f181054x;

    /* renamed from: y */
    public long f181055y;

    /* renamed from: z */
    public int f181056z;

    public VideoTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void E(SurfaceTexture surfaceTexture) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, null);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfig, surfaceTexture, new int[]{12344});
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        egl10.eglSwapBuffers(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
    }

    public void F() throws IllegalStateException {
        Surface surface;
        if (this.f181044n == null || !this.f181045o || (surface = this.f181043m) == null || !surface.isValid()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d flush surface start time[%d] ", Integer.valueOf(hashCode()), Integer.valueOf(getCurrentPosition()));
        this.L = true;
        this.f181044n.setVolume(0.0f, 0.0f);
        this.f181044n.start();
    }

    public final void G() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f181041h) || this.f181043m == null) {
            return;
        }
        H();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d open video %s", Integer.valueOf(hashCode()), this.f181041h);
        try {
            sn.g gVar = new sn.g();
            this.f181044n = gVar;
            gVar.setOnPreparedListener(this.C);
            this.f181044n.setOnVideoSizeChangedListener(this.B);
            this.f181045o = false;
            this.f181042i = -1;
            this.f181056z = 0;
            this.f181044n.setOnCompletionListener(this.G);
            this.f181044n.setOnErrorListener(this.H);
            this.f181044n.setOnSeekCompleteListener(this.D);
            this.f181044n.setOnBufferingUpdateListener(this.E);
            this.f181044n.setOnInfoListener(this.F);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181041h)) {
                this.f181044n.setDataSource(this.f181041h);
            }
            this.f181044n.setSurface(this.f181043m);
            this.f181044n.setAudioStreamType(3);
            this.f181044n.setScreenOnWhilePlaying(true);
            this.f181044n.prepareAsync();
            this.f181047q = this.f181044n.getVideoHeight();
            this.f181046p = this.f181044n.getVideoWidth();
            setMute(this.N);
            I(this.Q);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d open video success player[%s] ", Integer.valueOf(hashCode()), Integer.valueOf(this.f181044n.hashCode()));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e16, "prepare async error path", new Object[0]);
            r3 r3Var = this.f181049s;
            if (r3Var != null) {
                r3Var.onError(-1, -1);
            }
        }
    }

    public final void H() throws IllegalStateException {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(hashCode());
        objArr[1] = Boolean.valueOf(this.f181045o);
        objArr[2] = Boolean.valueOf(this.f181044n == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d release media player isPrepared[%b] player is null[%b] ", objArr);
        MediaPlayer mediaPlayer = this.f181044n;
        if (mediaPlayer != null) {
            mediaPlayer.setOnErrorListener(null);
            this.f181044n.setOnVideoSizeChangedListener(null);
            try {
                this.f181044n.stop();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e16, "stop media player error", new Object[0]);
            }
            try {
                this.f181044n.reset();
                this.f181044n.release();
                this.f181044n.setOnBufferingUpdateListener(null);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e17, "reset media player error", new Object[0]);
            }
        }
        this.f181044n = null;
    }

    public boolean I(float f16) {
        if (f16 <= 0.0f) {
            return false;
        }
        this.Q = f16;
        if (!eo.h.c(23)) {
            return false;
        }
        float f17 = this.Q;
        try {
            if (this.f181044n != null && eo.h.c(23)) {
                PlaybackParams playbackParams = this.f181044n.getPlaybackParams();
                if (playbackParams == null) {
                    playbackParams = new PlaybackParams();
                }
                this.f181044n.setPlaybackParams(playbackParams.setSpeed(f17));
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e16, "%s handle play rate error", Integer.valueOf(hashCode()));
            return false;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void a(double d16, boolean z16) throws IllegalStateException {
        f(d16);
        this.f181048r = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean b(Context context, boolean z16) {
        return start();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f181044n;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo((int) d16);
            this.f181048r = true;
            this.f181044n.getCurrentPosition();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.f181044n;
        return (mediaPlayer == null || !this.f181045o) ? mediaPlayer == null ? -1 : 0 : mediaPlayer.getCurrentPosition();
    }

    public int getDownloadPercent() {
        return this.f181056z;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() {
        MediaPlayer mediaPlayer = this.f181044n;
        if (mediaPlayer == null || !this.f181045o) {
            this.f181042i = -1;
            return -1;
        }
        int i16 = this.f181042i;
        if (i16 > 0) {
            return i16;
        }
        int duration = mediaPlayer.getDuration();
        this.f181042i = duration;
        return duration;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public double getLastProgresstime() {
        return 0.0d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public long getLastSurfaceUpdateTime() {
        return this.I;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    /* renamed from: getVideoPath */
    public String getF164603m() {
        return this.f181041h;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.f181044n;
        boolean zIsPlaying = false;
        if (mediaPlayer != null && this.f181045o && !this.K && !this.L) {
            try {
                zIsPlaying = mediaPlayer.isPlaying();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e16, "isPlaying", new Object[0]);
            }
        }
        hashCode();
        return zIsPlaying;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void onDetach() {
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f181046p == 0 || this.f181047q == 0) {
            setMeasuredDimension(1, 1);
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        int i18 = this.f181046p;
        int i19 = this.f181047q;
        j8 j8Var = this.P;
        j8Var.a(defaultSize, defaultSize2, i18, i19);
        setMeasuredDimension(j8Var.f181289g, j8Var.f181290h);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f181044n;
        if (mediaPlayer != null && this.f181045o && mediaPlayer.isPlaying()) {
            this.f181044n.pause();
        }
        this.f181048r = false;
    }

    public void setForceScaleFullScreen(boolean z16) {
        this.P.f181283a = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setLoop(boolean z16) {
        MediaPlayer mediaPlayer = this.f181044n;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z16);
        }
        this.A = true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d set mute %b", Integer.valueOf(hashCode()), Boolean.valueOf(z16));
        this.N = z16;
        MediaPlayer mediaPlayer = this.f181044n;
        if (mediaPlayer != null) {
            if (z16) {
                mediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                mediaPlayer.setVolume(1.0f, 1.0f);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnInfoCallback(s3 s3Var) {
        this.f181052v = s3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSeekCompleteCallback(t3 t3Var) {
        this.f181051u = t3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSurfaceCallback(u3 u3Var) {
        this.f181053w = u3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOneTimeVideoTextureUpdateCallback(v3 v3Var) {
        this.f181050t = v3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
    }

    public void setScaleType(com.tencent.mm.pluginsdk.ui.k1 k1Var) {
        this.P.d(k1Var);
        requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setThumb(Bitmap bitmap) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoCallback(r3 r3Var) {
        this.f181049s = r3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f181041h = str;
        this.f181048r = false;
        G();
        requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (this.f181043m == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoTextureView", "%d it surface not ready, do not start", Integer.valueOf(hashCode()));
            this.f181040J = true;
            this.f181048r = true;
            return false;
        }
        long jI1 = this.f181054x;
        if (jI1 == 0) {
            jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        }
        this.f181054x = jI1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "start %d mIsPrepared %b pauseWhenUpdated %b", Long.valueOf(jI1), Boolean.valueOf(this.f181045o), Boolean.valueOf(this.K));
        MediaPlayer mediaPlayer = this.f181044n;
        if (mediaPlayer != null && this.f181045o) {
            if (this.K) {
                this.K = false;
                setMute(this.N);
            }
            this.f181044n.start();
            this.f181048r = true;
            return true;
        }
        if (mediaPlayer != null || !this.f181045o) {
            this.f181048r = true;
            return false;
        }
        this.f181048r = true;
        G();
        requestLayout();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() throws IllegalStateException {
        SurfaceTexture surfaceTexture;
        long j16 = this.f181055y;
        long j17 = j16 > 0 ? j16 - this.f181054x : 2147483647L;
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1() - this.f181054x;
        int duration = ((int) (j17 > jI1 ? jI1 : j17)) * 1000;
        if (duration > getDuration()) {
            duration = getDuration();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "stop : dur:%d stop:%d comp:%d", Integer.valueOf(getDuration()), Long.valueOf(jI1), Long.valueOf(j17));
        r3 r3Var = this.f181049s;
        if (r3Var != null) {
            r3Var.p(duration, getDuration());
        }
        H();
        this.P.c();
        try {
            if (this.f181043m != null && this.f181045o && (surfaceTexture = getSurfaceTexture()) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d releaseSurface", Integer.valueOf(hashCode()));
                E(surfaceTexture);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e16, "release surface", new Object[0]);
        }
        this.f181041h = "";
        this.f181056z = 0;
        this.f181045o = false;
        this.f181048r = false;
        this.I = 0L;
    }

    public VideoTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f181043m = null;
        this.f181044n = null;
        this.f181054x = 0L;
        this.f181055y = 0L;
        this.f181056z = 0;
        this.A = false;
        this.B = new a8(this);
        this.C = new b8(this);
        this.D = new c8(this);
        this.E = new d8(this);
        this.F = new e8(this);
        this.G = new f8(this);
        this.H = new g8(this);
        this.I = 0L;
        this.f181040J = false;
        this.K = false;
        this.L = false;
        h8 h8Var = new h8(this);
        this.M = h8Var;
        this.N = false;
        this.P = new j8();
        this.Q = -1.0f;
        this.f181046p = 0;
        this.f181047q = 0;
        setSurfaceTextureListener(h8Var);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }
}
