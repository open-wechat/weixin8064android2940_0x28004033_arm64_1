package dd1;

import android.view.Surface;
import com.tencent.live2.impl.V2TXLiveDefInner;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x61.x0;

/* loaded from: classes8.dex */
public final class u implements m71.r {

    /* renamed from: a */
    public final List f210226a;

    /* renamed from: b */
    public final Object f210227b;

    /* renamed from: c */
    public m71.r f210228c;

    /* renamed from: d */
    public List f210229d;

    public u(List providers) {
        kotlin.jvm.internal.o.g(providers, "providers");
        this.f210226a = providers;
        this.f210227b = new Object();
    }

    public final void A(String str, di5.l lVar) {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            lVar.invoke(rVarB);
            return;
        }
        synchronized (this.f210227b) {
            if (this.f210229d == null) {
                this.f210229d = new ArrayList();
            }
            List list = this.f210229d;
            kotlin.jvm.internal.o.d(list);
            ((ArrayList) list).add(lVar);
        }
    }

    public final m71.r B(b0 b0Var) {
        m71.r rVar;
        synchronized (this.f210227b) {
            if (b0Var == null) {
                rVar = this.f210228c;
            } else {
                m71.r rVar2 = this.f210228c;
                if (rVar2 == null) {
                    Iterator it = this.f210226a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            rVar = null;
                            break;
                        }
                        m71.r rVarA = ((v) it.next()).a(b0Var);
                        this.f210228c = rVarA;
                        if (rVarA != null) {
                            kotlin.jvm.internal.o.d(rVarA);
                            List list = this.f210229d;
                            if (list != null) {
                                Iterator it5 = ((ArrayList) list).iterator();
                                while (it5.hasNext()) {
                                    ((di5.l) it5.next()).invoke(rVarA);
                                }
                            }
                            List list2 = this.f210229d;
                            if (list2 != null) {
                                ((ArrayList) list2).clear();
                            }
                            this.f210229d = null;
                            rVar = this.f210228c;
                        }
                    }
                } else {
                    rVar = rVar2;
                }
            }
        }
        return rVar;
    }

    @Override // m71.e
    public void a(boolean z16) {
        A("setLooping", new f(z16));
    }

    @Override // m71.e
    public void c(float f16, float f17) {
        A(x0.NAME, new t(f16, f17));
    }

    @Override // m71.e
    public void d(m71.o oVar) {
        A("setOnSubtitleDataListener", new p(oVar));
    }

    @Override // m71.e
    public boolean e(float f16) {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.e(f16);
        }
        return false;
    }

    @Override // m71.e
    public void f(boolean z16) {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.f(z16);
        }
    }

    @Override // m71.e
    public void g(m71.n nVar) {
        A("setOnSeekCompleteListener", new o(nVar));
    }

    @Override // m71.e
    public int getCurrentPosition() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.getCurrentPosition();
        }
        return 0;
    }

    @Override // m71.e
    public int getDuration() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.getDuration();
        }
        return 0;
    }

    @Override // m71.e
    public int getPlayerType() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.getPlayerType();
        }
        return 4;
    }

    @Override // m71.e
    public int getState() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.getState();
        }
        return 0;
    }

    @Override // m71.e
    public int getVideoHeight() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.getVideoHeight();
        }
        return 0;
    }

    @Override // m71.e
    public int getVideoWidth() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.getVideoWidth();
        }
        return 0;
    }

    @Override // m71.r
    public void h(m71.m listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        A("addOnPreparedListener", new d(listener));
    }

    @Override // m71.e
    public void i(m71.g gVar) {
        A("setOnCompletionListener", new i(gVar));
    }

    @Override // m71.e
    public boolean isPlaying() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.isPlaying();
        }
        return false;
    }

    @Override // m71.r
    public void j(m71.g listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        A("addOnCompletionListener", new c(listener));
    }

    @Override // m71.e
    public m71.e k(Class playerClass) {
        kotlin.jvm.internal.o.g(playerClass, "playerClass");
        m71.r rVarB = B(null);
        if (rVarB != null) {
            return rVarB.k(playerClass);
        }
        return null;
    }

    @Override // m71.e
    public void l(m71.f fVar) {
        A("setOnBufferingUpdateListener", new h(fVar));
    }

    @Override // m71.e
    public void m(String str, String str2) {
        a0 a0VarB;
        m71.r rVarB;
        if (str == null || (rVarB = B((a0VarB = b0.f210203d.b(str)))) == null) {
            return;
        }
        rVarB.u(a0VarB.f210204a, str2, a0VarB.f210200e ? 2 : 0);
    }

    @Override // m71.e
    public void n(double d16) {
        A("setPreferredPeakBitRate", new r(d16));
    }

    @Override // m71.e
    public void o(m71.j jVar) {
        A("setOnErrorListener", new k(jVar));
    }

    @Override // m71.e
    public void p(m71.q qVar) {
        A("setOnVideoSizeChangedListener", new q(qVar));
    }

    @Override // m71.e
    public void pause() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.pause();
        }
    }

    @Override // m71.e
    public void prepareAsync() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.prepareAsync();
        }
    }

    @Override // m71.e
    public void q(m71.l lVar) {
        A("setOnInfoListener", new m(lVar));
    }

    @Override // m71.r
    public void r(m71.n listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        A("addOnSeekCompleteListener", new e(listener));
    }

    @Override // m71.e
    public void release() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.release();
        }
        synchronized (this.f210227b) {
            this.f210228c = null;
        }
    }

    @Override // m71.e
    public void reset() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.reset();
        }
    }

    @Override // m71.e
    public void s(String sourceUrl, String str, String str2, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(sourceUrl, "sourceUrl");
        w wVarA = b0.f210203d.a(sourceUrl, true);
        String str3 = wVarA.f210230a;
        String str4 = wVarA.f210231b;
        m71.r rVarB = B(new z(str3, str4, wVarA.f210233d, wVarA.f210234e, wVarA.f210235f));
        if (rVarB != null) {
            rVarB.s(str4, str, str2, z16);
        }
    }

    @Override // m71.e
    public void seekTo(long j16) {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.seekTo(j16);
        }
    }

    @Override // m71.e
    public void setDataSource(String str) {
        a0 a0VarB;
        m71.r rVarB;
        if (str == null || (rVarB = B((a0VarB = b0.f210203d.b(str)))) == null) {
            return;
        }
        rVarB.v(a0VarB.f210204a, a0VarB.f210200e ? 2 : 0);
    }

    @Override // m71.e
    public void setMute(boolean z16) {
        A("setMute", new g(z16));
    }

    @Override // m71.e
    public void setSurface(Surface surface) {
        A(V2TXLiveDefInner.TXLivePropertyKey.kV2SetSurface, new s(surface));
    }

    @Override // m71.e
    public void start() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.start();
        }
    }

    @Override // m71.e
    public void stop() {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.stop();
        }
    }

    @Override // m71.e
    public void t(String str) {
        m71.r rVarB = B(null);
        if (rVarB != null) {
            rVarB.t(str);
        }
    }

    @Override // m71.e
    public void w(m71.i iVar) {
        A("setOnDownstreamChangedListener", new j(iVar));
    }

    @Override // m71.e
    public void x(m71.m mVar) {
        A("setOnPreparedListener", new n(mVar));
    }

    @Override // m71.e
    public void y(m71.k kVar) {
        A("setOnHitPreloadListener", new l(kVar));
    }
}
