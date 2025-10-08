package j63;

import android.view.Surface;

/* loaded from: classes14.dex */
public interface o {
    void a(boolean z16);

    void c(float f16, float f17);

    void d(p pVar);

    void e(e eVar);

    void f(l lVar);

    void g(n nVar);

    long getCurrentPositionMs();

    long getDurationMs();

    int getState();

    String getTag();

    int getVideoHeight();

    int getVideoWidth();

    void h(k kVar);

    void i(i iVar);

    boolean isPlaying();

    void j(m mVar);

    void k(f fVar);

    void l(d dVar);

    Object m();

    void n(j jVar);

    void o(g gVar);

    void p(o63.b bVar);

    void pause();

    void prepareAsync();

    void q(h hVar);

    void release();

    void reset();

    void seekTo(long j16);

    void setOutputMute(boolean z16);

    void setPlaySpeedRatio(float f16);

    void setSurface(Surface surface);

    void start();

    void stop();
}
