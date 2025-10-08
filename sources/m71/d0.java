package m71;

import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes13.dex */
public class d0 extends a {

    /* renamed from: q */
    public MediaPlayer f302982q;

    /* renamed from: r */
    public final MediaPlayer.OnErrorListener f302983r;

    public d0() {
        w wVar = new w(this);
        x xVar = new x(this);
        y yVar = new y(this);
        z zVar = new z(this);
        a0 a0Var = new a0(this);
        b0 b0Var = new b0(this);
        this.f302983r = b0Var;
        c0 c0Var = new c0(this);
        sn.g gVar = new sn.g();
        this.f302982q = gVar;
        gVar.setScreenOnWhilePlaying(true);
        this.f302982q.setAudioStreamType(3);
        this.f302982q.setOnInfoListener(zVar);
        this.f302982q.setOnErrorListener(b0Var);
        this.f302982q.setOnPreparedListener(wVar);
        this.f302982q.setOnCompletionListener(yVar);
        this.f302982q.setOnSeekCompleteListener(a0Var);
        this.f302982q.setOnVideoSizeChangedListener(xVar);
        this.f302982q.setOnBufferingUpdateListener(c0Var);
    }

    public final boolean J() {
        return this.f302982q != null;
    }

    public final void K(int i16) {
        MediaPlayer.OnErrorListener onErrorListener = this.f302983r;
        if (onErrorListener != null) {
            ((b0) onErrorListener).onError(this.f302982q, -1024, i16);
        }
    }

