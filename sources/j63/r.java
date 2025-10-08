package j63;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class r implements o {

    /* renamed from: d */
    public final o f277649d;

    /* renamed from: e */
    public final l63.a f277650e;

    public r(o player) {
        kotlin.jvm.internal.o.g(player, "player");
        this.f277649d = player;
        this.f277650e = new l63.a();
    }

    @Override // j63.o
    public void a(boolean z16) {
        this.f277649d.a(z16);
    }

    public final void b(String str) {
        m2.j(this.f277649d.getTag(), "operate:" + str + " invalid in state:" + getState(), null);
    }

    @Override // j63.o
    public void c(float f16, float f17) {
        this.f277649d.c(f16, f17);
    }

    @Override // j63.o
    public void d(p onePlayContext) {
        kotlin.jvm.internal.o.g(onePlayContext, "onePlayContext");
        this.f277649d.d(onePlayContext);
    }

    @Override // j63.o
    public void e(e listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.e(listener);
    }

    @Override // j63.o
    public void f(l listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.f(listener);
    }

    @Override // j63.o
    public void g(n listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.g(listener);
    }

    @Override // j63.o
    public long getCurrentPositionMs() {
        int state = getState();
        this.f277650e.getClass();
        boolean z16 = true;
        if (state != 1 && state != 2 && state != 3 && state != 4 && state != 5 && state != 6 && state != 8 && state != 9 && state != 7) {
            z16 = false;
        }
        if (z16) {
            return this.f277649d.getCurrentPositionMs();
        }
        b("getCurrentPosition");
        return -1L;
    }

    @Override // j63.o
    public long getDurationMs() {
        int state = getState();
        this.f277650e.getClass();
        if (state == 4 || state == 5 || state == 6 || state == 8 || state == 9 || state == 7) {
            return this.f277649d.getDurationMs();
        }
        b("getDuration");
        return -1L;
    }

    @Override // j63.o
    public int getState() {
        return this.f277649d.getState();
    }

    @Override // j63.o
    public String getTag() {
        return this.f277649d.getTag();
    }

    @Override // j63.o
    public int getVideoHeight() {
        return this.f277649d.getVideoHeight();
    }

    @Override // j63.o
    public int getVideoWidth() {
        return this.f277649d.getVideoWidth();
    }

    @Override // j63.o
    public void h(k listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.h(listener);
    }

    @Override // j63.o
    public void i(i listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.i(listener);
    }

    @Override // j63.o
    public boolean isPlaying() {
        return this.f277649d.isPlaying();
    }

    @Override // j63.o
    public void j(m listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.j(listener);
    }

    @Override // j63.o
    public void k(f listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.k(listener);
    }

    @Override // j63.o
    public void l(d listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.l(listener);
    }

    @Override // j63.o
    public Object m() {
        return this.f277649d.m();
    }

    @Override // j63.o
    public void n(j listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.n(listener);
    }

    @Override // j63.o
    public void o(g listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.o(listener);
    }

    @Override // j63.o
    public void p(o63.b mediaSource) {
        kotlin.jvm.internal.o.g(mediaSource, "mediaSource");
        this.f277649d.p(mediaSource);
    }

    @Override // j63.o
    public void pause() {
        int state = getState();
        this.f277650e.getClass();
        if (state == 5 || state == 6 || state == 7) {
            this.f277649d.pause();
        } else {
            b("pause");
        }
    }

    @Override // j63.o
    public void prepareAsync() {
        int state = getState();
        this.f277650e.getClass();
        boolean z16 = true;
        if (state != 1 && state != 8 && state != 9) {
            z16 = false;
        }
        if (z16) {
            this.f277649d.prepareAsync();
        } else {
            b("prepareAsync");
        }
    }

    @Override // j63.o
    public void q(h listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f277649d.q(listener);
    }

    @Override // j63.o
    public void release() {
        int state = getState();
        this.f277650e.getClass();
        boolean z16 = true;
        if (state != 1 && state != 2 && state != 3 && state != 4 && state != 5 && state != 6 && state != 8 && state != 9 && state != 7 && state != 10) {
            z16 = false;
        }
        if (z16) {
            this.f277649d.release();
        } else {
            b("release");
        }
    }

    @Override // j63.o
    public void reset() {
        int state = getState();
        this.f277650e.getClass();
        boolean z16 = true;
        if (state != 1 && state != 2 && state != 3 && state != 4 && state != 5 && state != 6 && state != 8 && state != 9 && state != 7 && state != 10) {
            z16 = false;
        }
        if (z16) {
            this.f277649d.reset();
        } else {
            b("reset");
        }
    }

    @Override // j63.o
    public void seekTo(long j16) {
        int state = getState();
        this.f277650e.getClass();
        if (state == 4 || state == 5 || state == 6 || state == 7) {
            this.f277649d.seekTo(j16);
        } else {
            b("seekTo");
        }
    }

    @Override // j63.o
    public void setOutputMute(boolean z16) {
        m2.j(getTag(), "setOutputMute:" + z16, null);
        this.f277649d.setOutputMute(z16);
    }

    @Override // j63.o
    public void setPlaySpeedRatio(float f16) {
        this.f277649d.setPlaySpeedRatio(f16);
    }

    @Override // j63.o
    public void setSurface(Surface surface) {
        this.f277649d.setSurface(surface);
    }

    @Override // j63.o
    public void start() {
        int state = getState();
        this.f277650e.getClass();
        if (state == 4 || state == 5 || state == 6 || state == 7) {
            this.f277649d.start();
        } else {
            b("start");
        }
    }

    @Override // j63.o
    public void stop() {
        int state = getState();
        this.f277650e.getClass();
        if (state == 3 || state == 4 || state == 5 || state == 8 || state == 9 || state == 6 || state == 7) {
            this.f277649d.stop();
        } else {
            b("stop");
        }
    }
}
