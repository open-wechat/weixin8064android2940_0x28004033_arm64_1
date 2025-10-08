package m71;

import android.view.Surface;
import rd5.t0;

/* loaded from: classes8.dex */
public interface e {
    void a(boolean z16);

    default void b(p pVar) {
    }

    void c(float f16, float f17);

    void d(o oVar);

    boolean e(float f16);

    void f(boolean z16);

    void g(n nVar);

    int getCurrentPosition();

    int getDuration();

    int getPlayerType();

    int getState();

    int getVideoHeight();

    int getVideoWidth();

    void i(g gVar);

    boolean isPlaying();

    e k(Class cls);

    void l(f fVar);

    void m(String str, String str2);

    void n(double d16);

    void o(j jVar);

    void p(q qVar);

    void pause();

    void prepareAsync();

    void q(l lVar);

    void release();

    void reset();

    void s(String str, String str2, String str3, boolean z16);

    void seekTo(long j16);

    void setDataSource(String str);

    default void setMinBufferDuration(long j16) {
    }

    void setMute(boolean z16);

    void setSurface(Surface surface);

    void start();

    void stop();

    void t(String str);

    default void u(String str, String str2, int i16) {
        m(str, str2);
    }

    default void v(String str, int i16) {
        setDataSource(str);
    }

    void w(i iVar);

    void x(m mVar);

    void y(k kVar);

    default void z(final String str, final String str2, final h hVar) {
        ((t0) t0.f344539d).g(new Runnable() { // from class: m71.e$$a
            @Override // java.lang.Runnable
            public final void run() {
                e eVar = this.f302984d;
                String str3 = str;
                String str4 = str2;
                final h hVar2 = hVar;
                eVar.m(str3, str4);
                if (hVar2 != null) {
                    ((t0) t0.f344539d).B(new Runnable() { // from class: m71.e$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((t71.i) hVar2).a();
                        }
                    });
                }
            }
        });
    }
}