    @Override // m71.e
    public void a(boolean z16) {
        try {
            if (J()) {
                this.f302982q.setLooping(z16);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s setLooping fail", Integer.valueOf(hashCode()));
            K(-10);
        }
    }

    @Override // m71.e
    public void c(float f16, float f17) {
        try {
            if (J()) {
                this.f302982q.setVolume(f16, f17);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s setVolume fail", Integer.valueOf(hashCode()));
            K(-13);
        }
    }

    @Override // m71.e
    public boolean e(float f16) throws IllegalStateException {
        if (f16 <= 0.0f) {
            return false;
        }
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s setSpeed fail", Integer.valueOf(hashCode()));
            K(-14);
        }
        if (!J()) {
            m2.s("MicroMsg.SameLayer.SystemMediaPlayer", "%s setSpeed, current system(%d) not support play speed setting", Integer.valueOf(hashCode()), Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        PlaybackParams playbackParams = this.f302982q.getPlaybackParams();
        playbackParams.setSpeed(f16);
        if (this.f302982q.isPlaying()) {
            this.f302982q.setPlaybackParams(playbackParams);
        } else {
            this.f302982q.setPlaybackParams(playbackParams);
            this.f302982q.pause();
        }
        return true;
    }

    @Override // m71.e
    public int getCurrentPosition() {
        try {
            if (!J()) {
                return 0;
            }
            int i16 = this.f302952a;
            if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 6) {
                return this.f302982q.getCurrentPosition();
            }
            return 0;
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s getCurrentPosition fail", Integer.valueOf(hashCode()));
            K(-15);
            return 0;
        }
    }

    @Override // m71.e
    public int getDuration() {
        int i16;
        try {
            if (!J() || (i16 = this.f302952a) == -1 || i16 == 1 || i16 == 0) {
                return 0;
            }
            return this.f302982q.getDuration();
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s getDuration fail", Integer.valueOf(hashCode()));
            K(-16);
            return 0;
        }
    }

    @Override // m71.e
    public int getPlayerType() {
        return 1;
    }

    @Override // m71.e
    public int getVideoHeight() {
        try {
            if (J()) {
                return this.f302982q.getVideoHeight();
            }
            return 0;
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s getVideoHeight fail", Integer.valueOf(hashCode()));
            K(-18);
            return 0;
        }
    }

    @Override // m71.e
    public int getVideoWidth() {
        try {
            if (J()) {
                return this.f302982q.getVideoWidth();
            }
            return 0;
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s getVideoWidth fail", Integer.valueOf(hashCode()));
            K(-17);
            return 0;
        }
    }

    @Override // m71.e
    public boolean isPlaying() {
        int i16;
        try {
            if (!J() || (i16 = this.f302952a) == -1 || i16 == -2 || i16 == 0 || i16 == 1) {
                return false;
            }
            return this.f302982q.isPlaying();
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s isPlaying fail", Integer.valueOf(hashCode()));
            K(-9);
            return false;
        }
    }

    @Override // m71.e
    public e k(Class cls) {
        if (d0.class.isAssignableFrom(cls)) {
            return this;
        }
        return null;
    }

    @Override // m71.e
    public void m(String str, String str2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            if (J()) {
                if (str2 == null) {
                    this.f302982q.setDataSource(str);
                } else {
                    m2.j("MicroMsg.SameLayer.SystemMediaPlayer", "setDataSource, referrer: ".concat(str2), null);
                    this.f302982q.setDataSource(a3.f181960a, Uri.parse(str), Collections.singletonMap("Referer", str2));
                }
                this.f302952a = 1;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s setDataSource fail", Integer.valueOf(hashCode()));
            K(-11);
        }
    }

    @Override // m71.e
    public void pause() throws IllegalStateException {
        try {
            if (J()) {
                int i16 = this.f302952a;
                if (i16 == 2 || i16 == 3 || i16 == 6) {
                    this.f302982q.pause();
                    this.f302952a = 4;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s pause fail", Integer.valueOf(hashCode()));
            K(-2);
        }
    }

    @Override // m71.e
    public void prepareAsync() throws IllegalStateException {
        try {
            if (J()) {
                this.f302982q.prepareAsync();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s prepareAsync fail", Integer.valueOf(hashCode()));
            K(-6);
        }
    }

    @Override // m71.e
    public void release() {
        try {
            if (J()) {
                MediaPlayer mediaPlayer = this.f302982q;
                if (mediaPlayer != null) {
                    mediaPlayer.setOnInfoListener(null);
                    this.f302982q.setOnErrorListener(null);
                    this.f302982q.setOnPreparedListener(null);
                    this.f302982q.setOnCompletionListener(null);
                    this.f302982q.setOnSeekCompleteListener(null);
                    this.f302982q.setOnBufferingUpdateListener(null);
                    this.f302982q.setOnVideoSizeChangedListener(null);
                }
                this.f302982q.release();
                this.f302952a = -2;
                this.f302953b = true;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s release fail", Integer.valueOf(hashCode()));
            K(-8);
        }
    }

    @Override // m71.e
    public void reset() {
        try {
            if (J()) {
                this.f302982q.reset();
                this.f302952a = 0;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s reset fail", Integer.valueOf(hashCode()));
            K(-7);
        }
    }

    @Override // m71.e
    public void seekTo(long j16) throws IllegalStateException {
        try {
            if (J()) {
                int i16 = this.f302952a;
                if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 6) {
                    this.f302982q.seekTo((int) j16);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s seekTo fail", Integer.valueOf(hashCode()));
            K(-3);
        }
    }

    @Override // m71.e
    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        m(str, null);
    }

    @Override // m71.e
    public void setMute(boolean z16) {
        if (J()) {
            if (z16) {
                c(0.0f, 0.0f);
            } else {
                c(1.0f, 1.0f);
            }
        }
    }

    @Override // m71.e
    public void setSurface(Surface surface) {
        try {
            if (J()) {
                this.f302982q.setSurface(surface);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s setSurface fail", Integer.valueOf(hashCode()));
            K(-12);
        }
    }

    @Override // m71.e
    public void start() throws IllegalStateException {
        try {
            if (J()) {
                int i16 = this.f302952a;
                if (i16 == 2 || i16 == 4 || i16 == 6) {
                    this.f302982q.start();
                    this.f302952a = 3;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s start fail", Integer.valueOf(hashCode()));
            K(-1);
        }
    }

    @Override // m71.e
    public void stop() throws IllegalStateException {
        try {
            if (J()) {
                int i16 = this.f302952a;
                if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 6) {
                    this.f302982q.stop();
                    this.f302952a = 5;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SameLayer.SystemMediaPlayer", e16, "%s stop fail", Integer.valueOf(hashCode()));
            K(-4);
        }
    }

    @Override // m71.e
    public void v(String str, int i16) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        m(str, null);
    }
}
