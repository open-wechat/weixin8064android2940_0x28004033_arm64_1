package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public class VideoSurfaceView extends SurfaceView implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public String f181025d;

    /* renamed from: e, reason: collision with root package name */
    public int f181026e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceHolder f181027f;

    /* renamed from: g, reason: collision with root package name */
    public MediaPlayer f181028g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f181029h;

    /* renamed from: i, reason: collision with root package name */
    public int f181030i;

    /* renamed from: m, reason: collision with root package name */
    public int f181031m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f181032n;

    /* renamed from: o, reason: collision with root package name */
    public r3 f181033o;

    /* renamed from: p, reason: collision with root package name */
    public final MediaPlayer.OnVideoSizeChangedListener f181034p;

    /* renamed from: q, reason: collision with root package name */
    public final MediaPlayer.OnPreparedListener f181035q;

    /* renamed from: r, reason: collision with root package name */
    public final MediaPlayer.OnCompletionListener f181036r;

    /* renamed from: s, reason: collision with root package name */
    public final MediaPlayer.OnErrorListener f181037s;

    /* renamed from: t, reason: collision with root package name */
    public final SurfaceHolder.Callback f181038t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f181039u;

    public VideoSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void c(VideoSurfaceView videoSurfaceView) {
        int i16;
        int i17 = videoSurfaceView.f181031m;
        if (i17 == 0 || (i16 = videoSurfaceView.f181030i) == 0) {
            return;
        }
        videoSurfaceView.getWidth();
        videoSurfaceView.getHeight();
        int width = videoSurfaceView.getWidth();
        int height = videoSurfaceView.getHeight();
        if (width <= 0) {
            width = i16;
        }
        if (height <= 0) {
            height = i17;
        }
        float f16 = i16;
        float f17 = (width * 1.0f) / f16;
        float f18 = i17;
        float f19 = (height * 1.0f) / f18;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) videoSurfaceView.getLayoutParams();
        if (f17 > f19) {
            layoutParams.width = (int) (f16 * f19);
            layoutParams.height = height;
        } else {
            layoutParams.width = width;
            layoutParams.height = (int) (f18 * f17);
        }
        layoutParams.addRule(13);
        videoSurfaceView.setLayoutParams(layoutParams);
        videoSurfaceView.f181028g.getVideoWidth();
        videoSurfaceView.f181028g.getVideoHeight();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void a(double d16, boolean z16) throws IllegalStateException {
        f(d16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean b(Context context, boolean z16) throws IllegalStateException {
        start();
        return true;
    }

    public final void d() {
        if (this.f181025d == null || this.f181027f == null) {
            return;
        }
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f181028g.release();
            this.f181028g = null;
        }
        try {
            sn.g gVar = new sn.g();
            this.f181028g = gVar;
            gVar.setOnPreparedListener(this.f181035q);
            this.f181028g.setOnVideoSizeChangedListener(this.f181034p);
            this.f181029h = false;
            this.f181026e = -1;
            this.f181028g.setOnCompletionListener(this.f181036r);
            this.f181028g.setOnErrorListener(this.f181037s);
            this.f181028g.setDataSource(this.f181025d);
            this.f181028g.setDisplay(this.f181027f);
            this.f181028g.setAudioStreamType(3);
            this.f181028g.setScreenOnWhilePlaying(true);
            this.f181028g.prepareAsync();
            this.f181031m = this.f181028g.getVideoHeight();
            this.f181030i = this.f181028g.getVideoWidth();
            setMute(this.f181039u);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoSurfaceView", e16, "prepare async error %s", e16.getMessage());
            r3 r3Var = this.f181033o;
            if (r3Var != null) {
                r3Var.onError(-1, -1);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo((int) d16);
            start();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer == null || !this.f181029h) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public int getDuration() {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer == null || !this.f181029h) {
            this.f181026e = -1;
            return -1;
        }
        int i16 = this.f181026e;
        if (i16 > 0) {
            return i16;
        }
        int duration = mediaPlayer.getDuration();
        this.f181026e = duration;
        return duration;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public double getLastProgresstime() {
        return 0.0d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public long getLastSurfaceUpdateTime() {
        return 0L;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public String getVideoPath() {
        return this.f181025d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer == null || !this.f181029h) {
            return false;
        }
        return mediaPlayer.isPlaying();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void onDetach() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer != null && this.f181029h && mediaPlayer.isPlaying()) {
            this.f181028g.pause();
        }
        this.f181032n = false;
    }

    public void setForceScaleFullScreen(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setLoop(boolean z16) {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
        this.f181039u = z16;
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer != null) {
            if (z16) {
                mediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                mediaPlayer.setVolume(0.5f, 0.5f);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnInfoCallback(s3 s3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSeekCompleteCallback(t3 t3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOnSurfaceCallback(u3 u3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setOneTimeVideoTextureUpdateCallback(v3 v3Var) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setPlayProgressCallback(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setThumb(Bitmap bitmap) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoCallback(r3 r3Var) {
        this.f181033o = r3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        this.f181025d = str;
        this.f181032n = false;
        d();
        requestLayout();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer == null || !this.f181029h) {
            this.f181032n = true;
        } else {
            mediaPlayer.start();
            this.f181032n = false;
        }
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f181028g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f181028g.release();
            this.f181028g = null;
        }
    }

    public VideoSurfaceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f181027f = null;
        this.f181028g = null;
        this.f181034p = new t7(this);
        this.f181035q = new u7(this);
        this.f181036r = new v7(this);
        this.f181037s = new w7(this);
        x7 x7Var = new x7(this);
        this.f181038t = x7Var;
        this.f181039u = false;
        this.f181030i = 0;
        this.f181031m = 0;
        getHolder().addCallback(x7Var);
        getHolder().setType(3);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
    }
}
